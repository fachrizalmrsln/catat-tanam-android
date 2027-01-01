package com.budi.catattanam

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.budi.catattanam.ui.AddPlantScreen
import com.budi.catattanam.ui.PlantListScreen
import com.budi.catattanam.ui.PlantViewModel

@Composable
fun MainNavigation(viewModel: PlantViewModel) {
  val backStack = rememberNavBackStack(Main)
  val snackbar = remember { SnackbarHostState() }
  val saved = stringResource(R.string.saved)
  val undo = stringResource(R.string.undo)

  LaunchedEffect(viewModel.justAdded) {
    val plant = viewModel.justAdded ?: return@LaunchedEffect
    // Long: 10 detik, cukup untuk membaca dan menekan "Urungkan".
    val result = snackbar.showSnackbar(saved, undo, duration = SnackbarDuration.Long)
    if (result == SnackbarResult.ActionPerformed) viewModel.undo(plant)
    viewModel.justAdded = null
  }

  NavDisplay(
    backStack = backStack,
    onBack = { backStack.removeLastOrNull() },
    entryProvider =
      entryProvider {
        entry<Main> {
          PlantListScreen(viewModel.plants, snackbar, onAdd = { if (backStack.last() == Main) backStack.add(AddPlant) })
        }
        entry<AddPlant> {
          AddPlantScreen(
            defaultDays = viewModel.lastDays,
            onSave = { name, days ->
              if (backStack.last() == AddPlant) {
                viewModel.add(name, days)
                backStack.removeLastOrNull()
              }
            },
            onBack = { backStack.removeLastOrNull() },
          )
        }
      },
  )
}
