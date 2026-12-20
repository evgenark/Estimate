package io.github.evgenark.estimate.feature.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.evgenark.estimate.R

enum class AppSection(
    val titleRes: Int,
    val icon: ImageVector
) {
    ARCHIVE(
        R.string.nav_archive,
        Icons.Filled.Archive
    ),

    ESTIMATE(
        R.string.nav_estimate,
        Icons.Filled.Calculate
    ),

    CATALOG(
        R.string.nav_catalog,
        Icons.Filled.Inventory2
    ),

    SERVICE(
        R.string.nav_service,
        Icons.Filled.Build
    )
}
