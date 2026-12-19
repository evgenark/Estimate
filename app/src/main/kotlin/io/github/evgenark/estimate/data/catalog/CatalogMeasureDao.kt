package io.github.evgenark.estimate.data.catalog

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import io.github.evgenark.estimate.core.database.entities.CatalogMeasureEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CatalogMeasureDao {

    @Query(
        """
        SELECT * FROM catalog_measures
        WHERE catalogItemId = :catalogItemId
        ORDER BY normalizedName COLLATE NOCASE ASC, id ASC
        """
    )
    fun observeByCatalogItemId(
        catalogItemId: Long
    ): Flow<List<CatalogMeasureEntity>>

    @Query(
        """
        SELECT * FROM catalog_measures
        WHERE catalogItemId = :catalogItemId
        ORDER BY normalizedName COLLATE NOCASE ASC, id ASC
        """
    )
    suspend fun findByCatalogItemId(
        catalogItemId: Long
    ): List<CatalogMeasureEntity>

    @Query(
        """
        SELECT * FROM catalog_measures
        WHERE id = :id
        LIMIT 1
        """
    )
    suspend fun findById(id: Long): CatalogMeasureEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(measure: CatalogMeasureEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(
        measures: List<CatalogMeasureEntity>
    ): List<Long>

    @Update
    suspend fun update(measure: CatalogMeasureEntity)

    @Delete
    suspend fun delete(measure: CatalogMeasureEntity)

    @Query(
        """
        DELETE FROM catalog_measures
        WHERE catalogItemId = :catalogItemId
        """
    )
    suspend fun deleteByCatalogItemId(catalogItemId: Long)

    @Query(
        """
        SELECT COUNT(*) FROM catalog_measures
        WHERE catalogItemId = :catalogItemId
        """
    )
    suspend fun countByCatalogItemId(catalogItemId: Long): Int
}
