package com.example.clinicamerakiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.clinicamerakiapp.ui.theme.ClinicaMerakiAPPTheme
import com.example.clinicamerakiapp.navigation.AppNavigation

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ClinicaMerakiAPPTheme {
                AppNavigation()
            }
        }
    }
}
