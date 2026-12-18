package io.github.evgenark.estimate.core.database.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "archived_estimates",
    indices = [
        Index(value = ["archivedAt"])
    ]
)
data class ArchivedEstimateEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val originalEstimateUuid: String,

    val name: String,

    val originalCreatedAt: Long,

    val archivedAt: Long,

    val comment: String,

    val snapshotJson: String
)
