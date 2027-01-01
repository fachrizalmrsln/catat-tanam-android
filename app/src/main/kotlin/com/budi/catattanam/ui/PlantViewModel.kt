package com.budi.catattanam.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.budi.catattanam.data.Plant

class PlantViewModel(
    initial: List<Plant>,
    initialDays: Int,
    private val save: (List<Plant>, Int) -> Unit,
) : ViewModel() {
    var plants by mutableStateOf(initial)
        private set
    var lastDays = initialDays
        private set

    /** Tanaman yang baru disimpan dan masih bisa dibatalkan. */
    var justAdded by mutableStateOf<Plant?>(null)

    fun add(name: String, everyDays: Int, now: Long = System.currentTimeMillis()) {
        val plant = Plant((plants.maxOfOrNull { it.id } ?: 0) + 1, name, everyDays, now)
        plants = listOf(plant) + plants
        lastDays = everyDays
        justAdded = plant
        save(plants, lastDays)
    }

    fun undo(plant: Plant) {
        plants = plants.filterNot { it.id == plant.id }
        save(plants, lastDays)
    }
}
