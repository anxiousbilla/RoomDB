package io.github.dwivedyaakash.roomdb.database

import androidx.room.Database
import androidx.room.RoomDatabase
import io.github.dwivedyaakash.roomdb.dao.UserDao
import io.github.dwivedyaakash.roomdb.model.User

@Database(entities = [User::class], version = 1)
abstract class UserDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
