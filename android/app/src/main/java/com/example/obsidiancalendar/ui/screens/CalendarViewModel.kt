package com.example.obsidiancalendar.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.obsidiancalendar.network.CalendarApi
import kotlinx.coroutines.launch
import androidx.compose.runtime.setValue

class CalendarViewModel : ViewModel() {
  var calendarUiState: String by mutableStateOf("")
    private set

  init {
    getCalendarInfo()
  }

  private fun getCalendarInfo() {
    viewModelScope.launch {
      val listResult = CalendarApi.retrofitService.getPhotos()
      calendarUiState = listResult
    }
  }
}
