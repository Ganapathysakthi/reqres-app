package com.example.reqresapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.reqresapp.data.repository.UserRepository
import com.example.reqresapp.data.db.UserEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserViewModel(private val repo: UserRepository) : ViewModel() {

    private val _loginState = MutableStateFlow<String?>(null)
    val loginState: StateFlow<String?> = _loginState

    val users = repo.getAll().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val token = repo.login(email, password)
            _loginState.value = token
            if (token != null) {
                repo.fetchAndSaveUsers()
            }
        }
    }

    fun search(query: String) =
        repo.search(query).stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
}