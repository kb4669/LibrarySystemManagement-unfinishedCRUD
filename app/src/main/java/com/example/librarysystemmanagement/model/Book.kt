package com.example.librarysystemmanagement.model

data class Book(
    val id: String? = null,
    val title: String = "",
    val author: String = "",
    val year: String = "",
    val status: String = "",
    val notes: String = ""
)
