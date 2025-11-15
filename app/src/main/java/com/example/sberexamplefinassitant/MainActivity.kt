
package com.example.sberexamplefinassitant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.ViewModelProvider
import com.example.sberexamplefinassitant.ui.screens.AnalyticsScreen
import com.example.sberexamplefinassitant.ui.screens.LoginScreen
import com.example.sberexamplefinassitant.ui.screens.TransactionScreen
import com.example.sberexamplefinassitant.ui.screens.UpcomingTransactionsScreen
import com.example.sberexamplefinassitant.ui.theme.Dimens
import com.example.sberexamplefinassitant.ui.theme.SberExampleFinAssitantTheme
import com.example.sberexamplefinassitant.ui.viewmodel.IMainViewModel
import com.example.sberexamplefinassitant.ui.viewmodel.LoginViewModel
import com.example.sberexamplefinassitant.ui.viewmodel.MainViewModel
import com.example.sberexamplefinassitant.util.Constants
import kotlinx.coroutines.launch
import javax.inject.Inject

private val pastelRed = Color(0xFFFFF0F0)
private val pastelGreen = Color(0xFFF0FFF0)
private val pastelBlue = Color(0xFFF0F8FF)
private val tabRowColor = Color(0xFFF5F5F5)

class MainActivity : ComponentActivity() {

    @Inject
    lateinit var viewModelFactory: ViewModelProvider.Factory

    private val loginViewModel: LoginViewModel by viewModels { viewModelFactory }
    private val mainViewModel: MainViewModel by viewModels { viewModelFactory }

    override fun onCreate(savedInstanceState: Bundle?) {
        (application as MainApplication).appComponent.inject(this)
        super.onCreate(savedInstanceState)
        setContent {
            SberExampleFinAssitantTheme {
                var isLoggedIn by remember { mutableStateOf(false) }

                if (isLoggedIn) {
                    TabbedScreen(mainViewModel)
                } else {
                    LoginScreen(viewModel = loginViewModel, onLoginSuccess = { isLoggedIn = true })
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TabbedScreen(viewModel: IMainViewModel) {
    val state = viewModel.state.value
    val pagerState = rememberPagerState { 3 }
    val coroutineScope = rememberCoroutineScope()
    val tabs = listOf(Constants.TAB_TRANSACTIONS, Constants.TAB_ANALYTICS, Constants.TAB_UPCOMING)
    val cardColors = listOf(pastelRed, pastelGreen, pastelBlue)

    LaunchedEffect(Unit) {
        viewModel.loadData()
    }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            TabRow(
                selectedTabIndex = pagerState.currentPage,
                containerColor = tabRowColor,
                indicator = { },
                divider = { }
            ) {
                tabs.forEachIndexed { index, title ->
                    val selected = pagerState.currentPage == index
                    Tab(
                        modifier = Modifier.background(if (selected) cardColors[index] else tabRowColor),
                        selected = selected,
                        onClick = { coroutineScope.launch { pagerState.animateScrollToPage(index) } },
                        text = { Text(title) },
                        selectedContentColor = colorScheme.primary,
                        unselectedContentColor = colorScheme.onSurfaceVariant
                    )
                }
            }

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                if (state.isLoading && state.transactions.isEmpty()) {
                    CircularProgressIndicator(modifier = Modifier.testTag("loading_indicator"))
                } else if (state.error.isNotBlank()) {
                    Text(
                        text = "${Constants.NETWORK_ERROR_PREFIX}${state.error}",
                        color = colorScheme.error,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = Dimens.spacing_large)
                    )
                } else {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(Dimens.spacing_large),
                        pageSpacing = Dimens.spacing_large
                    ) { page ->
                        when (page) {
                            0 -> TransactionScreen(transactions = state.transactions, color = cardColors[0])
                            1 -> AnalyticsScreen(analytics = state.analytics, color = cardColors[1])
                            2 -> UpcomingTransactionsScreen(color = cardColors[2])
                        }
                    }
                }
            }
        }
    }
}
