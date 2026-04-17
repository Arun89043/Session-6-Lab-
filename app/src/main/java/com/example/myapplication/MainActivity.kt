package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    DiceRollerScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

fun rollDice(): Int {
    return Random.nextInt(1, 7)
}

@Composable
fun DiceRollerScreen(
    modifier: Modifier = Modifier
) {

    var dice1 by remember { mutableStateOf(1) }
    var dice2 by remember { mutableStateOf(1) }
    var message by remember { mutableStateOf("Click Roll Dice") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Dice Roller",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Dice 1: $dice1")

        Text(text = "Dice 2: $dice2")

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                dice1 = rollDice()
                dice2 = rollDice()

                message =
                    if (dice1 == dice2)
                        "🎉 Double! Both dice are $dice1"
                    else
                        "Try again!"
            }
        ) {
            Text("Roll Dice")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = message)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewScreen() {
    MyApplicationTheme {
        DiceRollerScreen()
    }
}