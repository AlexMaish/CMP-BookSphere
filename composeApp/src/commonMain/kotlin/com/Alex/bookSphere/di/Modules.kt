package com.plcoding.bookSphere.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.plcoding.bookSphere.book.data.database.DatabaseFactory
import com.plcoding.bookSphere.book.data.database.FavoriteBookDatabase
import com.plcoding.bookSphere.book.data.network.KtorRemoteBookDataSource
import com.plcoding.bookSphere.book.data.network.RemoteBookDataSource
import com.plcoding.bookSphere.book.data.repository.DefaultBookRepository
import com.plcoding.bookSphere.book.domain.BookRepository
import com.plcoding.bookSphere.book.presentation.SelectedBookViewModel
import com.plcoding.bookSphere.book.presentation.book_detail.BookDetailViewModel
import com.plcoding.bookSphere.book.presentation.book_list.BookListViewModel
import com.plcoding.bookSphere.core.data.HttpClientFactory
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule = module {
    single { HttpClientFactory.create(get()) }
    singleOf(::KtorRemoteBookDataSource).bind<RemoteBookDataSource>()
    singleOf(::DefaultBookRepository).bind<BookRepository>()

    single {
        get<DatabaseFactory>().create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }
    single { get<FavoriteBookDatabase>().favoriteBookDao }

    viewModelOf(::BookListViewModel)
    viewModelOf(::BookDetailViewModel)
    viewModelOf(::SelectedBookViewModel)
}