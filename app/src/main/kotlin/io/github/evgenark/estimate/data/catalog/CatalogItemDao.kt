package io.github.evgenark.estimate.data.catalog

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import io.github.evgenark.estimate.core.database.entities.CatalogItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CatalogItemDao {

    @Query(
        """
        SELECT * FROM catalog_items
        ORDER BY normalizedName COLLATE NOCASE ASC, id ASC
        """
    )
    fun observeAll(): Flow<List<CatalogItemEntity>>

    @Query(
        """
        SELECT * FROM catalog_items
        WHERE normalizedName LIKE '%' || :query || '%'
        ORDER BY normalizedName COLLATE NOCASE ASC, id ASC
        """
    )
    fun search(query: String): Flow<List<CatalogItemEntity>>

    @Query("SELECT * FROM catalog_items WHERE id = :id LIMIT 1")
    suspend fun findById(id: Long): CatalogItemEntity?

    @Query("SELECT * FROM catalog_items WHERE uuid = :uuid LIMIT 1")
    suspend fun findByUuid(uuid: String): CatalogItemEntity?

    @Query("""
        SELECT COUNT(*) FROM catalog_items
        WHERE normalizedName = :normalizedName
          AND id != :excludeId
    """)
    suspend fun countByNormalizedName(
        normalizedName: String,
        excludeId: Long = -1
    ): Int

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(item: CatalogItemEntity): Long

    @Update
    suspend fun update(item: CatalogItemEntity)

    @Delete
    suspend fun delete(item: CatalogItemEntity)

    @Query("SELECT COUNT(*) FROM catalog_items")
    suspend fun count(): Int
}
