package com.example.bookmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.bookmanager.ui.BookManagerScreen
import com.example.bookmanager.ui.theme.BookManagerTheme
import com.example.bookmanager.ui.theme.BookViewModel

class MainActivity : ComponentActivity() {

    private val bookViewModel: BookViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BookManagerTheme {
                BookManagerScreen(viewModel = bookViewModel)
            }
        }
    }
}

