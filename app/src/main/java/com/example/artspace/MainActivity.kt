package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArtSpace(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun FilledButton(texto: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    FilledTonalButton(onClick = {onClick()}, modifier = modifier) {
        Text(texto)
    }
}

@Composable
fun ImageDrawer(id: Int, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.images),
        contentDescription = null,
        modifier.padding(50.dp),
    )
}


@Composable
fun ImageInformation(imageID: Int, modifier: Modifier = Modifier) {
    val title: String;
    val artist: String;
    val year: Int ;

    if (imageID == 1) {
        title = "Imagen1"
        artist = "Artista1"
        year = 2001
    } else if (imageID == 2) {
        title = "Imagen2"
        artist = "Artista2"
        year = 2002
    } else if (imageID == 3) {
        title = "Imagen3"
        artist = "Artista3"
        year = 2003
    } else {
        title = "Not found"
        artist = "Not found"
        year = 0
    }

    Text(title, textAlign = TextAlign.Center, modifier = modifier)
    Text("$artist ($year)", textAlign = TextAlign.Center, modifier = modifier)


}

@Composable
fun ArtSpace(modifier: Modifier = Modifier) {

    var nImagen: Int = 1;

    Column {

        ImageDrawer(nImagen)

        Column (modifier = Modifier.padding(40.dp)) {
            ImageInformation(
                imageID = nImagen,
                modifier = Modifier.padding(5.dp))
        }
        Row (modifier = Modifier.padding(20.dp)) {

            FilledButton(
                "Anterior",
                onClick = {
                    nImagen--
                }
                ,
                modifier = Modifier.padding(15.dp)
            )
            FilledButton(
                "Seguinte",
                onClick = {
                    nImagen++
                }
                ,modifier = Modifier.padding(15.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    ArtSpaceTheme {
        ArtSpace()
    }
}