package com.budi.catattanam.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.budi.catattanam.R
import com.budi.catattanam.data.cleanName
import com.budi.catattanam.data.parseDays

private val PRESETS = listOf(1, 2, 3, 7)
private const val OTHER = 0

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPlantScreen(defaultDays: Int, onSave: (String, Int) -> Unit, onBack: () -> Unit) {
    val name = rememberTextFieldState()
    val custom = rememberTextFieldState(if (defaultDays in PRESETS) "" else defaultDays.toString())
    var choice by rememberSaveable { mutableStateOf(if (defaultDays in PRESETS) defaultDays else OTHER) }
    // Fokus ke isian "Lainnya" hanya saat baru dipilih, bukan saat layar dibuka.
    var focusCustom by remember { mutableStateOf(false) }
    var nameError by rememberSaveable { mutableStateOf(false) }
    var daysError by rememberSaveable { mutableStateOf(false) }
    val nameFocus = remember { FocusRequester() }
    val customFocus = remember { FocusRequester() }

    fun submit() {
        val clean = cleanName(name.text)
        val days = if (choice == OTHER) parseDays(custom.text) else choice
        nameError = clean.isEmpty()
        daysError = days == null
        if (!nameError && days != null) onSave(clean, days) else if (nameError) nameFocus.requestFocus() else customFocus.requestFocus()
    }

    // Setelah layar diputar, kembali ke isian "Lainnya" kalau nama sudah terisi.
    LaunchedEffect(Unit) {
        if (choice == OTHER && name.text.isNotBlank()) customFocus.requestFocus() else nameFocus.requestFocus()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.add_plant)) },
                navigationIcon = {
                    IconButton(onBack) { Icon(painterResource(R.drawable.ic_back), stringResource(R.string.back)) }
                },
            )
        },
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).consumeWindowInsets(padding).imePadding()
                .verticalScroll(rememberScrollState()).wrapContentWidth().widthIn(max = 600.dp).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            OutlinedTextField(
                state = name,
                modifier = Modifier.fillMaxWidth().focusRequester(nameFocus),
                label = { Text(stringResource(R.string.plant_name)) },
                lineLimits = TextFieldLineLimits.SingleLine,
                isError = nameError,
                supportingText = if (nameError) ({ Text(stringResource(R.string.name_error)) }) else null,
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences, imeAction = ImeAction.Done),
                onKeyboardAction = { submit() },
                shape = MaterialTheme.shapes.medium,
            )
            Text(stringResource(R.string.water_how_often), style = MaterialTheme.typography.titleMedium)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                (PRESETS + OTHER).forEach { days ->
                    val selected = choice == days
                    FilterChip(
                        selected = selected,
                        onClick = {
                            choice = days
                            daysError = false
                            focusCustom = days == OTHER
                        },
                        label = {
                            Text(
                                if (days == OTHER) stringResource(R.string.other)
                                else pluralStringResource(R.plurals.days, days, days),
                            )
                        },
                        leadingIcon = if (selected) ({ Icon(painterResource(R.drawable.ic_check), null) }) else null,
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = MaterialTheme.colorScheme.outline,
                        ),
                        modifier = Modifier.heightIn(min = 40.dp),
                    )
                }
            }
            if (choice == OTHER) {
                OutlinedTextField(
                    state = custom,
                    modifier = Modifier.fillMaxWidth().focusRequester(customFocus),
                    label = { Text(stringResource(R.string.every_how_many_days)) },
                    lineLimits = TextFieldLineLimits.SingleLine,
                    isError = daysError,
                    supportingText = if (daysError) ({ Text(stringResource(R.string.days_error)) }) else null,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                    onKeyboardAction = { submit() },
                    shape = MaterialTheme.shapes.medium,
                )
                LaunchedEffect(Unit) {
                    if (focusCustom) {
                        customFocus.requestFocus()
                        focusCustom = false
                    }
                }
            }
            Button(::submit, Modifier.fillMaxWidth().heightIn(min = 56.dp), shape = MaterialTheme.shapes.medium) {
                Text(stringResource(R.string.save_plant))
            }
        }
    }
}
