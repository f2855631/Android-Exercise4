package com.example.quadrant


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quadrant.ui.theme.QuadrantTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuadrantTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                    ){
                    MessageData()
                }
            }
        }
    }
}
@Composable
fun MessageData(){
    Column (
        modifier = Modifier
            .fillMaxWidth()
    ){
        Row (
            modifier = Modifier
                .weight(1f)
        ){
            MessageCard(
                title = stringResource(R.string.message1_txt),
                subtitle = stringResource(R.string.message2_txt),
                background = Color(0xFFEADDFF),
                modifier = Modifier
                    .weight(1f)
            )
            MessageCard(
                title = stringResource(R.string.message3_txt),
                subtitle = stringResource (R.string.message4_txt),
                background = Color(0xFFD0BCFF),
                modifier = Modifier
                    .weight(1f)
            )
        }
        Row (
            modifier = Modifier
                .weight(1f)
        ) {
            MessageCard(
                title = stringResource(R.string.message5_txt),
                subtitle = stringResource(R.string.message6_txt),
                background = Color(0xFFB69DF8),
                modifier = Modifier
                    .weight(1f)
            )
            MessageCard(
                title = stringResource(R.string.message7_txt),
                subtitle = stringResource(R.string.message8_txt),
                background = Color(0xFFF6EDFF),
                modifier = Modifier
                    .weight(1f)
            )
        }
    }
}

@Composable
fun MessageCard(title: String, subtitle: String, background: Color, modifier: Modifier = Modifier) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(background)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
            ){
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(bottom = 16.dp)
            )
            Text(
                text = subtitle,
                textAlign = TextAlign.Justify
            )
        }
    }


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    QuadrantTheme {
        MessageData()
    }
}