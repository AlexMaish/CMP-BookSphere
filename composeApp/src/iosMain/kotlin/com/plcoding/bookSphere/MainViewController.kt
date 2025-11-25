package com.plcoding.bookSphere

import androidx.compose.ui.window.ComposeUIViewController
import com.plcoding.bookSphere.app.App
import com.plcoding.bookSphere.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }