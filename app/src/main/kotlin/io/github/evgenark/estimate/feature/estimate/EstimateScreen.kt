package io.github.evgenark.estimate.feature.estimate

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.material3.Text
import io.github.evgenark.estimate.R
import io.github.evgenark.estimate.ui.components.EstimateTopAppBar

@Composable
fun EstimateScreen() {
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        EstimateTopAppBar(
            title = stringResource(R.string.nav_estimate),
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it }
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(R.string.nav_estimate)
            )
        }
    }
}
