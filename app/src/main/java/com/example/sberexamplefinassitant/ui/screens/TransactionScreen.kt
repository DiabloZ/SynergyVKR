package com.example.sberexamplefinassitant.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.example.sberexamplefinassitant.domain.model.Transaction
import com.example.sberexamplefinassitant.ui.theme.Dimens
import com.example.sberexamplefinassitant.util.Constants

@Composable
fun TransactionScreen(transactions: List<Transaction>, color: Color) {
    Card(
        modifier = Modifier.fillMaxSize(),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(modifier = Modifier.padding(Dimens.spacing_large)) {
            Text(Constants.TITLE_TRANSACTIONS, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(Dimens.spacing_large))

            if (transactions.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Список транзакций пуст", textAlign = TextAlign.Center)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(Dimens.spacing_medium)) {
                    items(transactions) { transaction ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text(transaction.description, fontWeight = FontWeight.Bold)
                                Text(transaction.date, style = MaterialTheme.typography.bodySmall)
                            }
                            Text(
                                text = "${transaction.amount} ${Constants.CURRENCY_SYMBOL}",
                                color = if (transaction.amount < 0) MaterialTheme.colorScheme.error else Color(0xFF008000)
                            )
                        }
                    }
                }
            }
        }
    }
}
