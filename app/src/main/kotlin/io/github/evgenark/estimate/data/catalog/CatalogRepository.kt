package io.github.evgenark.estimate.data.catalog

import androidx.room.withTransaction
import io.github.evgenark.estimate.core.common.DateTimeUtils
import io.github.evgenark.estimate.core.common.DecimalUtils
import io.github.evgenark.estimate.core.common.NameNormalizer
import io.github.evgenark.estimate.core.common.StandardUnits
import io.github.evgenark.estimate.core.database.AppDatabase
import io.github.evgenark.estimate.core.database.entities.CatalogItemEntity
import io.github.evgenark.estimate.core.database.entities.CatalogMeasureEntity
import io.github.evgenark.estimate.domain.catalog.CatalogItem
import io.github.evgenark.estimate.domain.catalog.CatalogMeasure
import java.util.UUID
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

class CatalogRepository(
    private val database: AppDatabase,
    private val catalogItemDao: CatalogItemDao,
    private val catalogMeasureDao: CatalogMeasureDao,
    private val estimateItemDao: io.github.evgenark.estimate.data.estimate.EstimateItemDao
) {

    fun observeCatalog(): Flow<List<CatalogItem>> {
        return observeMappedCatalog(catalogItemDao.observeAll())
    }

    fun searchCatalog(query: String): Flow<List<CatalogItem>> {
        val normalizedQuery = NameNormalizer.normalizeName(query)

        val itemsFlow = if (normalizedQuery.isEmpty()) {
            catalogItemDao.observeAll()
        } else {
            catalogItemDao.search(normalizedQuery)
        }

        return observeMappedCatalog(itemsFlow)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun observeMappedCatalog(
        itemsFlow: Flow<List<CatalogItemEntity>>
    ): Flow<List<CatalogItem>> {
        return itemsFlow.flatMapLatest { items ->
            if (items.isEmpty()) {
                flowOf(emptyList())
            } else {
                val measureFlows = items.map { item ->
                    catalogMeasureDao.observeByCatalogItemId(item.id)
                }

                combine(measureFlows) { measureLists ->
                    items.mapIndexed { index, item ->
                        item.toDomain(measureLists[index])
                    }
                }
            }
        }
    }

    fun observeMeasures(
        catalogItemId: Long
    ): Flow<List<CatalogMeasure>> {
        return catalogMeasureDao
            .observeByCatalogItemId(catalogItemId)
            .map { measures ->
                measures.map { it.toDomain() }
            }
    }

    suspend fun getCatalogItem(id: Long): CatalogItem? {
        val item = catalogItemDao.findById(id) ?: return null

        val measures = catalogMeasureDao.findByCatalogItemId(id)

        return item.toDomain(measures)
    }

    suspend fun saveCatalogItem(
        input: CatalogItemInput
    ): CatalogSaveResult {

        if (!NameNormalizer.isValidName(input.name)) {
            return CatalogSaveResult.InvalidName
        }

        if (!DecimalUtils.isValidMoney(input.packPrice)) {
            return CatalogSaveResult.InvalidPrice
        }

        val normalizedName = NameNormalizer.normalizeName(input.name)

        if (input.id == null) {
            if (!StandardUnits.isValid(input.unitCode)) {
                return CatalogSaveResult.InvalidUnit
            }

            if (!DecimalUtils.isValidPositive(input.packAmount)) {
                return CatalogSaveResult.InvalidPackAmount
            }
        }

        val normalizedMeasures = input.measures.map { measure ->
            NameNormalizer.normalizeName(measure.name)
        }

        if (input.measures.any { measure ->
                !NameNormalizer.isValidName(measure.name) ||
                    StandardUnits.isBaseUnitName(measure.name) ||
                    !DecimalUtils.isValidPositive(measure.factor)
            }
        ) {
            return CatalogSaveResult.InvalidMeasure
        }

        if (normalizedMeasures.distinct().size != normalizedMeasures.size) {
            return CatalogSaveResult.DuplicateMeasure
        }

        val factors = input.measures.map {
            it.factor.stripTrailingZeros()
        }

        if (factors.distinct().size != factors.size) {
            return CatalogSaveResult.DuplicateMeasure
        }

        return database.withTransaction {

            val existing = input.id?.let {
                catalogItemDao.findById(it)
            }

            if (input.id != null && existing == null) {
                return@withTransaction CatalogSaveResult.NotFound
            }

            val excludeId = existing?.id ?: -1L

            if (
                catalogItemDao.countByNormalizedName(
                    normalizedName,
                    excludeId
                ) > 0
            ) {
                return@withTransaction CatalogSaveResult.DuplicateName
            }

            val now = DateTimeUtils.now()

            val item = if (existing == null) {
                CatalogItemEntity(
                    uuid = UUID.randomUUID().toString(),
                    name = NameNormalizer.normalizeDisplayName(input.name),
                    normalizedName = normalizedName,
                    unitCode = input.unitCode,
                    packAmount = input.packAmount,
                    packPrice = input.packPrice,
                    createdAt = now,
                    updatedAt = now
                )
            } else {
                existing.copy(
                    name = NameNormalizer.normalizeDisplayName(input.name),
                    normalizedName = normalizedName,
                    packPrice = input.packPrice,
                    updatedAt = now
                )
            }

            val itemId = if (existing == null) {
                catalogItemDao.insert(item)
            } else {
                catalogItemDao.update(item)
                existing.id
            }

            if (existing != null) {
                catalogMeasureDao.deleteByCatalogItemId(itemId)
            }

            if (input.measures.isNotEmpty()) {
                val measures = input.measures.mapIndexed { index, measure ->
                    CatalogMeasureEntity(
                        catalogItemId = itemId,
                        name = NameNormalizer.normalizeDisplayName(measure.name),
                        normalizedName = normalizedMeasures[index],
                        factor = measure.factor
                    )
                }

                catalogMeasureDao.insertAll(measures)
            }

            CatalogSaveResult.Success(itemId)
        }
    }

    suspend fun deleteCatalogItem(
        id: Long
    ): CatalogDeleteResult {

        return database.withTransaction {

            val item = catalogItemDao.findById(id)
                ?: return@withTransaction CatalogDeleteResult.NotFound

            val usageCount = estimateItemDao.countByCatalogItemUuid(
                item.uuid
            )

            if (usageCount > 0) {
                return@withTransaction CatalogDeleteResult.InUse
            }

            catalogItemDao.delete(item)

            CatalogDeleteResult.Success
        }
    }
}
