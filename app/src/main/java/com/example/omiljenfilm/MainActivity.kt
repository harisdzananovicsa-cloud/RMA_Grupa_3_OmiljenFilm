package com.example.omiljenfilm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.omiljenfilm.ui.screens.GlavniEkran
import com.example.omiljenfilm.ui.screens.PocetniEkran
import com.example.omiljenfilm.ui.theme.OmiljenFilmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OmiljenFilmTheme {
                // rememberSaveable cuva stanje i nakon rotacije ekrana (landscape)
                var prikaziGlavniEkran by rememberSaveable { mutableStateOf(false) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (prikaziGlavniEkran) {
                        GlavniEkran(
                            onNazadClick = { prikaziGlavniEkran = false },
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        PocetniEkran(
                            onZapocniClick = { prikaziGlavniEkran = true },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}

