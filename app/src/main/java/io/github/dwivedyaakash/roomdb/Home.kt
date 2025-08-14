package io.github.dwivedyaakash.roomdb

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.dwivedyaakash.roomdb.viewmodel.UserViewModel

@Composable
fun Home(modifier: Modifier, viewModel: UserViewModel) {

    var text by remember { mutableStateOf("") }
    val users by viewModel.users.collectAsState()

    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            TextField(
                modifier = Modifier.fillMaxWidth(0.75f),
                value = text,
                onValueChange = { text = it },
                label = { Text("Name") }
            )
            Button(
                onClick = {
                    viewModel.addUser(text)
                    text = ""
                }
            ) {
                Text("Add")
            }
        }
        LazyColumn(modifier = Modifier.padding(8.dp)) {
            items(users) { user ->
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                        .background(color = Color.LightGray, shape = RoundedCornerShape(8.dp))
                        .padding(4.dp),
                    text = user.name
                )
            }
        }
    }

}
