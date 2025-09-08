package com.example.bookmanager.repositories

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.bookmanager.entities.Book
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Insert
    suspend fun insert(book: Book)

    @Query("SELECT * FROM books")
    fun getAllBooks(): Flow<List<Book>>
}