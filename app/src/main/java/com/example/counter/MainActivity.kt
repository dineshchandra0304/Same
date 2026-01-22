package com.example.counter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.IntegerRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.counter.ui.theme.CounterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CounterTheme {
                Counter(modifier = Modifier)
            }
        }
    }
}

@Composable
fun Counter(modifier: Modifier){
    var count by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "This is branch test"
        )
        Text(
            text ="This   is couter"
        )
        Text(
            text = "Count $count",
            style = MaterialTheme.typography.displayMedium
        )
        Row() {
            Button(onClick = {count++}) {
                Text(text = "Increment")
            }
            Button(onClick = {count--}){
                Text(text = "Decrement")
            }
        }
        Row(){
            Button(onClick={count = 0 }){
                Text(text = "Reset")
            }
        }
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CounterPreview() {
    Counter(modifier = Modifier)
}