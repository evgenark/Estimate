package io.github.evgenark.estimate.feature.catalog

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.github.evgenark.estimate.R

@Composable
fun CatalogScreen(
    viewModel: CatalogViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var isSearchActive by remember {
        mutableStateOf(false)
    }

    val focusRequester = remember {
        FocusRequester()
    }

    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AnimatedContent(
                targetState = isSearchActive,
                modifier = Modifier.weight(1f),
                transitionSpec = {
                    (
                        fadeIn(
                            animationSpec = tween(280)
                        ) +
                            scaleIn(
                                initialScale = 0.82f,
                                animationSpec = tween(350),
                                transformOrigin = TransformOrigin(0f, 0.5f)
                            )
                        ) togetherWith (
                        fadeOut(
                            animationSpec = tween(180)
                        ) +
                            scaleOut(
                                targetScale = 0.88f,
                                animationSpec = tween(250),
                                transformOrigin = TransformOrigin(0f, 0.5f)
                            )
                        ) using SizeTransform(clip = false)
                },
                label = "catalog_search_transition"
            ) { searchActive ->

                if (searchActive) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                keyboardController?.hide()
                                isSearchActive = false
                                viewModel.onSearchQueryChanged("")
                            }
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(
                                    R.string.catalog_close_search
                                )
                            )
                        }

                        BasicTextField(
                            value = uiState.searchQuery,
                            onValueChange = viewModel::onSearchQueryChanged,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                                .focusRequester(focusRequester),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(
                                color = MaterialTheme.colorScheme.onSurface
                            ),
                            cursorBrush = SolidColor(
                                MaterialTheme.colorScheme.primary
                            ),
                            singleLine = true,
                            decorationBox = { innerTextField ->
                                Box(
                                    contentAlignment = Alignment.CenterStart
                                ) {
                                    if (uiState.searchQuery.isEmpty()) {
                                        Text(
                                            text = stringResource(
                                                R.string.catalog_search
                                            ),
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }

                                    innerTextField()
                                }
                            }
                        )
                    }

                    LaunchedEffect(Unit) {
                        focusRequester.requestFocus()
                    }
                } else {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = stringResource(R.string.catalog_title),
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                }
            }

            IconButton(
                onClick = {
                    if (isSearchActive) {
                        viewModel.onSearchQueryChanged("")
                    } else {
                        isSearchActive = true
                    }
                }
            ) {
                Icon(
                    imageVector = if (isSearchActive) {
                        Icons.Default.Close
                    } else {
                        Icons.Default.Search
                    },
                    contentDescription = stringResource(
                        if (isSearchActive) {
                            R.string.catalog_clear_search
                        } else {
                            R.string.catalog_open_search
                        }
                    )
                )
            }
        }
    }
}
