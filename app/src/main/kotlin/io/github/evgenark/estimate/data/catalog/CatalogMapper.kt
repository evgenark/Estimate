package io.github.evgenark.estimate.data.catalog

import io.github.evgenark.estimate.core.common.DecimalUtils
import io.github.evgenark.estimate.core.database.entities.CatalogItemEntity
import io.github.evgenark.estimate.core.database.entities.CatalogMeasureEntity
import io.github.evgenark.estimate.domain.catalog.CatalogItem
import io.github.evgenark.estimate.domain.catalog.CatalogMeasure

fun CatalogItemEntity.toDomain(
    measures: List<CatalogMeasureEntity>
): CatalogItem {
    return CatalogItem(
        id = id,
        uuid = uuid,
        name = name,
        unitCode = unitCode,
        packAmount = packAmount,
        packPrice = packPrice,
        baseUnitPrice = packPrice.divide(
            packAmount,
            DecimalUtils.MATH_CONTEXT
        ),
        measures = measures.map { it.toDomain() },
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun CatalogMeasureEntity.toDomain(): CatalogMeasure {
    return CatalogMeasure(
        name = name,
        factor = factor
    )
}
