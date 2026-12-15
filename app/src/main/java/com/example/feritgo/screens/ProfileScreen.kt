
package com.example.feritgo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.feritgo.data.trips

@Composable
fun ProfileScreen(
    reservations: List<Int>,
    onCancel: (Int) -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Moj profil",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(8.dp))

        Text("Dobrodošli u FERITGo!")

        Spacer(Modifier.height(20.dp))

        Text(
            "Moje rezervacije",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(12.dp))

        if (reservations.isEmpty()) {
            Text("Nemate rezerviranih putovanja.")
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(reservations) { id ->
                    val trip = trips.find { it.id == id }

                    if (trip != null) {
                        Card(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(
                                    trip.name,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text("${trip.price} €")

                                TextButton(
                                    onClick = { onCancel(id) }
                                ) {
                                    Text("Otkaži rezervaciju")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}