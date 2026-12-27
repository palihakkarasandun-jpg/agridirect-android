package com.nibm.agridirect.models

data class Crop(
    val cropId: String = "",
    val farmerId: String = "",
    val farmerName: String = "",
    val cropName: String = "",
    val category: String = "",      // Vegetables, Fruits, Grains, Spices
    val pricePerKg: Double = 0.0,
    val availableKg: Double = 0.0,
    val city: String = "",          // GPS Geocoder city
    val imageUrl: String = "",
    val timestamp: Long = System.currentTimeMillis()
)