package com.example.librarysystemmanagement.ui.books

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.librarysystemmanagement.databinding.ActivityBookListBinding
import com.example.librarysystemmanagement.database.BookRepository

class BookListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookListBinding
    private lateinit var adapter: BookAdapter
    private val repo = BookRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = BookAdapter(emptyList()) { book ->
            val intent = Intent(this, EditBookActivity::class.java)
            intent.putExtra("book_id", book.id)
            startActivity(intent)
        }

        binding.recyclerBooks.layoutManager = LinearLayoutManager(this)
        binding.recyclerBooks.adapter = adapter

        binding.btnAddBook.setOnClickListener {
            startActivity(Intent(this, AddBookActivity::class.java))
        }

        loadBooks()
    }

    override fun onResume() {
        super.onResume()
        loadBooks()
    }

    private fun loadBooks() {
        repo.getAllBooks { list ->
            adapter.updateList(list)
        }
    }
}
