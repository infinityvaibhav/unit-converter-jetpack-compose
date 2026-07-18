package com.example.unitconverter

data class UnitItem(
    val name: String,
    val factor: Double
)

val lengthUnits = listOf(
    UnitItem("Millimeter", 0.001),
    UnitItem("Centimeter", 0.01),
    UnitItem("Meter", 1.0),
    UnitItem("Feet", 0.3048)
)