package gtr.adam.hwbase.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.PlaylistAddCheck
import androidx.compose.material.icons.filled.PlaylistRemove
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import gtr.adam.hwbase.R
import gtr.adam.hwbase.feature.HWViewModel
import gtr.adam.hwbase.ui.common.LabeledIconButton

@Composable
fun NavBar(
    navcontroller: NavHostController = rememberNavController(),
    viewModel: HWViewModel = hiltViewModel()
){

    val state by viewModel.state.collectAsStateWithLifecycle()

    val currentDestination = navcontroller.currentBackStackEntryAsState().value?.destination?.route

    val selectedColor = MaterialTheme.colorScheme.primaryContainer
    val unSelectedColor = MaterialTheme.colorScheme.surfaceContainer


    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton =  {
            if (currentDestination != Screen.Detail.route) {
                FloatingActionButton(
                    modifier = Modifier
                        .offset(y = (96).dp)
                        .size(100.dp),
                    shape = CircleShape,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    onClick = {
                        navcontroller.navigate(route = Screen.Detail.createRoute(null))
                    },
                ) {
                    Icon(
                        modifier = Modifier
                            .fillMaxSize(0.9f),
                        painter = painterResource(R.drawable.th_logo),
                        contentDescription = "Add"
                    )
                }
            }
        },
        floatingActionButtonPosition = FabPosition.Center,
        bottomBar = {
            if (currentDestination != Screen.Detail.route) {
                BottomAppBar(
                    contentPadding = PaddingValues(0.dp)
                ) {
                    LabeledIconButton(
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        color = if (currentDestination == Screen.OwnedList.route) selectedColor else unSelectedColor,
                        onClick = {
                            if (currentDestination != Screen.OwnedList.route){
                                navcontroller.navigate(route = Screen.OwnedList.route) {
                                    popUpTo(navcontroller.currentDestination?.route ?: Screen.WishList.route) {
                                        inclusive = true
                                    }
                                    launchSingleTop = true
                                }
                            }

                        }
                    ) {
                        Icon(
                            modifier = Modifier
                                .fillMaxHeight(0.8f)
                                .aspectRatio(1f),
                            imageVector = Icons.AutoMirrored.Filled.PlaylistAddCheck,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            contentDescription = "Owned"
                        )
                    }
                    Box(
                        Modifier
                            .background(if (currentDestination == Screen.OwnedList.route) selectedColor else unSelectedColor,)
                            .weight(0.5f, true)
                            .fillMaxHeight()
                    )

                    Box(
                        Modifier
                            .background(if (currentDestination == Screen.WishList.route) selectedColor else unSelectedColor,)
                            .weight(0.5f, true)
                            .fillMaxHeight()
                    )
                    LabeledIconButton(
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        color = if (currentDestination == Screen.WishList.route) selectedColor else unSelectedColor,
                        onClick = {
                            if (currentDestination != Screen.WishList.route){
                                navcontroller.navigate(route = Screen.WishList.route) {
                                    popUpTo(navcontroller.currentDestination?.route ?: Screen.OwnedList.route) {
                                        inclusive = true
                                    }
                                    launchSingleTop = true
                                }
                            }
                        }
                    ) {
                        Icon(
                            modifier = Modifier
                                .fillMaxHeight(0.8f)
                                .aspectRatio(1f),
                            imageVector = Icons.Filled.PlaylistRemove,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            contentDescription = "Wishlist"
                        )
                    }
                }
            }
        }
    ){ innerPadding ->

        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
        ) {
            NavGraph(navcontroller, viewModel)
        }
    }
}

@Preview
@Composable
fun NavBarPreview( ){
    NavBar()
}