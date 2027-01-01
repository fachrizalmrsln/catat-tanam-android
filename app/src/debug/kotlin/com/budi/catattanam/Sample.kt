package com.budi.catattanam

import android.content.Intent
import com.budi.catattanam.data.Plant

/** adb shell am start ... --ez sample true */
fun samplePlants(intent: Intent): List<Plant>? = if (!intent.getBooleanExtra("sample", false)) null else listOf(
    Plant(1, "Cabai rawit depan pintu", 1, System.currentTimeMillis()),
    Plant(2, "Tomat ceri", 2, System.currentTimeMillis()),
    Plant(3, "Kangkung di ember", 1, System.currentTimeMillis()),
    Plant(4, "Daun mint", 2, System.currentTimeMillis()),
    Plant(5, "Lidah buaya", 7, System.currentTimeMillis()),
    Plant(6, "Anggrek bulan", 3, System.currentTimeMillis()),
    Plant(7, "Sirih gading", 3, System.currentTimeMillis()),
    Plant(8, "Bayam merah", 1, System.currentTimeMillis()),
    Plant(9, "Serai belakang rumah", 3, System.currentTimeMillis()),
    Plant(10, "Kaktus meja", 14, System.currentTimeMillis()),
)
