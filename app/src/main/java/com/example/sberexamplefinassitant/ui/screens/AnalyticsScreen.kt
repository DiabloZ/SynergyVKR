package com.example.sberexamplefinassitant.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import com.example.sberexamplefinassitant.domain.model.AnalyticsData
import com.example.sberexamplefinassitant.ui.theme.Dimens
import com.example.sberexamplefinassitant.util.Constants
import kotlin.random.Random

@Composable
fun AnalyticsScreen(analytics: List<AnalyticsData>, color: Color) {
    val totalAmount = analytics.sumOf { it.amount }
    val colors = remember { analytics.map { Color(Random.nextInt(256), Random.nextInt(256), Random.nextInt(256)) } }

    Card(
        modifier = Modifier.fillMaxSize(),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(
            modifier = Modifier.padding(Dimens.spacing_large),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(Constants.TITLE_ANALYTICS, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(Dimens.spacing_large))

            if (analytics.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Данные для аналитики отсутствуют", textAlign = TextAlign.Center)
                }
            } else {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(modifier = Modifier.size(Dimens.analytics_chart_size)) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            var startAngle = 0f
                            analytics.forEachIndexed { index, data ->
                                val sweepAngle = (data.amount / totalAmount * 360).toFloat()
                                drawArc(
                                    color = colors[index],
                                    startAngle = startAngle,
                                    sweepAngle = sweepAngle,
                                    useCenter = false,
                                    style = Stroke(width = Dimens.analytics_chart_stroke_width)
                                )
                                startAngle += sweepAngle
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(Dimens.spacing_large))
                    LazyColumn(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(Dimens.spacing_medium)) {
                        itemsIndexed(analytics) { index, data ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(Dimens.analytics_legend_item_size)
                                        .background(colors[index])
                                )
                                Spacer(modifier = Modifier.width(Dimens.spacing_medium))
                                Text(
                                    text = "${data.category}: ${data.amount} ${Constants.CURRENCY_SYMBOL} (${String.format("%.1f", data.percentage * 100)}%)"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
