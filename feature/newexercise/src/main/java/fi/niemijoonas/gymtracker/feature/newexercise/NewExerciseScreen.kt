package fi.niemijoonas.gymtracker.feature.newexercise

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fi.joonasniemi.gymtracker.assets.R
import fi.niemijoonas.gymtracker.core.designsystem.components.GtBackground
import fi.niemijoonas.gymtracker.core.designsystem.theme.GymTrackerTheme
import fi.niemijoonas.gymtracker.core.ui.ObserveAsEvents
import org.koin.androidx.compose.koinViewModel

@Composable
fun NewExerciseScreen(
    onNavigateBack: () -> Unit,
    viewModel: NewExerciseViewModel = koinViewModel(),
) {
    val currentOnNavigateBack by rememberUpdatedState(onNavigateBack)

    val state by viewModel.state.collectAsStateWithLifecycle()

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is NewExerciseEvent.ExerciseCreated -> currentOnNavigateBack()
        }
    }

    NewExerciseScreen(
        onAction = viewModel::onAction,
        state = state,
    )
}

@Composable
internal fun NewExerciseScreen(
    onAction: (NewExerciseAction) -> Unit,
    state: NewExerciseState,
) {
    val nameState = rememberTextFieldState()

        Box(
            modifier = Modifier
                .fillMaxSize(),
        ) {
            Column(
                modifier = Modifier
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = stringResource(R.string.assets_create_new_exercise),
                    style = GymTrackerTheme.typography.headlineLarge,
                )

                TextField(
                    state = nameState,
                    label = { Text(stringResource(R.string.assets_name)) },
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences,
                    ),
                    lineLimits = TextFieldLineLimits.SingleLine,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !state.isCreatingExercise,
                )
            }

            ExtendedFloatingActionButton(
                onClick = {
                    onAction(NewExerciseAction.CreateExercise(nameState.text.toString()))
                },
                text = { Text(stringResource(R.string.assets_create)) },
                icon = {
                    Icon(
                        painter = painterResource(R.drawable.assets_add_24px),
                        contentDescription = null,
                    )
                },
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.BottomEnd),
            )
        }

}

@Preview
@Composable
private fun NewExerciseScreenPreview() {
    GymTrackerTheme {
        GtBackground {
            NewExerciseScreen(
                onAction = {},
                state = NewExerciseState(),
            )
        }
    }
}