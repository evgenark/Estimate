package io.github.evgenark.estimate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import io.github.evgenark.estimate.feature.catalog.CatalogViewModel
import io.github.evgenark.estimate.feature.catalog.CatalogViewModelFactory
import io.github.evgenark.estimate.feature.navigation.AppNavigation
import io.github.evgenark.estimate.ui.theme.EstimateTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as EstimateApplication

        val catalogViewModel = ViewModelProvider(
            this,
            CatalogViewModelFactory(app.container.catalogRepository)
        )[CatalogViewModel::class.java]

        setContent {
            EstimateTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(
                        catalogViewModel = catalogViewModel
                    )
                }
            }
        }
    }
}
