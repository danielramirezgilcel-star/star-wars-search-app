package com.example.starwarssearchapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun UserUI(
    state: UiState
) {

    when (state) {

        UiState.Loading -> {

            Box(
                modifier = Modifier.fillMaxSize()
            ) {

                CircularProgressIndicator()
            }
        }

        UiState.Error -> {

            Box(
                modifier = Modifier.fillMaxSize()
            ) {

                Text(
                    text = "Error al cargar datos"
                )
            }
        }

        is UiState.Success -> {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {

                Text(
                    text = "Personajes",
                    fontSize = 28.sp
                )

                Spacer(
                    modifier =
                    Modifier.height(16.dp)
                )

                LazyColumn {

                    items(state.users) {

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    vertical = 6.dp
                                )
                        ) {

                            Row(
                                modifier =
                                Modifier.padding(
                                    16.dp
                                )
                            ) {

                                AsyncImage(
                                    model =
                                    "https://picsum.photos/200",
                                    contentDescription =
                                    null,
                                    modifier =
                                    Modifier.size(
                                        60.dp
                                    )
                                )

                                Spacer(
                                    modifier =
                                    Modifier.width(
                                        16.dp
                                    )
                                )

                                Text(
                                    text = it.name,
                                    fontSize = 18.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}