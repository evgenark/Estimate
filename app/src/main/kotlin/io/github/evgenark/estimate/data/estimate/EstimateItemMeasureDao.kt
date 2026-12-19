package io.github.evgenark.estimate.data.estimate

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import io.github.evgenark.estimate.core.database.entities.EstimateItemMeasureEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EstimateItemMeasureDao {

    @Query("""
        SELECT * FROM estimate_item_measures
        WHERE estimateItemId = :estimateItemId
        ORDER BY normalizedName COLLATE NOCASE ASC, id ASC
    """)
    fun observeByEstimateItemId(
        estimateItemId: Long
    ): Flow<List<EstimateItemMeasureEntity>>

    @Query("""
        SELECT * FROM estimate_item_measures
        WHERE estimateItemId = :estimateItemId
        ORDER BY normalizedName COLLATE NOCASE ASC, id ASC
    """)
    suspend fun findByEstimateItemId(
        estimateItemId: Long
    ): List<EstimateItemMeasureEntity>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(measure: EstimateItemMeasureEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(
        measures: List<EstimateItemMeasureEntity>
    ): List<Long>

    @Delete
    suspend fun delete(measure: EstimateItemMeasureEntity)

    @Query("""
        DELETE FROM estimate_item_measures
        WHERE estimateItemId = :estimateItemId
    """)
    suspend fun deleteByEstimateItemId(estimateItemId: Long)

    @Query("""
        SELECT COUNT(*) FROM estimate_item_measures
        WHERE estimateItemId = :estimateItemId
    """)
    suspend fun countByEstimateItemId(estimateItemId: Long): Int
}
