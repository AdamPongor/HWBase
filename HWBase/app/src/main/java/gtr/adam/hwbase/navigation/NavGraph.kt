package gtr.adam.hwbase.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.EaseIn
import androidx.compose.animation.core.EaseOut
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import gtr.adam.hwbase.feature.HWDetialScreen.HWDetailScreen
import gtr.adam.hwbase.feature.HWListScreen.HWListScreen
import gtr.adam.hwbase.feature.HWState
import gtr.adam.hwbase.feature.HWViewModel

@Composable
fun NavGraph(navcontroller: NavHostController, viewModel: HWViewModel) {
    NavHost(
        navController = navcontroller,
        startDestination = Screen.OwnedList.route,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None },
    ) {
        composable (
            route = Screen.OwnedList.route,
            enterTransition = { slideInHorizontally(animationSpec = tween(300), initialOffsetX = { -it }) },
            exitTransition = {
                when (targetState.destination.route) {
                    Screen.Detail.route -> slideOutVertically(animationSpec = tween(300), targetOffsetY = { it })
                    else -> slideOutHorizontally(animationSpec = tween(300), targetOffsetX = { -it })
                }
                             },
            popEnterTransition = { slideInVertically(animationSpec = tween(300), initialOffsetY = { it }) }
        ) {
            HWListScreen(
                owned = true,
                onDetails = { carId -> navcontroller.navigate(route = Screen.Detail.createRoute(carId)) },
                viewModel
            )
        }
        composable (
            route = Screen.WishList.route,
            enterTransition = { slideInHorizontally(animationSpec = tween(300), initialOffsetX = { it }) },
            exitTransition = {
                when (targetState.destination.route) {
                    Screen.Detail.route -> slideOutVertically(animationSpec = tween(300), targetOffsetY = { it })
                    else -> slideOutHorizontally(animationSpec = tween(300), targetOffsetX = { it })
                }
            },
            popEnterTransition = { slideInVertically(animationSpec = tween(300), initialOffsetY = { it }) }
        ) {
            HWListScreen(
                owned = false,
                onDetails = { carId -> navcontroller.navigate(route = Screen.Detail.createRoute(carId)) },
                viewModel
            )
        }
        composable (
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument("carId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                },
            ),
            enterTransition = { slideInVertically(animationSpec = tween(300, easing = EaseIn), initialOffsetY = { -it }) },
            popExitTransition = { slideOutVertically(animationSpec = tween(300, easing = EaseOut), targetOffsetY = { -it }) }
        ) { backStackEntry ->
            val carIdString = backStackEntry.arguments?.getString("carId")
            val carId = carIdString?.toLongOrNull()

            HWDetailScreen (
                carId = carId,
                onBack = { navcontroller.popBackStack() },
                viewModel
            )
        }
    }
}