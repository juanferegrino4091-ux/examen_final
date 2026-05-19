package feregrino.angel.examen_final.ui1.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import feregrino.angel.examen_final.data.model.Character

@Composable
fun CharacterCard(character: Character) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            AsyncImage(
                model = character.image,
                contentDescription = character.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Nombre: ${character.name}")

            Text(text = "Sexo: ${character.gender}")

            Text(
                text = "Primer episodio: ${
                    character.firstEpisode ?: "No disponible"
                }"
            )
        }
    }
}