package io.github.evgenark.estimate.core.database.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.math.BigDecimal

@Entity(
    tableName = "catalog_items",
    indices = [
        Index(value = ["uuid"], unique = true),
        Index(value = ["normalizedName"])
    ]
)
data class CatalogItemEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val uuid: String,

    val name: String,

    val normalizedName: String,

    val unitCode: String,

    val packAmount: BigDecimal,

    val packPrice: BigDecimal,

    val createdAt: Long,

    val updatedAt: Long
)
