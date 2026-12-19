package io.github.evgenark.estimate.data.archive

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import io.github.evgenark.estimate.core.database.entities.ArchivedEstimateEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ArchiveDao {

    @Query("""
        SELECT * FROM archived_estimates
        ORDER BY archivedAt DESC, id DESC
    """)
    fun observeAll(): Flow<List<ArchivedEstimateEntity>>

    @Query("""
        SELECT * FROM archived_estimates
        ORDER BY archivedAt DESC, id DESC
    """)
    suspend fun findAll(): List<ArchivedEstimateEntity>

    @Query("""
        SELECT * FROM archived_estimates
        WHERE id = :id
        LIMIT 1
    """)
    suspend fun findById(id: Long): ArchivedEstimateEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(archive: ArchivedEstimateEntity): Long

    @Delete
    suspend fun delete(archive: ArchivedEstimateEntity)

    @Query("DELETE FROM archived_estimates WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM archived_estimates")
    suspend fun deleteAll()

    @Query("SELECT COUNT(*) FROM archived_estimates")
    suspend fun count(): Int
}
