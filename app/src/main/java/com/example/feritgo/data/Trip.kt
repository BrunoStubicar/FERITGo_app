
package com.example.feritgo.data

data class Trip(
    val id: Int,
    val name: String,
    val destination: String,
    val price: Int,
    val duration: Int,
    val description: String,
    val emoji: String
)

val trips = listOf(
    Trip(
        1,
        "Ljetovanje u Hrvatskoj",
        "Dubrovnik",
        450,
        7,
        "Uživajte u prekrasnom Jadranskom moru.",
        "🏖️"
    ),
    Trip(
        2,
        "Romantični Pariz",
        "Francuska",
        690,
        5,
        "Otkrijte Eiffelov toranj i čarobne pariške ulice.",
        "🗼"
    ),
    Trip(
        3,
        "Avantura u Rimu",
        "Italija",
        520,
        6,
        "Istražite Koloseum i talijansku gastronomiju.",
        "🏛️"
    ),
    Trip(
        4,
        "Odmor u Grčkoj",
        "Santorini",
        780,
        8,
        "Uživajte u prekrasnim plažama i moru.",
        "🌅"
    )
)