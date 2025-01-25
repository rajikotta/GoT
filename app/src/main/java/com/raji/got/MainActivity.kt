package com.raji.got

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.raji.got.navigation.AppNavHost
import com.raji.got.ui.theme.GOTTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GOTTheme {
                Scaffold(modifier = Modifier
                    .fillMaxSize()
                    .padding(),
                    topBar = {
                        Image(
                            painter = painterResource(R.drawable.got), contentScale = ContentScale.FillWidth,
                            contentDescription = "",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(230.dp)
                        )

                    }) { innerPadding ->
                    Surface(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        AppNavHost(modifier = Modifier.background(Color.White))
                    }
                }
            }
        }
    }
}

