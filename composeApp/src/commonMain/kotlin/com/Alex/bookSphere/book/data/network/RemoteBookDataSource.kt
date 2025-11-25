package com.plcoding.bookSphere.book.data.network

import com.plcoding.bookSphere.book.data.dto.BookWorkDto
import com.plcoding.bookSphere.book.data.dto.SearchResponseDto
import com.plcoding.bookSphere.core.domain.DataError
import com.plcoding.bookSphere.core.domain.Result

interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
        resultLimit: Int? = null
    ): Result<SearchResponseDto, DataError.Remote>

    suspend fun getBookDetails(bookWorkId: String): Result<BookWorkDto, DataError.Remote>
}