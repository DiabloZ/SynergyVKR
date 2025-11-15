package com.example.sberexamplefinassitant.ui.viewmodel

import androidx.compose.runtime.State
import com.example.sberexamplefinassitant.ui.FinancialState

interface IMainViewModel {
    val state: State<FinancialState>
    fun loadData()
}
