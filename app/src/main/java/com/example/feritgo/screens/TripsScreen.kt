
package com.example.feritgo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.feritgo.components.TripCard
import com.example.feritgo.data.trips

@Composable
fun TripsScreen(
    reservations: List<Int>,
    onReserve: (Int) -> Unit
) {
    var search by remember { mutableStateOf("") }
    var selectedTrip by remember { mutableStateOf<Int?>(null) }

    val filteredTrips = trips.filter {
        it.name.contains(search, ignoreCase = true) ||
                it.destination.contains(search, ignoreCase = true)
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "Dostupna putovanja",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("Pretraži destinaciju") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredTrips) { trip ->
                TripCard(trip) {
                    selectedTrip = trip.id
                }
            }
        }
    }

    val trip = trips.find { it.id == selectedTrip }

    if (trip != null) {
        AlertDialog(
            onDismissRequest = { selectedTrip = null },
            title = { Text(trip.name) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Destinacija: ${trip.destination}")
                    Text("Trajanje: ${trip.duration} dana")
                    Text("Cijena: ${trip.price} €")
                    Text(trip.description)

                    if (reservations.contains(trip.id)) {
                        Text("Ovo putovanje je već rezervirano.")
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (!reservations.contains(trip.id)) {
                            onReserve(trip.id)
                        }
                        selectedTrip = null
                    },
                    enabled = !reservations.contains(trip.id)
                ) {
                    Text("Rezerviraj")
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedTrip = null }) {
                    Text("Zatvori")
                }
            }
        )
    }
}