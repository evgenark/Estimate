package io.github.evgenark.estimate.core.di

import android.content.Context
import androidx.room.Room
import io.github.evgenark.estimate.core.database.AppDatabase
import io.github.evgenark.estimate.data.catalog.CatalogRepository

class AppContainer(context: Context) {

    val database: AppDatabase = Room.databaseBuilder(
        context.applicationContext,
        AppDatabase::class.java,
        DATABASE_NAME
    ).build()

    val catalogItemDao = database.catalogItemDao()
    val catalogMeasureDao = database.catalogMeasureDao()

    val estimateDao = database.estimateDao()
    val estimateGroupDao = database.estimateGroupDao()
    val estimateItemDao = database.estimateItemDao()
    val estimateItemMeasureDao = database.estimateItemMeasureDao()

    val archiveDao = database.archiveDao()

    val catalogRepository = CatalogRepository(
        database = database,
        catalogItemDao = catalogItemDao,
        catalogMeasureDao = catalogMeasureDao,
        estimateItemDao = estimateItemDao
    )

    companion object {
        private const val DATABASE_NAME = "estimate.db"
    }
}
