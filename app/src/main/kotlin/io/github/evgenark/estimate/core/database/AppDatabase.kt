package io.github.evgenark.estimate.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import io.github.evgenark.estimate.core.database.converters.BigDecimalConverter
import io.github.evgenark.estimate.core.database.entities.ArchivedEstimateEntity
import io.github.evgenark.estimate.core.database.entities.CatalogItemEntity
import io.github.evgenark.estimate.core.database.entities.CatalogMeasureEntity
import io.github.evgenark.estimate.core.database.entities.EstimateEntity
import io.github.evgenark.estimate.core.database.entities.EstimateGroupEntity
import io.github.evgenark.estimate.core.database.entities.EstimateItemEntity
import io.github.evgenark.estimate.core.database.entities.EstimateItemMeasureEntity

@Database(
    entities = [
        CatalogItemEntity::class,
        CatalogMeasureEntity::class,
        EstimateEntity::class,
        EstimateItemEntity::class,
        EstimateItemMeasureEntity::class,
        EstimateGroupEntity::class,
        ArchivedEstimateEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(BigDecimalConverter::class)
abstract class AppDatabase : RoomDatabase()
