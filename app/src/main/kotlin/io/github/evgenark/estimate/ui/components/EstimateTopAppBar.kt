package io.github.evgenark.estimate.ui.components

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
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.evgenark.estimate.R
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.distinctUntilChanged

@Composable
fun EstimateTopAppBar(
    title: String,
    searchQuery: String = "",
    onSearchQueryChange: (String) -> Unit = {},
    searchEnabled: Boolean = true
) {
    var isSearchActive by remember {
        mutableStateOf(false)
    }

    val searchFieldState = rememberTextFieldState(
        initialText = searchQuery
    )

    LaunchedEffect(searchQuery) {
        if (searchFieldState.text.toString() != searchQuery) {
            searchFieldState.setTextAndPlaceCursorAtEnd(searchQuery)
        }
    }

    LaunchedEffect(searchFieldState, onSearchQueryChange) {
        snapshotFlow {
            searchFieldState.text.toString()
        }
            .drop(1)
            .distinctUntilChanged()
            .collect(onSearchQueryChange)
    }

    val focusRequester = remember {
        FocusRequester()
    }

    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    LaunchedEffect(isSearchActive) {
        if (isSearchActive) {
            focusRequester.requestFocus()
        }
    }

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
                    fadeIn(tween(280)) +
                        scaleIn(
                            initialScale = 0.82f,
                            animationSpec = tween(350),
                            transformOrigin = TransformOrigin(0f, 0.5f)
                        )
                    ) togetherWith (
                    fadeOut(tween(180)) +
                        scaleOut(
                            targetScale = 0.88f,
                            animationSpec = tween(250),
                            transformOrigin = TransformOrigin(0f, 0.5f)
                        )
                    ) using SizeTransform(clip = false)
            },
            label = "top_app_bar_search_transition"
        ) { searchActive ->

            if (searchActive) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            keyboardController?.hide()
                            focusManager.clearFocus()
                            isSearchActive = false
                            onSearchQueryChange("")
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(
                                R.string.top_app_bar_close_search
                            )
                        )
                    }

                    BasicTextField(
                        state = searchFieldState,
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
                        lineLimits = TextFieldLineLimits.SingleLine,
                        decorator = { innerTextField ->
                            Box(
                                contentAlignment = Alignment.CenterStart
                            ) {
                                if (searchFieldState.text.isEmpty()) {
                                    Text(
                                        text = stringResource(
                                            R.string.top_app_bar_search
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
            } else {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall
                    )
                }
            }
        }

        if (searchEnabled) {
            IconButton(
                onClick = {
                    if (isSearchActive) {
                        onSearchQueryChange("")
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
                            R.string.top_app_bar_clear_search
                        } else {
                            R.string.top_app_bar_open_search
                        }
                    )
                )
            }
        }
    }
}
