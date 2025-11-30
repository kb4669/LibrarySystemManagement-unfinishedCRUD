package com.example.librarysystemmanagement.ui.books

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.librarysystemmanagement.databinding.ActivityEditBookBinding
import com.example.librarysystemmanagement.database.BookRepository
import com.example.librarysystemmanagement.model.Book

class EditBookActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditBookBinding
    private val repo = BookRepository()
    private var bookId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditBookBinding.inflate(layoutInflater)
        setContentView(binding.root)

        bookId = intent.getStringExtra("book_id")

        loadBookData()

        binding.btnUpdate.setOnClickListener {
            val updated = Book(
                id = bookId,
                title = binding.etTitle.text.toString(),
                author = binding.etAuthor.text.toString(),
                year = binding.etYear.text.toString(),
                status = binding.etStatus.text.toString(),
                notes = binding.etNotes.text.toString()
            )

            repo.updateBook(updated) { success ->
                if (success) finish()
            }
        }

        binding.btnDelete.setOnClickListener {
            repo.deleteBook(bookId!!) { success ->
                if (success) finish()
            }
        }
    }

    private fun loadBookData() {
        repo.getBook(bookId!!) { book ->
            if (book != null) {
                binding.etTitle.setText(book.title)
                binding.etAuthor.setText(book.author)
                binding.etYear.setText(book.year)
                binding.etStatus.setText(book.status)
                binding.etNotes.setText(book.notes)
            }
        }
    }
}
