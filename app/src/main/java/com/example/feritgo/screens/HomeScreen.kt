
package com.example.feritgo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.feritgo.components.TripCard
import com.example.feritgo.data.trips

@Composable
fun HomeScreen(
    onTripClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "Dobrodošli u FERITGo! ✈️",
                style = MaterialTheme.typography.headlineMedium
            )

            Text("Vaše sljedeće putovanje počinje ovdje.")
        }

        item {
            Text(
                "Popularna putovanja",
                style = MaterialTheme.typography.titleLarge
            )
        }

        items(trips.take(3)) { trip ->
            TripCard(trip = trip) {
                onTripClick(trip.id)
            }
        }
    }
}