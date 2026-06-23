package com.example.a211805_yasminhanani_drnazatul_lab3.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class WaterViewModel : ViewModel() {
    var total by mutableStateOf(0)
    var goal by mutableStateOf(2000)

    fun addWater(amount: Int) {
        total += amount
    }
}