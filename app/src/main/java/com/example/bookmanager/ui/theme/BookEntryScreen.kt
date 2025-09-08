package com.example.bookmanager.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.bookmanager.entities.Book
import com.example.bookmanager.ui.theme.BookViewModel

@Composable
fun BookEntryScreen(viewModel: BookViewModel) {
    var title by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Τίτλος") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Συγγραφέας") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = year,
            onValueChange = { year = it },
            label = { Text("Έτος") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Τιμή") },
            keyboardOptions = KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (title.isNotBlank() && author.isNotBlank() && year.toIntOrNull() != null && price.toDoubleOrNull() != null) {
                    val book = Book(
                        title = title,
                        author = author,
                        year = year.toInt(),
                        price = price.toDouble()
                    )
                    viewModel.insertBook(book)
                    // Καθαρισμός πεδίων
                    title = ""
                    author = ""
                    year = ""
                    price = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Καταχώρηση Βιβλίου")
        }
    }
}

@Composable
fun BookListScreen(viewModel: BookViewModel) {
    val bookList by viewModel.books.collectAsState()

    if (bookList.isEmpty()) {
        Text(
            text = "Δεν υπάρχουν βιβλία ακόμη",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyMedium
        )
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(bookList) { book ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Τίτλος: ${book.title}", style = MaterialTheme.typography.titleMedium)
                        Text(text = "Συγγραφέας: ${book.author}", style = MaterialTheme.typography.bodyMedium)
                        Text(text = "Έτος: ${book.year}", style = MaterialTheme.typography.bodySmall)
                        Text(text = "Τιμή: ${book.price} €", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
fun BookManagerScreen(viewModel: BookViewModel) {
    var showList by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        Button(
            onClick = { showList = !showList },
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Text(if (showList) "Νέα καταχώρηση" else "Προβολή βιβλίων")
        }
        if (showList) {
            BookListScreen(viewModel)
        } else {
            BookEntryScreen(viewModel)
        }
    }
}
