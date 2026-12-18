package io.github.evgenark.estimate.core.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.math.BigDecimal

@Entity(
    tableName = "catalog_measures",
    foreignKeys = [
        ForeignKey(
            entity = CatalogItemEntity::class,
            parentColumns = ["id"],
            childColumns = ["catalogItemId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(
            value = ["catalogItemId", "normalizedName"],
            unique = true
        )
    ]
)
data class CatalogMeasureEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val catalogItemId: Long,

    val name: String,

    val normalizedName: String,

    val factor: BigDecimal
)
