package io.github.dwivedyaakash.roomdb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import io.github.dwivedyaakash.roomdb.database.UserDatabase
import io.github.dwivedyaakash.roomdb.repository.UserRepository
import io.github.dwivedyaakash.roomdb.ui.theme.RoomDBTheme
import io.github.dwivedyaakash.roomdb.viewmodel.UserViewModel
import io.github.dwivedyaakash.roomdb.viewmodel.UserViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = Room.databaseBuilder(
            applicationContext,
            UserDatabase::class.java,
            "user_db"
        ).build()
        val repository = UserRepository(db.userDao())
        val vmFactory = UserViewModelFactory(repository)

        setContent {
            val viewModel: UserViewModel = viewModel(factory = vmFactory)

            RoomDBTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Home(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}
