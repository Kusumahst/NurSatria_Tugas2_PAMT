package com.example.nursatria_tugas2_pamt

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                KalkulatorApp()
            }
        }
    }
}

@Composable
fun KalkulatorApp() {
    var display by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    // menghitung ekspresi matematika
    fun evaluateExpression(expr: String): String {
        return try {
            val sanitized = expr.replace("×", "*").replace("÷", "/")
            val result = ExpressionBuilder(sanitized).build().evaluate()
            if (result % 1.0 == 0.0) {
                result.toInt().toString()
            } else {
                result.toString()
            }
        } catch (e: Exception) {
            "Error"
        }
    }

    // daftar tombol kalkulator
    val buttons = listOf(
        listOf("C","⌫","÷","×"),
        listOf("7","8","9","-"),
        listOf("4","5","6","+"),
        listOf("1","2","3","="),
        listOf("0",".")
    )

    // background utama
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF9F9F9)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Bagian display input & hasil
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = display,
                    fontSize = 22.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 32.dp)
                )
                Text(
                    text = result,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(vertical = 12.dp)
                )
            }

            // Bagian tombol-tombol kalkulator
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                buttons.forEach { row ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        row.forEach { label ->
                            val isOperator = label in listOf("÷","×","-","+","=")
                            val buttonModifier = if (label == "0") {
                                Modifier
                                    .weight(2f)
                                    .height(70.dp)
                            } else {
                                Modifier
                                    .weight(1f)
                                    .height(70.dp)
                            }

                            KalkulatorButton(
                                text = label,
                                isOperator = isOperator,
                                modifier = buttonModifier
                            ) {
                                when (label) {
                                    "C" -> {
                                        display = ""
                                        result = ""
                                    }
                                    "⌫" -> {
                                        if (display.isNotEmpty()) {
                                            display = display.dropLast(1)
                                        }
                                    }
                                    "=" -> {
                                        result = evaluateExpression(display)
                                    }
                                    else -> {
                                        display += label
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun KalkulatorButton(
    text: String,
    isOperator: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = if (isOperator) {
            ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4CAF50),
                contentColor = Color.White
            )
        } else {
            ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Black
            )
        },
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
    ) {
        Text(
            text,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
