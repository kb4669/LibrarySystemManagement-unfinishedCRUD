package com.example.librarysystemmanagement.ui.books

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.librarysystemmanagement.databinding.ActivityAddBookBinding
import com.example.librarysystemmanagement.database.BookRepository
import com.example.librarysystemmanagement.model.Book

class AddBookActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddBookBinding
    private val repo = BookRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddBookBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            val book = Book(
                title = binding.etTitle.text.toString(),
                author = binding.etAuthor.text.toString(),
                year = binding.etYear.text.toString(),
                status = binding.etStatus.text.toString(),
                notes = binding.etNotes.text.toString()
            )

            repo.addBook(book) { success ->
                if (success) finish()
            }
        }
    }
}