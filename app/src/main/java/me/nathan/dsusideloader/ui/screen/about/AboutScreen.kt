package me.nathan.dsusideloader.ui.screen.about

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import me.nathan.dsusideloader.R
import me.nathan.dsusideloader.ui.cards.AppInfoCard
import me.nathan.dsusideloader.ui.components.ApplicationScreen
import me.nathan.dsusideloader.ui.components.PreferenceItem
import me.nathan.dsusideloader.ui.components.SegmentedColumn
import me.nathan.dsusideloader.ui.components.TopBar
import me.nathan.dsusideloader.ui.screen.Destinations

object AboutLinks {
    const val CONTRIBUTORS_URL = "https://github.com/imnathanzero/DSU-Sideloader/graphs/contributors"
    const val REPOSITORY_URL = "https://github.com/imnathanzero/DSU-Sideloader"
    const val WSTXDA_GITHUB = "https://github.com/WSTxda"
    const val VEGABOBO_GITHUB = "https://github.com/VegaBobo"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    navigate: (String) -> Unit,
    aboutViewModel: AboutViewModel = hiltViewModel(),
) {
    val uiState by aboutViewModel.uiState.collectAsStateWithLifecycle()
    val uriHandler = LocalUriHandler.current
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        aboutViewModel.resetDeveloperOptionsCounter()
        uiState.toastDisplay.collectLatest {
            when (it) {
                DevOptToastDisplay.ENABLED_DEV_OPT ->
                    Toast.makeText(
                        context,
                        context.getString(R.string.developer_options_enabled),
                        Toast.LENGTH_LONG,
                    ).show()

                DevOptToastDisplay.DISABLED_DEV_OPT ->
                    Toast.makeText(
                        context,
                        context.getString(R.string.developer_options_disabled),
                        Toast.LENGTH_LONG,
                    ).show()

                else -> {}
            }
        }
    }

    ApplicationScreen(
        modifier = Modifier.padding(horizontal = 16.dp),
        topBar = {
            TopBar(
                barTitle = stringResource(id = R.string.about),
                scrollBehavior = it,
                onClickBackButton = { navigate(Destinations.Up) },
            )
        },
    ) {
        AppInfoCard(
            onClickImage = { aboutViewModel.onClickImage() },
        )
        SegmentedColumn(
            title = stringResource(id = R.string.application),
            items = listOf(
                {
                    PreferenceItem(
                        title = stringResource(id = R.string.github_repo),
                        description = stringResource(id = R.string.github_repo_description),
                        showArrow = true,
                        onClick = { uriHandler.openUri(AboutLinks.REPOSITORY_URL) },
                    )
                },
                {
                    PreferenceItem(
                        title = stringResource(id = R.string.libraries_title),
                        description = stringResource(id = R.string.libraries_description),
                        showArrow = true,
                        onClick = { navigate(Destinations.Libraries) },
                    )
                },
            ),
        )
        val translators = stringResource(id = R.string.translators_list)
        SegmentedColumn(
            title = stringResource(id = R.string.collaborators),
            items = buildList {
                add {
                    PreferenceItem(
                        title = "VegaBobo",
                        description = stringResource(id = R.string.role_developer),
                        showArrow = true,
                        onClick = { uriHandler.openUri(AboutLinks.VEGABOBO_GITHUB) },
                    )
                }
                add {
                    PreferenceItem(
                        title = "WSTxda",
                        description = stringResource(id = R.string.role_design_icon),
                        showArrow = true,
                        onClick = { uriHandler.openUri(AboutLinks.WSTXDA_GITHUB) },
                    )
                }
                if (translators.isNotEmpty() && translators != "translators_list") {
                    add {
                        PreferenceItem(
                            title = stringResource(id = R.string.translators_title),
                            description = translators,
                        )
                    }
                }
                add {
                    PreferenceItem(
                        title = stringResource(id = R.string.contributors_title),
                        description = stringResource(id = R.string.contributors_text),
                        showArrow = true,
                        onClick = { uriHandler.openUri(AboutLinks.CONTRIBUTORS_URL) },
                    )
                }
            },
        )
    }
}
