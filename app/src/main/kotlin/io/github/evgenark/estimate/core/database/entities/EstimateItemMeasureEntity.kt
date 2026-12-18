package io.github.evgenark.estimate.core.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.math.BigDecimal

@Entity(
    tableName = "estimate_item_measures",
    foreignKeys = [
        ForeignKey(
            entity = EstimateItemEntity::class,
            parentColumns = ["id"],
            childColumns = ["estimateItemId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["estimateItemId"])
    ]
)
data class EstimateItemMeasureEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val estimateItemId: Long,

    val name: String,

    val normalizedName: String,

    val factor: BigDecimal
)
