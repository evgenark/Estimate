package io.github.evgenark.estimate.feature.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.evgenark.estimate.feature.archive.ArchiveScreen
import io.github.evgenark.estimate.feature.catalog.CatalogScreen
import io.github.evgenark.estimate.feature.catalog.CatalogViewModel
import io.github.evgenark.estimate.feature.estimate.EstimateScreen
import io.github.evgenark.estimate.feature.service.ServiceScreen
import kotlinx.coroutines.launch

@Composable
fun AppNavigation(
    catalogViewModel: CatalogViewModel
) {
    val sections = AppSection.entries
    val pagerState = rememberPagerState(
        initialPage = sections.indexOf(AppSection.ESTIMATE),
        pageCount = { sections.size }
    )
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        bottomBar = {
            NavigationBar {
                sections.forEachIndexed { index, section ->
                    NavigationBarItem(
                        selected = pagerState.currentPage == index,
                        onClick = {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(index)
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = section.icon,
                                contentDescription = stringResource(section.titleRes)
                            )
                        },
                        label = {
                            Text(stringResource(section.titleRes))
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            pageSpacing = 0.dp
        ) { page ->
            when (sections[page]) {
                AppSection.ARCHIVE -> {
                    ArchiveScreen()
                }
                AppSection.ESTIMATE -> {
                    EstimateScreen()
                }
                AppSection.CATALOG -> {
                    CatalogScreen(
                        viewModel = catalogViewModel
                    )
                }
                AppSection.SERVICE -> {
                    ServiceScreen()
                }

                else -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(sections[page].titleRes)
                        )
                    }
                }
            }
        }
    }
}
