package com.budi.catattanam.data

data class Plant(val id: Long, val name: String, val everyDays: Int, val lastWatered: Long)

// ponytail: satu baris teks per tanaman di SharedPreferences; pindah ke Room kalau perlu query atau ribuan data.
fun encodePlants(plants: List<Plant>): String =
    plants.joinToString("\n") { "${it.id}\t${it.everyDays}\t${it.lastWatered}\t${it.name}" }

fun decodePlants(text: String): List<Plant> = text.lines().mapNotNull { line ->
    val p = line.split('\t', limit = 4)
    if (p.size != 4) return@mapNotNull null
    Plant(p[0].toLongOrNull() ?: return@mapNotNull null, p[3], p[1].toIntOrNull() ?: return@mapNotNull null, p[2].toLongOrNull() ?: return@mapNotNull null)
}

fun cleanName(raw: CharSequence): String = raw.toString().replace('\t', ' ').replace('\n', ' ').trim()

/** Jarak siram yang diketik sendiri: 1 sampai 365 hari. */
fun parseDays(raw: CharSequence): Int? = raw.toString().trim().toIntOrNull()?.takeIf { it in 1..365 }
