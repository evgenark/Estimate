package io.github.evgenark.estimate.core.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "estimate_groups",
    foreignKeys = [
        ForeignKey(
            entity = EstimateEntity::class,
            parentColumns = ["id"],
            childColumns = ["estimateId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = EstimateGroupEntity::class,
            parentColumns = ["id"],
            childColumns = ["parentGroupId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["parentGroupId"]),
        Index(value = ["estimateId", "parentGroupId", "sortOrder"])
    ]
)
data class EstimateGroupEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val estimateId: Long,

    val parentGroupId: Long?,

    val sortOrder: Int,

    val name: String,

    val normalizedName: String
)
