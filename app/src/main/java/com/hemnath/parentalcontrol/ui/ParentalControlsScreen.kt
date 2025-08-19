package com.hemnath.parentalcontrol.ui

import android.text.SpannableString
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.hemnath.parentalcontrol.AppScreenTimerDes
import com.hemnath.parentalcontrol.R
import com.hemnath.parentalcontrol.helper.PermissionHelper
import com.hemnath.parentalcontrol.model.ToolsModel
import com.hemnath.parentalcontrol.view_model.AppScreenViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParentalControlsScreen(
    isDark: Boolean = isSystemInDarkTheme(),
    navController: NavHostController,
    viewModel: AppScreenViewModel = hiltViewModel()
) {
    val list = listOf(
        ToolsModel("App Timer", "Tap to set up"),
        ToolsModel("Work Mode", "Block distracting apps"),
        ToolsModel("Rest Mode", "Take a break"),
    )

    val context = LocalContext.current
    val totalScreenTime = if (PermissionHelper.hasAppUsagePermission(context)) {
        getUsageTime(context)
    } else {
        PermissionHelper.getAppUsagePermission(context)
        SpannableString("")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    Image(
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .clickable {
                                navController.popBackStack()
                            },
                        colorFilter = ColorFilter.tint(color = Color.Black),
                        imageVector = Icons.Filled.ArrowBack, contentDescription = "Back"
                    )
                },
                title = { },
                actions = {
                    Image(
                        imageVector = Icons.Filled.MoreVert,
                        colorFilter = ColorFilter.tint(color = Color.Black),
                        contentDescription = "More vertical"
                    )
                }
            )
        }
    ) { paddingValues ->
        Surface(modifier = Modifier.padding(paddingValues)) {
            LazyColumn {
                item {
                    Text(
                        modifier = Modifier.padding(vertical = 16.dp, horizontal = 16.dp),
                        text = "Digital Wellbeing and parental controls",
                        fontSize = 24.sp
                    )
                }
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            modifier = Modifier
                                .background(
                                    color = if (isDark) Color.DarkGray else Color.LightGray,
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 2.dp),
                            text = "Screen Time",
                            color = if (isDark) Color.White else Color.Black
                        )
                        Text(text = totalScreenTime.toString(), fontSize = 22.sp)
                        Text(text = "Today")
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                }
                item {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            imageVector = Icons.Filled.DateRange,
                            colorFilter = ColorFilter.tint(color = colorResource(R.color.purple_200)),
                            contentDescription = "More vertical"
                        )
                        Text(
                            modifier = Modifier.padding(horizontal = 8.dp),
                            text = "Your Digital Wellbeing tools",
                            fontSize = 20.sp
                        )
                    }
                }
                items(list.size) {
                    val item = list[it]
                    ListItem(
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .clickable {
                                navController.navigate(AppScreenTimerDes.route)
                            },
                        headlineContent = { Text(item.title, fontSize = 18.sp) },
                        supportingContent = { Text(item.subTitle) },
                    )
                }
            }
        }
    }
}
