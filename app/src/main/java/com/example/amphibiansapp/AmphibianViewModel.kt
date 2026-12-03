package com.example.amphibiansapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

class AmphibianViewModel : ViewModel() {

    var amphibians by mutableStateOf<List<`Amphibian`>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    var isError by mutableStateOf(false)
        private set

    init {
        getAmphibians()
    }

    fun getAmphibians() {
        viewModelScope.launch {
            isLoading = true
            isError = false

            try {
                amphibians = AmphibianApi.retrofitService
                    .getAmphibians()
            } catch (e: IOException) {
                isError = true
            } catch (e: HttpException) {
                isError = true
            } finally {
                isLoading = false
            }
        }
    }
}