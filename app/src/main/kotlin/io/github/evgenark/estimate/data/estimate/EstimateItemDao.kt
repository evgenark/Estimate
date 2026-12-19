package io.github.evgenark.estimate.data.estimate

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import io.github.evgenark.estimate.core.database.entities.EstimateItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EstimateItemDao {

    @Query("""
        SELECT * FROM estimate_items
        WHERE estimateId = :estimateId
        ORDER BY sortOrder ASC, id ASC
    """)
    fun observeByEstimateId(estimateId: Long): Flow<List<EstimateItemEntity>>

    @Query("""
        SELECT * FROM estimate_items
        WHERE estimateId = :estimateId
        ORDER BY sortOrder ASC, id ASC
    """)
    suspend fun findByEstimateId(estimateId: Long): List<EstimateItemEntity>

    @Query("SELECT * FROM estimate_items WHERE id = :id LIMIT 1")
    suspend fun findById(id: Long): EstimateItemEntity?

    @Query("""
        SELECT * FROM estimate_items
        WHERE catalogItemUuid = :catalogItemUuid
    """)
    suspend fun findByCatalogItemUuid(
        catalogItemUuid: String
    ): List<EstimateItemEntity>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(item: EstimateItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(items: List<EstimateItemEntity>): List<Long>

    @Update
    suspend fun update(item: EstimateItemEntity)

    @Delete
    suspend fun delete(item: EstimateItemEntity)

    @Query("DELETE FROM estimate_items WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM estimate_items WHERE estimateId = :estimateId")
    suspend fun deleteByEstimateId(estimateId: Long)

    @Query("""
        SELECT COUNT(*) FROM estimate_items
        WHERE estimateId = :estimateId
    """)
    suspend fun countByEstimateId(estimateId: Long): Int

    @Query("""
        SELECT COUNT(*) FROM estimate_items
        WHERE catalogItemUuid = :catalogItemUuid
    """)
    suspend fun countByCatalogItemUuid(catalogItemUuid: String): Int

    @Query("""
        SELECT COUNT(*) FROM estimate_items
        WHERE groupId = :groupId
    """)
    suspend fun countByGroupId(groupId: Long): Int
}
