package com.example.fase3app.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Rule
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.outlined.ExitToApp
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.fase3app.ui.screens.ActionsScreen
import com.example.fase3app.ui.screens.CategoriesScreen
import com.example.fase3app.ui.screens.ClientProfileScreen
import com.example.fase3app.ui.screens.HomeScreen
import com.example.fase3app.ui.screens.LoginScreen
import com.example.fase3app.ui.screens.PhasesScreen
import com.example.fase3app.ui.screens.ProfileScreen
import com.example.fase3app.ui.screens.RequirementsScreen
import com.example.fase3app.ui.screens.ServiceDetailScreen
import com.example.fase3app.ui.screens.ServicesScreen
import com.example.fase3app.ui.screens.SummaryScreen
import com.example.fase3app.viewmodel.AppViewModel
import kotlinx.coroutines.launch

sealed class Screen(val route: String, val title: String) {
    object Login : Screen("login", "Login")
    object Home : Screen("home", "Inicio")
    object Services : Screen("services", "Servicios")
    object Categories : Screen("categories", "Categorías")
    object Actions : Screen("actions", "Acciones")
    object Requirements : Screen("requirements", "Requerimientos")
    object ClientProfile : Screen("client_profile", "Cliente")
    object Phases : Screen("phases", "Fases")
    object Summary : Screen("summary", "Resumen")
    object Profile : Screen("profile", "Perfil")
    object ServiceDetail : Screen("service_detail", "Detalle")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(appViewModel: AppViewModel) {
    val navController = rememberNavController()
    val uiState by appViewModel.uiState.collectAsStateWithLifecycle()

    val drawerItems = listOf(
        Screen.Home,
        Screen.Services,
        Screen.Categories,
        Screen.Actions,
        Screen.Requirements,
        Screen.ClientProfile,
        Screen.Phases,
        Screen.Summary,
        Screen.Profile
    )

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route
    val showDrawer = currentRoute != Screen.Login.route

    val currentTitle = drawerItems.firstOrNull { it.route == currentRoute }?.title ?: "Deuber"

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = showDrawer,
        drawerContent = {
            if (showDrawer) {
                ModalDrawerSheet(
                    modifier = Modifier.fillMaxHeight(),
                    drawerContainerColor = Color.Black,
                    drawerContentColor = Color.White
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxHeight()
                            .padding(vertical = 20.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "DEUBER",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                            )

                            Text(
                                text = "Cliente Demo\ncliente@empresa.com",
                                color = Color.White.copy(alpha = 0.85f),
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            drawerItems.forEach { screen ->
                                val selected =
                                    currentDestination?.hierarchy?.any { it.route == screen.route } == true

                                val icon = when (screen.route) {
                                    Screen.Home.route -> Icons.Default.Home
                                    Screen.Services.route -> Icons.Default.Build
                                    Screen.Categories.route -> Icons.Default.Category
                                    Screen.Actions.route -> Icons.Default.List
                                    Screen.Requirements.route -> Icons.Default.Rule
                                    Screen.ClientProfile.route -> Icons.Default.Store
                                    Screen.Phases.route -> Icons.Default.DateRange
                                    Screen.Summary.route -> Icons.Default.List
                                    else -> Icons.Default.Person
                                }

                                NavigationDrawerItem(
                                    label = {
                                        Text(
                                            screen.title,
                                            color = if (selected) Color.Black else Color.White
                                        )
                                    },
                                    selected = selected,
                                    onClick = {
                                        scope.launch { drawerState.close() }
                                        navController.navigate(screen.route) {
                                            launchSingleTop = true
                                            restoreState = true
                                            popUpTo(Screen.Home.route) { saveState = true }
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = icon,
                                            contentDescription = screen.title,
                                            tint = if (selected) Color.Black else Color.White
                                        )
                                    },
                                    colors = NavigationDrawerItemDefaults.colors(
                                        selectedContainerColor = Color.White,
                                        unselectedContainerColor = Color.Transparent
                                    ),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Column {
                            HorizontalDivider(
                                modifier = Modifier.padding(horizontal = 20.dp),
                                color = Color.White.copy(alpha = 0.2f)
                            )

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ExitToApp,
                                    contentDescription = "Cerrar sesión",
                                    tint = Color.White
                                )
                                Text(
                                    text = "Cerrar sesión",
                                    color = Color.White,
                                    modifier = Modifier.padding(start = 12.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                if (showDrawer) {
                    CenterAlignedTopAppBar(
                        title = {
                            Text(currentTitle)
                        },
                        navigationIcon = {
                            IconButton(
                                onClick = {
                                    scope.launch { drawerState.open() }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Menu,
                                    contentDescription = "Abrir menú"
                                )
                            }
                        },
                        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background
                        )
                    )
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = if (uiState.isLoggedIn) Screen.Home.route else Screen.Login.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Screen.Login.route) {
                    LoginScreen(
                        errorMessage = uiState.loginError,
                        onLogin = { email, password ->
                            appViewModel.login(email, password)
                            if (appViewModel.uiState.value.isLoggedIn) {
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(Screen.Login.route) { inclusive = true }
                                }
                            }
                        }
                    )
                }

                composable(Screen.Home.route) {
                    HomeScreen(
                        mission = uiState.mission,
                        vision = uiState.vision,
                        userName = uiState.user?.name ?: "Invitado"
                    )
                }

                composable(Screen.Services.route) {
                    ServicesScreen(
                        services = uiState.services,
                        onServiceClick = { service ->
                            appViewModel.selectService(service)
                            navController.navigate(Screen.ServiceDetail.route)
                        }
                    )
                }

                composable(Screen.Categories.route) {
                    CategoriesScreen(categories = uiState.categories)
                }

                composable(Screen.Actions.route) {
                    ActionsScreen(actions = uiState.actions)
                }

                composable(Screen.Requirements.route) {
                    RequirementsScreen(requirements = uiState.requirements)
                }

                composable(Screen.ClientProfile.route) {
                    ClientProfileScreen(profile = uiState.clientProfile)
                }

                composable(Screen.Phases.route) {
                    PhasesScreen(phases = uiState.phases)
                }

                composable(Screen.Summary.route) {
                    SummaryScreen(uiState)
                }

                composable(Screen.ServiceDetail.route) {
                    uiState.selectedService?.let { service ->
                        ServiceDetailScreen(service = service)
                    }
                }

                composable(Screen.Profile.route) {
                    ProfileScreen(
                        user = uiState.user,
                        onLogout = {
                            appViewModel.logout()
                            navController.navigate(Screen.Login.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    )
                }
            }
        }
    }
}