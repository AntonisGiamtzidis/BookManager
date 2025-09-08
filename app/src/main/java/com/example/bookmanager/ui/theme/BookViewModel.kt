package com.example.bookmanager.ui.theme

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookmanager.entities.Book
import com.example.bookmanager.entities.BookDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class BookViewModel(application: Application) : AndroidViewModel(application) {

    private val bookDao = BookDatabase.getDatabase(application).bookDao()

    fun insertBook(book: Book) {
        viewModelScope.launch {
            bookDao.insert(book)
        }
    }

    val books = bookDao.getAllBooks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}