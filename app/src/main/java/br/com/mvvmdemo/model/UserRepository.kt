package br.com.mvvmdemo.model

import kotlinx.coroutines.delay

class UserRepository {
  suspend fun fetchUserData(): UserData {
    delay(2000)
    return UserData(name = "Marco", age = 38)
  }
}