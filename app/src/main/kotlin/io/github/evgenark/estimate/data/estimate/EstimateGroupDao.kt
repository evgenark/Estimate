package io.github.evgenark.estimate.data.estimate

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import io.github.evgenark.estimate.core.database.entities.EstimateGroupEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EstimateGroupDao {

    @Query("""
        SELECT * FROM estimate_groups
        WHERE estimateId = :estimateId
        ORDER BY parentGroupId ASC, sortOrder ASC, id ASC
    """)
    fun observeByEstimateId(estimateId: Long): Flow<List<EstimateGroupEntity>>

    @Query("""
        SELECT * FROM estimate_groups
        WHERE estimateId = :estimateId
        ORDER BY parentGroupId ASC, sortOrder ASC, id ASC
    """)
    suspend fun findByEstimateId(estimateId: Long): List<EstimateGroupEntity>

    @Query("SELECT * FROM estimate_groups WHERE id = :id LIMIT 1")
    suspend fun findById(id: Long): EstimateGroupEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(group: EstimateGroupEntity): Long

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertAll(groups: List<EstimateGroupEntity>): List<Long>

    @Update
    suspend fun update(group: EstimateGroupEntity)

    @Delete
    suspend fun delete(group: EstimateGroupEntity)

    @Query("DELETE FROM estimate_groups WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT COUNT(*) FROM estimate_groups WHERE estimateId = :estimateId")
    suspend fun countByEstimateId(estimateId: Long): Int
}
