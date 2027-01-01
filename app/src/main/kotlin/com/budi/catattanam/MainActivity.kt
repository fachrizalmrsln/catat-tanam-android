package com.budi.catattanam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.budi.catattanam.data.decodePlants
import com.budi.catattanam.data.encodePlants
import com.budi.catattanam.ui.PlantViewModel
import com.budi.catattanam.ui.theme.CatatTanamTheme

class MainActivity : ComponentActivity() {
  private val plantViewModel: PlantViewModel by viewModels {
    viewModelFactory {
      initializer {
        val sample = samplePlants(intent)
        if (sample != null) {
          // Contoh (hanya versi debug): tidak membaca dan tidak menulis data asli.
          PlantViewModel(sample, 3) { _, _ -> }
        } else {
          val prefs = getSharedPreferences("plants", MODE_PRIVATE)
          PlantViewModel(decodePlants(prefs.getString("plants", "").orEmpty()), prefs.getInt("last_days", 3)) { plants, days ->
            prefs.edit().putString("plants", encodePlants(plants)).putInt("last_days", days).apply()
          }
        }
      }
    }
  }

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    enableEdgeToEdge()
    setContent { CatatTanamTheme { MainNavigation(plantViewModel) } }
  }
}
