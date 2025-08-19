package com.hemnath.parentalcontrol.ui

import android.content.Context
import android.graphics.Typeface
import android.text.SpannableString
import android.text.style.RelativeSizeSpan
import android.text.style.StyleSpan
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.hemnath.parentalcontrol.R
import com.hemnath.parentalcontrol.helper.CalendarHelper
import com.hemnath.parentalcontrol.helper.PackageHelper.getAppIcon
import com.hemnath.parentalcontrol.helper.PermissionHelper
import com.hemnath.parentalcontrol.helper.UsageStatsHelper
import com.hemnath.parentalcontrol.model.UsageSummary
import com.hemnath.parentalcontrol.view_model.AppScreenViewModel
import com.google.accompanist.drawablepainter.rememberDrawablePainter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScreenTimerScreen(
    isDark: Boolean = isSystemInDarkTheme(),
    navController: NavHostController,
    viewModel: AppScreenViewModel = hiltViewModel()
) {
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
                        text = "Dashboard",
                        fontSize = 24.sp
                    )
                }
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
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
                    }
                }
                item {
                    Text(
                        modifier = Modifier.padding(top = 16.dp, start = 16.dp, bottom = 8.dp),
                        text = "Apps",
                        fontSize = 24.sp
                    )
                }
                val appList = getAppList(context)
                items(appList.size) {
                    val app = appList[it]
                    AppScreenTimerTile(app, viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun AppScreenTimerTile(app: UsageSummary, viewModel: AppScreenViewModel) {
    val appName = app.appName
    val time = formatDateTime(app.useTimeTotal)
    val appScreenTime = time.toString()
    val context = LocalContext.current

    var showTimeDialog by remember {
        mutableStateOf(false)
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .wrapContentHeight()
                .padding(8.dp)
                .clickable { showTimeDialog = true }
        ) {
            val icon = getAppIcon(context, app.packageName)
            Image(
                painter = rememberDrawablePainter(drawable = icon),
                contentDescription = "Icon",
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column(
                modifier = Modifier
                    .width(0.dp)
                    .weight(1f)
            ) {
                Text(text = appName, fontSize = 18.sp, maxLines = 2)
                Text(text = appScreenTime, fontSize = 12.sp)
            }

            Divider(
                color = Color.Red,
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .height(36.dp)
                    .width(1.dp)
            )

            Column(
                modifier = Modifier
                    .wrapContentHeight()
                    .width(48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    imageVector = Icons.Outlined.Info,
                    colorFilter = ColorFilter.tint(color = colorResource(R.color.purple_200)),
                    contentDescription = "Hour glass"
                )
                Text(text = appScreenTime, fontSize = 10.sp)
            }
        }
    }

    if (showTimeDialog) {
        AppTimePickerDialog(onDismissRequest = {
            showTimeDialog = false
        }) { hrs, mins ->
            showTimeDialog = false
            viewModel.saveAppTime(app.packageName,hrs, mins)
        }
    }
}

fun getUsageTime(context: Context): SpannableString {
    val usageTime = UsageStatsHelper.getTodayUsageTime()
    return formatDateTime(usageTime)
}

private fun formatDateTime(usageTime: Long): SpannableString =
    if (usageTime / 60000 < 60) {
        val span = SpannableString(CalendarHelper.toReadableDuration(usageTime))
        span.setSpan(RelativeSizeSpan(4.3f), 0, span.length - 4, 0)
        span.setSpan(StyleSpan(Typeface.BOLD), 0, span.length - 4, 0)
        span.setSpan(RelativeSizeSpan(1.8f), span.length - 4, span.length, 0)
        span
    } else {
        val hour = (usageTime / 3600000).toString()
        val min = ((usageTime % 3600000) / 60000).toString()
        val span = SpannableString("${hour}h  ${min}m")
        span.setSpan(RelativeSizeSpan(4.3f), 0, hour.length, 0)
        span.setSpan(RelativeSizeSpan(4.3f), hour.length + 3, hour.length + 3 + min.length, 0)
        span.setSpan(StyleSpan(Typeface.BOLD), 0, span.length, 0)
        span.setSpan(RelativeSizeSpan(1.8f), hour.length, hour.length + 3, 0)
        span.setSpan(RelativeSizeSpan(1.8f), span.length - 1, span.length, 0)
        span
    }

private fun getAppList(context: Context): List<UsageSummary> {
    return UsageSummary.makeSummary(context, UsageStatsHelper.queryTodayUsage())
}