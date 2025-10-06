package com.regens.lab2

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import entities.Editors

fun main() = application {
    val selectedEditor = remember { mutableStateOf<Editors>(Editors.POINT) }
    Window(
        onCloseRequest = ::exitApplication,
        title = selectedEditor.value.title,
    ) {
        App(selectedEditor)
    }
}