package io.github.evgenark.estimate

import android.app.Application
import io.github.evgenark.estimate.core.di.AppContainer

class EstimateApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()

        container = AppContainer(this)
    }
}
