package com.plcoding.bookSphere

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.plcoding.bookSphere.app.App
import com.plcoding.bookSphere.di.initKoin

fun main() {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "CMP-Bookpedia",
        ) {
            App()
        }
    }
}