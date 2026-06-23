package com.example.starwarssearchapp

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun UserScreen() {

    val viewModel: UserViewModel =
        viewModel()

    val state by
        viewModel.state.collectAsState()

    UserUI(state)
}