package com.example.unitconverter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun UnitConverterScreen(
    innerPadding: PaddingValues
) {

    var inputValue by remember { mutableStateOf("") }

    var inputUnit by remember {
        mutableStateOf(lengthUnits[1]) // Centimeter
    }

    var outputUnit by remember {
        mutableStateOf(lengthUnits[2]) // Meter
    }

    val outputValue by remember(
        inputValue,
        inputUnit,
        outputUnit
    ) {
        derivedStateOf {
            convertUnits(
                inputValue,
                inputUnit,
                outputUnit
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Unit Converter",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = inputValue,
            onValueChange = {
                inputValue = it
            },
            label = {
                Text("Enter Value")
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row {

            UnitDropDown(
                selectedUnit = inputUnit,
                units = lengthUnits,
                onUnitSelected = {
                    inputUnit = it
                }
            )

            Spacer(modifier = Modifier.width(16.dp))

            UnitDropDown(
                selectedUnit = outputUnit,
                units = lengthUnits,
                onUnitSelected = {
                    outputUnit = it
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Result = $outputValue ${outputUnit.name}",
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Composable
fun UnitDropDown(
    selectedUnit: UnitItem,
    units: List<UnitItem>,
    onUnitSelected: (UnitItem) -> Unit
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    Box {

        Button(
            onClick = {
                expanded = true
            }
        ) {

            Text(selectedUnit.name)

            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = "Select Unit"
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {

            units.forEach { unit ->

                DropdownMenuItem(
                    text = {
                        Text(unit.name)
                    },
                    onClick = {
                        expanded = false
                        onUnitSelected(unit)
                    }
                )
            }
        }
    }
}

fun convertUnits(
    value: String,
    inputUnit: UnitItem,
    outputUnit: UnitItem
): String {

    val inputNumber = value.toDoubleOrNull()
        ?: return "0.0"

    val result =
        inputNumber *
                inputUnit.factor /
                outputUnit.factor

    return String.format("%.2f", result)
}