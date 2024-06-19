package com.sport.roomtest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sport.roomtest.data.UserRepository
import com.sport.roomtest.data.model.User
import com.sport.roomtest.ui.theme.RoomTestTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RoomTestTheme {
                FirstScreen()
            }
        }
    }
}

@Composable
private fun FirstScreen() {

    val userRepository: UserRepository = ClientsApplication.container.userRepository
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(key1 = 1) {

    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = {
            coroutineScope.launch {
                userRepository.insertUser(User(name = "Pena", friends = listOf("one", "two")))
            }
        }) {
            Text(text = "Add item")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            coroutineScope.launch(Dispatchers.IO) {
                userRepository.deleteAll()
            }
        }) {
            Text(text = "Remove all items")
        }
    }
}