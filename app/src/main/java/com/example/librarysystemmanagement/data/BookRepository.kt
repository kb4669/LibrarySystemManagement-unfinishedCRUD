package com.example.librarysystemmanagement.database

import com.example.librarysystemmanagement.model.Book
import com.google.firebase.firestore.FirebaseFirestore

class BookRepository {

    private val db = FirebaseFirestore.getInstance()
    private val booksCollection = db.collection("books")

    fun addBook(book: Book, callback: (Boolean) -> Unit) {
        val id = booksCollection.document().id
        val newBook = book.copy(id = id)
        booksCollection.document(id)
            .set(newBook)
            .addOnSuccessListener { callback(true) }
            .addOnFailureListener { callback(false) }
    }

    fun getAllBooks(callback: (List<Book>) -> Unit) {
        booksCollection.get()
            .addOnSuccessListener { result ->
                val books = result.toObjects(Book::class.java)
                callback(books)
            }
            .addOnFailureListener { callback(emptyList()) }
    }

    fun getBook(id: String, callback: (Book?) -> Unit) {
        booksCollection.document(id).get()
            .addOnSuccessListener { snap ->
                val book = snap.toObject(Book::class.java)
                callback(book)
            }
            .addOnFailureListener { callback(null) }
    }

    fun updateBook(book: Book, callback: (Boolean) -> Unit) {
        if (book.id == null) {
            callback(false)
            return
        }

        booksCollection.document(book.id!!)
            .set(book)
            .addOnSuccessListener { callback(true) }
            .addOnFailureListener { callback(false) }
    }

    fun deleteBook(id: String, callback: (Boolean) -> Unit) {
        booksCollection.document(id).delete()
            .addOnSuccessListener { callback(true) }
            .addOnFailureListener { callback(false) }
    }
}

