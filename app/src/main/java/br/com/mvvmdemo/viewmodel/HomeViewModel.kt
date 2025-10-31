package br.com.mvvmdemo.viewmodel

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.mvvmdemo.model.UserData
import br.com.mvvmdemo.model.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel: ViewModel() {
  val userRepository = UserRepository()

  private val _userData = MutableLiveData<UserData>()
  val userData : LiveData<UserData> = _userData

  private val _isLoading = MutableLiveData<Boolean>(false)
  val isLoading : LiveData<Boolean> = _isLoading

  private val _count = MutableStateFlow<Int>(0)
  val count : StateFlow<Int> = _count.asStateFlow()


  fun getUserData() {
    _count.value++

    _isLoading.postValue(true)
    viewModelScope.launch {
      val userResult = userRepository.fetchUserData()
      _userData.postValue(userResult)
      _isLoading.postValue(false)
    }

  }
}