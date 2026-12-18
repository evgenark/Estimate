package io.github.evgenark.estimate.core.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.math.BigDecimal

@Entity(
    tableName = "estimate_items",
    foreignKeys = [
        ForeignKey(
            entity = EstimateEntity::class,
            parentColumns = ["id"],
            childColumns = ["estimateId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = CatalogItemEntity::class,
            parentColumns = ["uuid"],
            childColumns = ["catalogItemUuid"],
            onDelete = ForeignKey.RESTRICT
        ),
        ForeignKey(
            entity = EstimateGroupEntity::class,
            parentColumns = ["id"],
            childColumns = ["groupId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["catalogItemUuid"]),
        Index(value = ["groupId"]),
        Index(value = ["estimateId", "groupId", "sortOrder"])
    ]
)
data class EstimateItemEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val estimateId: Long,

    val catalogItemUuid: String?,

    val name: String,

    val baseUnit: String,

    val packAmount: BigDecimal,

    val packPrice: BigDecimal,

    val quantity: BigDecimal,

    val selectedMeasureName: String,

    val selectedMeasureFactor: BigDecimal,

    val baseUnitPrice: BigDecimal,

    val selectedMeasurePrice: BigDecimal,

    val groupId: Long?,

    val sortOrder: Int
)
