package io.github.evgenark.estimate.core.database.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "estimates",
    indices = [
        Index(value = ["uuid"], unique = true),
        Index(value = ["normalizedName"])
    ]
)
data class EstimateEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val uuid: String,

    val name: String,

    val normalizedName: String,

    val createdAt: Long,

    val updatedAt: Long
)
