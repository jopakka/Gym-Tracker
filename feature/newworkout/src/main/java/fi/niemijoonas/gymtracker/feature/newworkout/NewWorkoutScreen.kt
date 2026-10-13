package fi.niemijoonas.gymtracker.feature.newworkout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fi.joonasniemi.gymtracker.assets.R
import fi.niemijoonas.gymtracker.core.designsystem.theme.GymTrackerTheme
import fi.niemijoonas.gymtracker.core.ui.ObserveAsEvents
import fi.niemijoonas.gymtracker.core.ui.components.Picker
import fi.niemijoonas.gymtracker.core.ui.components.rememberPickerItems
import org.koin.androidx.compose.koinViewModel

@Composable
fun NewWorkoutScreen(
    onNavigateBack: () -> Unit,
    viewModel: NewWorkoutViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val currentOnNavigateBack by rememberUpdatedState(onNavigateBack)
    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            NewWorkoutEvent.ExerciseAdded -> currentOnNavigateBack()
        }
    }
    NewWorkoutScreen(viewModel::onAction, state, onNavigateBack)
}

@Composable
internal fun NewWorkoutScreen(
    onAction: (NewWorkoutAction) -> Unit,
    state: NewWorkoutState,
    onNavigateBack: () -> Unit,
) {
    var name by rememberSaveable { mutableStateOf("") }
    val exerciseItems = rememberPickerItems(state.exercises) { it.name }

    Column(
        modifier = Modifier.fillMaxSize().imePadding()
            .verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(stringResource(R.string.assets_add_for_today), style = GymTrackerTheme.typography.headlineLarge)
        if (state.isLoading || state.isSaving) CircularProgressIndicator()
        if (!state.isLoading && state.exercises.isNotEmpty()) {
            Picker(
                items = exerciseItems,
                selected = state.selectedExercise,
                onSelect = { onAction(NewWorkoutAction.SelectExercise(it)) },
                label = { Text(stringResource(R.string.assets_choose_exercise)) },
            )
            Button(
                onClick = { onAction(NewWorkoutAction.AddSelectedExercise) },
                enabled = state.selectedExercise != null && !state.isSaving,
                modifier = Modifier.fillMaxWidth(),
            ) { Text(stringResource(R.string.assets_add_for_today)) }
        }
        Text(stringResource(R.string.assets_create_new_exercise), style = GymTrackerTheme.typography.titleMedium)
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(stringResource(R.string.assets_name)) },
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
            singleLine = true,
            enabled = !state.isSaving,
            modifier = Modifier.fillMaxWidth(),
        )
        Button(
            onClick = { onAction(NewWorkoutAction.CreateAndAddExercise(name)) },
            enabled = name.isNotBlank() && !state.isSaving && !state.isLoading && state.error != NewWorkoutError.LOAD,
            modifier = Modifier.fillMaxWidth(),
        ) { Text(stringResource(R.string.assets_create_and_add)) }
        state.error?.let { error ->
            Text(
                stringResource(when (error) {
                    NewWorkoutError.LOAD -> R.string.assets_load_error
                    NewWorkoutError.SAVE -> R.string.assets_save_error
                    NewWorkoutError.DUPLICATE_NAME -> R.string.assets_duplicate_exercise
                }),
                color = GymTrackerTheme.colorScheme.error,
            )
            if (error == NewWorkoutError.LOAD) {
                TextButton(onClick = { onAction(NewWorkoutAction.RetryLoad) }) {
                    Text(stringResource(R.string.assets_retry))
                }
            }
        }
        TextButton(onClick = onNavigateBack, enabled = !state.isSaving) {
            Text(stringResource(R.string.assets_cancel))
        }
    }
}
