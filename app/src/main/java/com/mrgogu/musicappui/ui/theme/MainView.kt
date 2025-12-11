package com.mrgogu.musicappui.ui



import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.mrgogu.musicappui.Screen
import com.mrgogu.musicappui.screenInDrawer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.mrgogu.musicappui.AccountDialog
import com.mrgogu.musicappui.AccountView
import com.mrgogu.musicappui.BrowseScreen
import com.mrgogu.musicappui.LibraryL
import com.mrgogu.musicappui.MainViewModel
import com.mrgogu.musicappui.R

import com.mrgogu.musicappui.Subscription
import com.mrgogu.musicappui.screensInBottom
import com.mrgogu.musicappui.ui.theme.Home



@Composable
fun MainView(){

    val scaffoldState : ScaffoldState = rememberScaffoldState()
    val scope: CoroutineScope = rememberCoroutineScope()
    val viewModel : MainViewModel = viewModel ()
    val dialogOpen = remember {
        mutableStateOf(false)
    }

    //Allows us to find on which screen we current are
    val controller : NavController = rememberNavController()
    val navBackStackEntry by controller.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val currentScreen = remember {
        viewModel.currentScreen.value
    }
    val isSheetFullScreen by remember { mutableStateOf(false) }
    val modifier = if(isSheetFullScreen) Modifier.fillMaxSize() else Modifier.fillMaxWidth()

    val title = remember{
        mutableStateOf(currentScreen.title)
    }

    val modalSheetState = rememberModalBottomSheetState(
        initialValue = ModalBottomSheetValue.Hidden,
        confirmValueChange = {it != ModalBottomSheetValue.HalfExpanded}
    )

    val roundedCornerRadius = if(isSheetFullScreen) 0.dp else 12.dp

    val bottomBar: @Composable () -> Unit ={
        if (currentScreen is Screen.DrawerScreen || currentScreen is Screen.BottomScreen.Home){
            BottomNavigation(modifier = Modifier.wrapContentSize()) {
                screensInBottom.forEach{
                    item ->
                    val isSelected =   currentRoute == item.bRoute
                    Log.d("Navigation","Item: ${item.bTitle}, Current Route: $currentRoute, is selected: $isSelected")

                    val tint =  if(isSelected) Color.White else Color.Black
                    BottomNavigationItem(selected = currentRoute == item.bRoute,
                        onClick = {controller.navigate(item.bRoute)
                                  title.value = item.bTitle},
                        icon = {
                            Icon(tint = tint, painter = painterResource(id = item.icon), contentDescription = item.bTitle)
                               },
                        label = {
                            Text(text = item.bTitle, color = tint)},
                        selectedContentColor = Color.White,
                        unselectedContentColor =  Color.Black
                    )
                }
            }
        }
    }

    ModalBottomSheetLayout(
        sheetState = modalSheetState,
        sheetShape = RoundedCornerShape(topEnd = roundedCornerRadius, topStart = roundedCornerRadius),
        sheetContent = {
        MoreBottomSheet(modifier = modifier) }
        )
    {
        Scaffold(
            bottomBar = bottomBar,
            topBar = {
                TopAppBar(title = {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Text(text = title.value)
                    }
                }, actions ={
                    IconButton(
                        onClick = {
                            scope.launch {
                                if (modalSheetState.isVisible)
                                    modalSheetState.hide()
                                else modalSheetState.show()
                            }
                        }
                    ) {
                        Icon(imageVector = Icons.Default.MoreVert, contentDescription = null)
                    }
                } ,
                    modifier = Modifier.height(80.dp),
                    navigationIcon = { IconButton(onClick = {
                        // Open a drawer
                        scope.launch {
                            scaffoldState.drawerState.open()
                        }
                    }, modifier = Modifier.height(30.dp).wrapContentHeight(Alignment.Top)){
                        Icon(imageVector = Icons.Default.AccountCircle, contentDescription = "Menu")
                    } }, backgroundColor = Color(0xFF6200EE)
                )
                Spacer(modifier = Modifier.padding(60.dp))
            }
            , scaffoldState = scaffoldState,
            drawerContent = {
                LazyColumn(Modifier.padding(16.dp)) {
                    items(screenInDrawer){
                            item ->
                        DrawerItem(selected = currentRoute == item.dRoute, item =item) {
                            scope.launch {
                                //Closes drawer when click on option
                                scaffoldState.drawerState.close()
                            }
                            if(item.dRoute == "add_account"){
                                dialogOpen.value = true
                            }else{
                                controller.navigate(item.dRoute)
                                title.value = item.dTitle
                            }
                        }
                    }
                }
            }
        )
        {
            Navigation(navController = controller, viewModel = viewModel, pd =it)

            AccountDialog(dialogOpen = dialogOpen)
        }
    }
    }



@Composable
fun DrawerItem(
    selected : Boolean,
    item : Screen.DrawerScreen,
    onDrawerItemClicked:() -> Unit
){
    val background = if(selected) Color.LightGray else Color.White
    Row(
        Modifier.fillMaxWidth().
        padding(horizontal = 8.dp, vertical = 16.dp).
        background(background)
            .clickable{
                onDrawerItemClicked()
            }
    ){
        Icon(painter = painterResource(id =item.icon),
            contentDescription = item.dTitle,
            Modifier.padding(end =8.dp, start = 4.dp)
        )
        Text(
            text = item.dTitle,
            style = MaterialTheme.typography.h5
        )

    }
}

@Composable
fun MoreBottomSheet(modifier: Modifier){
    Box(modifier = modifier.fillMaxWidth().height(300.dp).background(MaterialTheme.colors.primarySurface)) {
        Column(modifier.padding(16.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Row(modifier.padding(16.dp)) {
                Icon(modifier = Modifier.padding(end = 8.dp), painter = painterResource(id = R.drawable.outline_settings_24), contentDescription = "")
                Text("Settings", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
            }
            Row(modifier.padding(16.dp)) {
                Icon(modifier = Modifier.padding(end = 8.dp), painter = painterResource(id = R.drawable.outline_share_24), contentDescription = "")
                Text("Share", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
            }
            Row(modifier.padding(16.dp)) {
                Icon(modifier = Modifier.padding(end = 8.dp), painter = painterResource(id = R.drawable.outline_help_24), contentDescription = "")
                Text("Help", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun Navigation(navController: NavController, viewModel: MainViewModel,pd:PaddingValues){

    NavHost(navController = navController as NavHostController,
        startDestination = Screen.BottomScreen.Home.bRoute, modifier = Modifier.padding(pd)){
        composable(Screen.BottomScreen.Home.bRoute){
            Home()
        }
        composable(Screen.BottomScreen.Library.bRoute){
            LibraryL()
        }
        composable(Screen.BottomScreen.Browse.bRoute){
            BrowseScreen()
        }

        composable(Screen.DrawerScreen.Account.route){
            AccountView()
        }
        composable(Screen.DrawerScreen.Subscription.route) {
            Subscription()
        }
    }
}