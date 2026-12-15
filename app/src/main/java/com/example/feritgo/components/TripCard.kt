
package com.example.feritgo.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.feritgo.data.Trip

@Composable
fun TripCard(
    trip: Trip,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                trip.emoji,
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(Modifier.width(16.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    trip.name,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(trip.destination)
                Text("${trip.duration} dana")

                Text(
                    "${trip.price} €",
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}