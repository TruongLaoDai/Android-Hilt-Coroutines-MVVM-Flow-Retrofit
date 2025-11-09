package com.example.retrofit.ui.screens.home.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofit.data.models.Dog
import com.example.retrofit.data.repositories.home.HomeRepository
import com.example.retrofit.utils.UIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository
) : ViewModel() {
    private val _randomDogState = MutableStateFlow<UIState<Dog>>(UIState.Loading)
    val randomDogState = _randomDogState.asStateFlow()

    init {
        getRandomDog()
    }

    private fun getRandomDog() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _randomDogState.value = UIState.Success(homeRepository.getRandomDog())
            } catch (e: Exception) {
                e.printStackTrace()

                _randomDogState.value = UIState.Error(e)
            }
        }
    }
}