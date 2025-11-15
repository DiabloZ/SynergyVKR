package com.example.sberexamplefinassitant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.sberexamplefinassitant.ui.theme.Dimens
import com.example.sberexamplefinassitant.util.Constants

@Composable
fun UpcomingTransactionsScreen(color: Color) {
    val upcomingExpenses = listOf(
        Constants.MORTGAGE to "35000 ${Constants.CURRENCY_SYMBOL}",
        Constants.CREDIT to "15000 ${Constants.CURRENCY_SYMBOL}",
        Constants.UTILITIES to "5500 ${Constants.CURRENCY_SYMBOL}",
        Constants.INTERNET_TV to "800 ${Constants.CURRENCY_SYMBOL}",
        Constants.KIDS_STUFF to "4000 ${Constants.CURRENCY_SYMBOL}",
        Constants.SUBSCRIPTIONS to "599 ${Constants.CURRENCY_SYMBOL}"
    )

    Card(
        modifier = Modifier.fillMaxSize(),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            LazyColumn(modifier = Modifier.padding(Dimens.spacing_large)) {
                item {
                    Text(Constants.TITLE_UPCOMING, style = MaterialTheme.typography.headlineMedium)
                    Spacer(modifier = Modifier.height(Dimens.spacing_large))
                }

                items(upcomingExpenses) { (name, amount) ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = Dimens.spacing_small),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(name, fontWeight = FontWeight.Bold)
                        Text(amount, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.error)
                    }
                    Divider(color = Color.Gray.copy(alpha = 0.2f))
                }

                item {
                    Spacer(modifier = Modifier.height(Dimens.spacing_xlarge))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.upcoming_recommendation_card_elevation),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Row(
                            modifier = Modifier.padding(Dimens.upcoming_recommendation_icon_padding),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = Constants.RECOMMENDATION_ICON_DESC,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(Dimens.spacing_medium))
                            Text(
                                text = Constants.RECOMMENDATION_TEXT,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}
