package com.plcoding.bookSphere.book.presentation.book_detail

import com.plcoding.bookSphere.book.domain.Book

sealed interface BookDetailAction {
    data object OnBackClick: BookDetailAction
    data object OnFavoriteClick: BookDetailAction
    data class OnSelectedBookChange(val book: Book): BookDetailAction
}