package com.sujay.sharequote

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sujay.sharequote.ui.theme.ShareQuoteTheme

data class Quote(
    val text: String,
    val author: String
)

val quoteList = listOf(
    Quote("The best way to predict the future is to invent it.", "Alan Kay"),
    Quote("Simplicity is the soul of efficiency.", "Austin Freeman"),
    Quote("Code is like humor. When you have to explain it, it's bad.", "Cory House"),
    Quote("First, solve the problem. Then, write the code.", "John Johnson"),
    Quote("Make it work, make it right, make it fast.", "Kent Beck")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShareQuoteTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ShareQuoteScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ShareQuoteScreen(modifier: Modifier = Modifier) {
    val currentIndex = remember { mutableStateOf(0) }
    val currentQuote = quoteList[currentIndex.value]

    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "\"${currentQuote.text}\"",
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "- ${currentQuote.author}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (currentIndex.value < quoteList.size - 1) {
                    currentIndex.value += 1
                } else {
                    currentIndex.value = 0
                }
            }
        ) {
            Text(text = "Next Quote")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { shareQuote(context, currentQuote) }
            ) {
                Text(text = "Share Quote")
            }

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = { shareQuote(context, currentQuote) }
            ) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Share Quote"
                )
            }
        }
    }
}

fun shareQuote(context: Context, quote: Quote) {
    val shareText = "\"${quote.text}\" - ${quote.author}"

    val sendIntent = Intent(Intent.ACTION_SEND)
    sendIntent.type = "text/plain"
    sendIntent.putExtra(Intent.EXTRA_TEXT, shareText)

    val chooserIntent = Intent.createChooser(sendIntent, "Share Quote via")
    context.startActivity(chooserIntent)
}

@Preview(showBackground = true)
@Composable
fun ShareQuoteScreenPreview() {
    ShareQuoteTheme {
        ShareQuoteScreen()
    }
}   