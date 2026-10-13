package fi.niemijoonas.gymtracker.feature.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import fi.joonasniemi.gymtracker.assets.R
import fi.niemijoonas.gymtracker.core.designsystem.components.GtBackground
import fi.niemijoonas.gymtracker.core.designsystem.theme.GymTrackerTheme
import fi.niemijoonas.gymtracker.core.ui.ObserveAsEvents
import org.koin.androidx.compose.koinViewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.res.stringResource

@Composable
fun HomeScreen(
    onNavigateToNewWorkout: () -> Unit,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val currentOnNavigateToNewWorkout by rememberUpdatedState(onNavigateToNewWorkout)

    ObserveAsEvents(viewModel.events) { event ->
        when (event) {
            is HomeEvents.StartNewWorkout -> currentOnNavigateToNewWorkout()
        }
    }

    HomeScreen(
        onAction = viewModel::onAction,
        state = state,
    )
}

@Composable
internal fun HomeScreen(
    onAction: (HomeAction) -> Unit,
    state: HomeState,
) {
    Box(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(stringResource(R.string.assets_today_workout), style = GymTrackerTheme.typography.headlineLarge)
            when {
                state.isLoading -> CircularProgressIndicator()
                state.hasError -> {
                    Text(stringResource(R.string.assets_load_error))
                    TextButton(onClick = { onAction(HomeAction.RetryLoad) }) {
                        Text(stringResource(R.string.assets_retry))
                    }
                }
                state.exercises.isEmpty() -> Text(stringResource(R.string.assets_today_empty))
                else -> LazyColumn(
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 88.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(state.exercises, key = { it.id }) { exercise ->
                        Card(Modifier.fillMaxWidth()) {
                            Text(exercise.name, modifier = Modifier.padding(16.dp))
                        }
                    }
                }
            }
        }

        ExtendedFloatingActionButton(
            onClick = { onAction(HomeAction.StartNewWorkout) },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.BottomEnd),
        ) {
            Icon(
                painter = painterResource(R.drawable.assets_add_24px),
                contentDescription = null,
            )
            Text(stringResource(R.string.assets_add_exercise))
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    GymTrackerTheme {
        GtBackground {
            HomeScreen(
                onAction = {},
                state = HomeState(),
            )
        }
    }
}
