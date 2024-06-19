package com.sport.roomtest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.CreationExtras
import com.sport.roomtest.data.UserRepository
import com.sport.roomtest.data.model.User
import com.sport.roomtest.ui.theme.RoomTestTheme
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
        coroutineScope.launch {
            userRepository.insertUser(User(name = "Pena"))
        }
    }
}