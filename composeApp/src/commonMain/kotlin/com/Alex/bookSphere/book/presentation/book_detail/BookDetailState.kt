package com.plcoding.bookSphere.book.presentation.book_detail

import com.plcoding.bookSphere.book.domain.Book

data class BookDetailState(
    val isLoading: Boolean = true,
    val isFavorite: Boolean = false,
    val book: Book? = null
)
