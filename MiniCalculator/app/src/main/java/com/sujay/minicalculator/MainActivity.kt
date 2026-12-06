package com.sujay.minicalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sujay.minicalculator.ui.theme.MiniCalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiniCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculatorScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier) {
    var currentInput by remember { mutableStateOf("") }
    var firstNumber by remember { mutableStateOf("") }
    var operator by remember { mutableStateOf("") }

    val buttonRows = listOf(
        listOf("7", "8", "9", "/"),
        listOf("4", "5", "6", "*"),
        listOf("1", "2", "3", "-"),
        listOf("C", "0", "=", "+")
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        val displayText = if (firstNumber.isNotEmpty()) {
            "$firstNumber $operator $currentInput".trimEnd()
        } else {
            currentInput.ifEmpty { "0" }
        }

        // Display area at the top
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                text = displayText,
                fontSize = 48.sp,
                maxLines = 1
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Button grid
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            buttonRows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    row.forEach { symbol ->
                        val backgroundColor = when (symbol) {
                            "C" -> Color.Red
                            "=" -> Color.Blue
                            "/", "*", "-", "+" -> Color(0xFFFFAA00)
                            else -> Color.DarkGray
                        }

                        CalculatorButton(
                            symbol = symbol,
                            backgroundColor = backgroundColor,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                when (symbol) {
                                    "C" -> {
                                        currentInput = ""
                                        firstNumber = ""
                                        operator = ""
                                    }
                                    "/", "*", "-", "+" -> {
                                        if (currentInput.isNotEmpty() && currentInput != "Error") {
                                            firstNumber = currentInput
                                            operator = symbol
                                            currentInput = ""
                                        }
                                    }
                                    "=" -> {
                                        val num1 = firstNumber.toDoubleOrNull()
                                        val num2 = currentInput.toDoubleOrNull()

                                        if (num1 != null && num2 != null && operator.isNotEmpty()) {
                                            if (operator == "/" && num2 == 0.0) {
                                                currentInput = "Error"
                                            } else {
                                                val result = when (operator) {
                                                    "+" -> num1 + num2
                                                    "-" -> num1 - num2
                                                    "*" -> num1 * num2
                                                    "/" -> num1 / num2
                                                    else -> 0.0
                                                }
                                                currentInput = if (result % 1.0 == 0.0) {
                                                    result.toLong().toString()
                                                } else {
                                                    result.toString()
                                                }
                                            }
                                            firstNumber = ""
                                            operator = ""
                                        }
                                    }
                                    else -> {
                                        // Number button (0-9)
                                        currentInput = if (currentInput == "Error") {
                                            symbol
                                        } else {
                                            currentInput + symbol
                                        }
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CalculatorButton(
    symbol: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = Color.White
        ),
        modifier = modifier.height(72.dp)
    ) {
        Text(
            text = symbol,
            fontSize = 24.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    MiniCalculatorTheme {
        CalculatorScreen()
    }
}