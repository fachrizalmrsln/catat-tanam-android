package com.budi.catattanam

import com.budi.catattanam.data.Plant
import com.budi.catattanam.data.cleanName
import com.budi.catattanam.data.decodePlants
import com.budi.catattanam.data.encodePlants
import com.budi.catattanam.data.parseDays
import com.budi.catattanam.ui.PlantViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PlantTest {
    @Test
    fun savedPlantsReadBackTheSame() {
        val plants = listOf(Plant(2, cleanName(" Cabai\tmerah\n"), 3, 1000L), Plant(1, "Mint", 1, 5L))
        assertEquals(plants, decodePlants(encodePlants(plants)))
        assertEquals("Cabai merah", plants[0].name)
        assertEquals(emptyList<Plant>(), decodePlants(""))
    }

    @Test
    fun customDaysRejectsBadInput() {
        assertEquals(10, parseDays(" 10 "))
        listOf("", "0", "-1", "366", "abc").forEach { assertNull(it, parseDays(it)) }
    }

    @Test
    fun addThenUndoSavesBothTimes() {
        val writes = mutableListOf<List<Plant>>()
        val vm = PlantViewModel(emptyList(), 3) { plants, _ -> writes += plants }
        vm.add("Mint", 7, now = 5L)
        assertEquals(7, vm.lastDays)
        vm.undo(vm.justAdded!!)
        assertEquals(listOf(1, 0), writes.map { it.size })
    }
}
