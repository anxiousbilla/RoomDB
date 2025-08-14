package io.github.dwivedyaakash.roomdb.repository

import io.github.dwivedyaakash.roomdb.dao.UserDao
import io.github.dwivedyaakash.roomdb.model.User
import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) {
    val users: Flow<List<User>> = userDao.getAllUsers()
    suspend fun addUser(user: User) = userDao.addUser(user)
    suspend fun removeUser(user: User) = userDao.removeUser(user)
}
