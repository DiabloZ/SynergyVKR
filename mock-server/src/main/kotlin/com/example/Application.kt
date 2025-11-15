
package com.example

import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.cio.*
import io.ktor.server.engine.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable
import kotlin.math.abs

fun main() {
    embeddedServer(CIO, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install(ContentNegotiation) {
        json()
    }
    configureRouting()
}

@Serializable
data class LoginRequest(val login: String, val pass: String)

@Serializable
data class LoginResponse(val success: Boolean)

@Serializable
data class Transaction(val id: String, val date: String, val amount: Double, val category: String, val description: String)

@Serializable
data class Category(val id: String, val name: String)

@Serializable
data class AnalyticsData(val category: String, val amount: Double, val percentage: Double)

val transactions = listOf(
    // Existing transactions
    Transaction("1", "2024-07-28", -1500.0, "Продукты", "🛒 Супермаркет 'Пятерочка'"),
    Transaction("2", "2024-07-28", -500.0, "Транспорт", "🚕 Такси до дома"),
    Transaction("3", "2024-07-27", 50000.0, "Зарплата", "💰 Аванс"),
    Transaction("4", "2024-07-26", -3000.0, "Рестораны", "🍽️ Ужин с друзьями"),
    Transaction("5", "2024-07-25", -800.0, "Развлечения", "🎬 Билеты в кино"),

    // New transactions
    Transaction("6", "2024-07-24", -2500.0, "Продукты", "🛒 Закупка на неделю"),
    Transaction("7", "2024-07-23", -350.0, "Транспорт", "🚌 Метро и автобус"),
    Transaction("8", "2024-07-22", -1200.0, "Рестораны", "🍔 Обед в кафе"),
    Transaction("9", "2024-07-21", -1500.0, "Развлечения", "🎳 Боулинг"),
    Transaction("10", "2024-07-20", 75000.0, "Зарплата", "💰 Основная часть зарплаты"),
    Transaction("11", "2024-07-19", -950.0, "Продукты", "🥑 Фрукты и овощи"),
    Transaction("12", "2024-07-18", -420.0, "Транспорт", "🚕 Такси на работу"),
    Transaction("13", "2024-07-17", -4500.0, "Рестораны", "🍣 Доставка суши"),
    Transaction("14", "2024-07-16", -700.0, "Продукты", "🧀 Сыр и колбасы"),
    Transaction("15", "2024-07-15", -2000.0, "Развлечения", "🎭 Билеты в театр")
)


val categories = listOf(
    Category("1", "Продукты"),
    Category("2", "Транспорт"),
    Category("3", "Зарплата"),
    Category("4", "Рестораны"),
    Category("5", "Развлечения")
)

// 1. Вычисляем общую сумму расходов (траты - это отрицательные значения amount)
val totalSpending = transactions
    .filter { it.amount < 0 }
    .sumOf { abs(it.amount) }

// 2. Группируем расходы по категориям и вычисляем аналитические данные
val analytics: List<AnalyticsData> = transactions
    .filter { it.amount < 0 && it.category != "Зарплата" } // Исключаем доходы из аналитики трат
    .groupBy { it.category } // Группируем по названию категории
    .map { (categoryName, transactionsInCategory) ->
        // Для каждой категории считаем ее общую сумму
        val categoryTotal = transactionsInCategory.sumOf { abs(it.amount) }
        // Вычисляем процент от общей суммы расходов
        val percentage = if (totalSpending > 0) categoryTotal / totalSpending else 0.0
        // Создаем объект аналитики
        AnalyticsData(category = categoryName, amount = categoryTotal, percentage = percentage)
    }
    .sortedByDescending { it.amount } // Сортируем для наглядности: от большей суммы к меньшей

fun Application.configureRouting() {
    routing {
        post("/login") {
            val request = call.receive<LoginRequest>()
            if (request.login == "123" && request.pass == "123") {
                call.respond(LoginResponse(success = true))
            } else {
                call.respond(HttpStatusCode.Unauthorized, LoginResponse(success = false))
            }
        }
        get("/transactions") {
            call.respond(transactions)
        }
        get("/categories") {
            call.respond(categories)
        }
        get("/analytics") {
            call.respond(analytics)
        }
    }
}
