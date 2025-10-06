package com.example.igor.apresentationcard

import android.graphics.Paint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.igor.apresentationcard.ui.theme.ApresentationCardTheme
import org.intellij.lang.annotations.JdkConstants
import androidx.core.net.toUri

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ApresentationCardTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ApresentationCard()
                }
            }
        }
    }
}

@Composable
fun ApresentationCard() {
    Column(
        modifier = Modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(100.dp))
        InfoCard(
            name = stringResource(R.string.meu_nome),
            title = stringResource(R.string.profissao),
            modifier = Modifier
                .padding(16.dp)
                .weight(1f, false)
        )
        FooterInfoCard(
            email = "Email",
            linkedin = "Linkedin",
            modifier = Modifier
                .padding(16.dp)
        )
    }
}

@Composable
private fun InfoCard(name: String, title: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painterResource(R.drawable.android_logo),
                contentDescription = null,
                modifier = Modifier.size(120.dp)
            )
            Text(
                text = name,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun FooterInfoCard(email: String, linkedin: String, modifier: Modifier = Modifier) {
    val linkedinUrl = "https://linkedin.com/in/igordanielferreiravieira"
    val emailAddress = "igordaniel11.id@gmail.com"

    val context = LocalContext.current

    Card(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row {
                Icon(
                    Icons.Default.Email,
                    contentDescription = null,

                )
                Text(
                    text = email,
                    fontSize = 20.sp,
                    color = Color(0xFFF08080),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            val intent =
                                android.content.Intent(android.content.Intent.ACTION_SENDTO)
                            intent.data = "mailto:$emailAddress".toUri()
                            context.startActivity(intent)
                        }

                )
            }

            Row {
                Icon(Icons.Default.Person, contentDescription = null)
                Text(
                    text = linkedin,
                    fontSize = 20.sp,
                    color = Color(0xFF87CEFA),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .weight(1f)
                        .clickable {
                            val intent = android.content.Intent(android.content.Intent.ACTION_VIEW)
                            intent.data = linkedinUrl.toUri()
                            context.startActivity(intent)
                        }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable

fun GreetingPreview() {
    ApresentationCardTheme {
        InfoCard("Igor Daniel", "Android Developer Junior")
    }
}