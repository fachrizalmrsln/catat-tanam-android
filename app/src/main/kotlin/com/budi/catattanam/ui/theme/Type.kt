package com.budi.catattanam.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontWeight

private val Base = Typography()

// Nama tanaman (titleLarge) sengaja jadi teks paling besar di daftar.
val Typography = Base.copy(
    titleLarge = Base.titleLarge.copy(fontWeight = FontWeight.SemiBold),
)
