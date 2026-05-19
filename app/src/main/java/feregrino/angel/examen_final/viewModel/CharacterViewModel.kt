package feregrino.angel.examen_final.viewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import feregrino.angel.examen_final.data.model.Character
import feregrino.angel.examen_final.data.remote.RetrofitInstance
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {

    val characters = mutableStateListOf<Character>()

    init {
        fetchCharacters()
    }

    private fun fetchCharacters() {

        viewModelScope.launch {

            try {

                val response =
                    RetrofitInstance.api.getCharacters()

                characters.addAll(response)

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}