package com.example.espotify.presentation.home
import androidx.compose.foundation.Image
import ads_mobile_sdk.h4

import com.example.espotify.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import coil.compose.rememberAsyncImagePainter
import com.example.espotify.data.model.MusicModel


val musicList=listOf(
    MusicModel(
        nombre = "Bad Guy",
        imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSyl84FRRYVIoQjX7W_XHB6vU8w9UYoUr0aJA&s",
        artista =" Billie Eilish"
    ),
    MusicModel(
        nombre = "Bellyache",
        artista =" Billie Eilish",
        imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT1PKS4JuefqkSqgUY5L0wlEjOgeQDJePC23g&s"
    ),
    MusicModel(
        nombre = "No times",
        artista = "Billie Eilish",
        imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRVP4G8A0XOSu-2zyAfo9eLTmX6sUmsWgkQcA&s"
    ),
    MusicModel(
        nombre = "Los Angeles Times",
        artista = "Billie Eilish",
        imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRm34dr1NYWBrAjuCMnSBSm0RPcBoJ7hkI6fLDoVX3aTfB4xpzOtpLDdoxnr6KoOIfc4NQ&usqp=CAU"
    ),
    MusicModel(
        nombre = "Happier Than Ever",
        artista = "Billie Eilish",
        imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQFBIRCVCBbmLTHMMM3-QiL0AS9J0qtWQmcKg&s"
    ),
    MusicModel(
        nombre = "Ocean Eyes",
        artista = "Billie Eilish",
        imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTRxC-sPfeAg8l4ufn0o_uoiwVbNHq_gSzzYw&s"
    ),
    MusicModel(
        nombre = "Lovely",
        artista = "Billie Eilish",
        imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT31ARa2pbDGF-kWnZGyzerJT04ciXrj5lw_g&s"
    ),
    MusicModel(
        nombre = "When The Party's Over",
        artista = "Billie Eilish",
        imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQlrW8GA7x4_EF4gcedXQFZSvqFRZNOhe3wGQ&s"
    ),

)
@Composable
fun ReproductorMusic() {
    // 1. Usa Box para poner ahi los elementos uno sobre otro.
    Box(modifier = Modifier.fillMaxSize()) {

        // 2. Imagen de fondo del box.
        Image(


            painter = painterResource(id = R.drawable.billie), // Imagen de fondo
            contentDescription = "Fondo de la playlist", // Descripción de la imagen
            modifier = Modifier
                .fillMaxWidth() // Ocupa todo el ancho
                .height(300.dp) // altura
                .align(Alignment.TopCenter), // La alineamos arriba
            contentScale = ContentScale.Crop // Para que la imagen cubra el espacio sin deformarse
        )

        // loq va enciam de la imagen de fondo
        // tambien  usamos LazyColumn para hacer scroll en la lista de canciones
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    // Un degradado que va de transparente
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black,
                            Color.Black
                        ),
                        startY = 300f // Empieza el degradado más abajo
                    )
                )
        ) {

            // CABECERRA
            item {
                // Un Spacer para empujar el contenido hacia abajo, "revelando" la imagen de fondo
                Spacer(modifier = Modifier.height(180.dp))

                // La columna que contiene toda la información de la cabecera
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = "Today's Top Hits",
                        style = MaterialTheme.typography.headlineLarge, // letra grande
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Lo mejor de Billie Eilish", // Texto de la imagen de referencia
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    // Aquí podrías agregar el logo de Spotify si lo tuvieras como un composable o imagen
                    Text(
                        text = "Spotify",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "35,212,210 saves . 2h 50m",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray, // Un color más sutil
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            // LISTA DE LAS CANCIONES
            items(musicList) { music ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp, horizontal = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent), // TTarjeta transparente
                    elevation = CardDefaults.cardElevation(0.dp) //     SIn sombra
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = rememberAsyncImagePainter(music.imagen),
                            contentDescription = music.nombre,
                            modifier = Modifier
                                .size(56.dp) // Un poco más pequeño
                                .clip(RoundedCornerShape(4.dp)), // Menos redondeo
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = music.nombre,
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.White, // Texto en blanco
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = music.artista,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Gray // Texto en gris
                            )
                        }
                        IconButton(onClick = { /* Acción */ }) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "Más opciones",
                                tint = Color.White // Ícono en blanco
                            )
                        }
                    }
                }
            }
        }




    }
}

