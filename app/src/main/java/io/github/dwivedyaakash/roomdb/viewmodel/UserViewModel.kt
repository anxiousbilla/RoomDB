package io.github.dwivedyaakash.roomdb.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.dwivedyaakash.roomdb.model.User
import io.github.dwivedyaakash.roomdb.repository.UserRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserViewModel(private val repository: UserRepository): ViewModel() {

    val users = repository.users.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        emptyList()
    )

    fun addUser(name: String) {
        viewModelScope.launch {
            repository.addUser(User(name = name))
        }
    }

    fun removeUser(user: User) {
        viewModelScope.launch {
            repository.removeUser(user)
        }
    }

}
