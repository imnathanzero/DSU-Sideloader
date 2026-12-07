package me.nathan.dsusideloader.ui.screen.libraries

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mikepenz.aboutlibraries.Libs
import com.mikepenz.aboutlibraries.util.withContext
import me.nathan.dsusideloader.R
import me.nathan.dsusideloader.ui.components.ApplicationScreen
import me.nathan.dsusideloader.ui.components.DynamicListItem
import me.nathan.dsusideloader.ui.components.PreferenceItem
import me.nathan.dsusideloader.ui.components.SimpleCard
import me.nathan.dsusideloader.ui.components.TopBar
import me.nathan.dsusideloader.ui.screen.Destinations

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibrariesScreen(
    navigate: (String) -> Unit,
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val libraries = remember(context) {
        runCatching {
            Libs.Builder().withContext(context).build().libraries
        }.getOrDefault(emptyList())
    }

    val appBarState = rememberTopAppBarState()
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(appBarState)

    ApplicationScreen(
        enableDefaultScrollBehavior = false,
        columnContent = false,
        modifier = Modifier
            .nestedScroll(scrollBehavior.nestedScrollConnection)
            .padding(horizontal = 16.dp),
        topBar = {
            TopBar(
                barTitle = stringResource(id = R.string.libraries_title),
                scrollBehavior = scrollBehavior,
                onClickBackButton = { navigate(Destinations.Up) },
            )
        },
    ) {
        if (libraries.isEmpty()) {
            SimpleCard(
                text = stringResource(id = R.string.no_libraries_found),
            )
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(libraries.size) { index ->
                    val thisLibrary = libraries[index]
                    val licenses = thisLibrary.licenses.joinToString(", ") { it.name }
                    val urlToOpen = thisLibrary.website.orEmpty()
                    DynamicListItem(listLength = libraries.size - 1, currentValue = index) {
                        PreferenceItem(
                            title = thisLibrary.name,
                            description = licenses,
                            showArrow = urlToOpen.isNotEmpty(),
                            onClick = if (urlToOpen.isNotEmpty()) {
                                { uriHandler.openUri(urlToOpen) }
                            } else {
                                null
                            },
                        )
                    }
                }
                item { Spacer(modifier = Modifier.padding(26.dp)) }
            }
        }
    }
}
