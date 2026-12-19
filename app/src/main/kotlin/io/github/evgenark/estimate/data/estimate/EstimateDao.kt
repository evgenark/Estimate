package io.github.evgenark.estimate.data.estimate

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import io.github.evgenark.estimate.core.database.entities.EstimateEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EstimateDao {

    @Query(
        """
        SELECT * FROM estimates
        ORDER BY createdAt DESC, id DESC
        """
    )
    fun observeAll(): Flow<List<EstimateEntity>>

    @Query(
        """
        SELECT * FROM estimates
        WHERE normalizedName LIKE '%' || :query || '%'
        ORDER BY createdAt DESC, id DESC
        """
    )
    fun search(query: String): Flow<List<EstimateEntity>>

    @Query(
        """
        SELECT * FROM estimates
        WHERE id = :id
        LIMIT 1
        """
    )
    suspend fun findById(id: Long): EstimateEntity?

    @Query(
        """
        SELECT * FROM estimates
        WHERE uuid = :uuid
        LIMIT 1
        """
    )
    suspend fun findByUuid(uuid: String): EstimateEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(estimate: EstimateEntity): Long

    @Update
    suspend fun update(estimate: EstimateEntity)

    @Delete
    suspend fun delete(estimate: EstimateEntity)

    @Query("SELECT COUNT(*) FROM estimates")
    suspend fun count(): Int
}
