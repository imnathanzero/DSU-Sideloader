package me.nathan.dsusideloader.ui.screen

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import me.nathan.dsusideloader.R
import me.nathan.dsusideloader.ui.components.BottomNavBar
import me.nathan.dsusideloader.ui.components.BottomNavItem
import me.nathan.dsusideloader.ui.components.LocalMainPagerState
import me.nathan.dsusideloader.ui.components.PagerFlingSnapSpec
import me.nathan.dsusideloader.ui.components.rememberMainPagerState
import me.nathan.dsusideloader.ui.screen.about.AboutScreen
import me.nathan.dsusideloader.ui.screen.adb.AdbScreen
import me.nathan.dsusideloader.ui.screen.home.Home
import me.nathan.dsusideloader.ui.screen.libraries.LibrariesScreen
import me.nathan.dsusideloader.ui.screen.settings.Settings

object Destinations {
    const val Main = "main"
    const val ADBInstallation = "adb_installation"
    const val About = "about"
    const val Libraries = "libraries"
    const val Up = "up"
}

private val bottomNavItems = listOf(
    BottomNavItem(
        labelRes = R.string.home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
    ),
    BottomNavItem(
        labelRes = R.string.settings,
        selectedIcon = Icons.Filled.Settings,
        unselectedIcon = Icons.Outlined.Settings,
    ),
)

@Composable
fun Navigation() {
    val navController = rememberNavController()

    fun navigate(destination: String) {
        if (destination == Destinations.Up) {
            navController.navigateUp()
        } else {
            navController.navigate(destination) {
                launchSingleTop = true
            }
        }
    }

    val subEnter = slideInHorizontally(initialOffsetX = { it / 4 }, animationSpec = tween(260)) + fadeIn(tween(220))
    val subExit = slideOutHorizontally(targetOffsetX = { it / 4 }, animationSpec = tween(220)) + fadeOut(tween(180))
    val mainPopEnter = fadeIn(tween(220))
    val mainExit = fadeOut(tween(180))

    NavHost(
        navController = navController,
        startDestination = Destinations.Main,
        modifier = Modifier.fillMaxSize(),
    ) {
        composable(
            route = Destinations.Main,
            enterTransition = { mainPopEnter },
            exitTransition = { mainExit },
            popEnterTransition = { mainPopEnter },
            popExitTransition = { mainExit },
        ) {
            MainScreen(navigate = { navigate(it) })
        }
        composable(
            route = Destinations.ADBInstallation,
            enterTransition = { subEnter },
            exitTransition = { subExit },
            popEnterTransition = { mainPopEnter },
            popExitTransition = { subExit },
        ) {
            AdbScreen(navigate = { navigate(it) })
        }
        composable(
            route = Destinations.About,
            enterTransition = { subEnter },
            exitTransition = { subExit },
            popEnterTransition = { mainPopEnter },
            popExitTransition = { subExit },
        ) {
            AboutScreen(navigate = { navigate(it) })
        }
        composable(
            route = Destinations.Libraries,
            enterTransition = { subEnter },
            exitTransition = { subExit },
            popEnterTransition = { mainPopEnter },
            popExitTransition = { subExit },
        ) {
            LibrariesScreen(navigate = { navigate(it) })
        }
    }
}

@Composable
private fun MainScreen(
    navigate: (String) -> Unit,
) {
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { bottomNavItems.size })
    val mainPagerState = rememberMainPagerState(pagerState = pagerState)

    val currentPage = mainPagerState.pagerState.currentPage
    LaunchedEffect(currentPage) {
        mainPagerState.syncPage()
    }

    BackHandler(enabled = mainPagerState.selectedPage != 0) {
        mainPagerState.animateToPage(0)
    }

    CompositionLocalProvider(
        LocalMainPagerState provides mainPagerState,
    ) {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                BottomNavBar(items = bottomNavItems)
            },
        ) { innerPadding ->
            val bottomInnerPadding = innerPadding.calculateBottomPadding()
            val settledPage = mainPagerState.pagerState.settledPage

            HorizontalPager(
                state = mainPagerState.pagerState,
                modifier = Modifier.fillMaxSize(),
                beyondViewportPageCount = 1,
                userScrollEnabled = true,
                pageNestedScrollConnection = PagerDefaults.pageNestedScrollConnection(
                    state = mainPagerState.pagerState,
                    orientation = Orientation.Horizontal,
                ),
                flingBehavior = PagerDefaults.flingBehavior(
                    state = mainPagerState.pagerState,
                    snapAnimationSpec = PagerFlingSnapSpec,
                ),
            ) { page ->
                val isCurrentPage = page == settledPage
                when (page) {
                    0 -> Home(
                        navigate = navigate,
                        bottomInnerPadding = bottomInnerPadding,
                        isCurrentPage = isCurrentPage,
                    )
                    1 -> Settings(
                        navigate = navigate,
                        bottomInnerPadding = bottomInnerPadding,
                        isCurrentPage = isCurrentPage,
                    )
                }
            }
        }
    }
}
