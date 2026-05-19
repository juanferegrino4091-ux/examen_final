package feregrino.angel.examen_final.ui1.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import feregrino.angel.examen_final.ui1.components.CharacterCard
import feregrino.angel.examen_final.viewModel.CharacterViewModel

@Composable
fun CharacterScreen(
    viewModel: CharacterViewModel = viewModel()
) {

    LazyColumn {

        items(viewModel.characters) { character ->

            CharacterCard(character)
        }
    }
}