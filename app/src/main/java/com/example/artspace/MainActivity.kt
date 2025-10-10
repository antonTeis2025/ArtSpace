package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                ArtSpaceApp()
                }
            }
        }
    }




@Composable
fun ArtSpaceApp() {
    var index by rememberSaveable { mutableIntStateOf(0) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(imagenes[index].imgSource),
            contentDescription = stringResource(imagenes[index].descripcion),
            modifier = Modifier
                .size(300.dp)
                .padding(16.dp)
        )

        Text(text = stringResource(imagenes[index].titulo))   // título
        Text(text = stringResource(imagenes[index].descripcion) )  // autor
        Text(text = stringResource(imagenes[index].anho))   // año

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Button(onClick = {
                index = when (index) {
                    0 -> 2
                    1 -> 0
                    else -> 1
                }
            }) {
                Text("Anterior")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(onClick = {
                index = when (index) {
                    0 -> 1
                    1 -> 2
                    else -> 0
                }
            }) {
                Text("Siguiente")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    ArtSpaceTheme {
        ArtSpaceApp()
    }
}