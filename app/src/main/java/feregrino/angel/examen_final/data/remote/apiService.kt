package feregrino.angel.examen_final.data.remote

import feregrino.angel.examen_final.data.model.Character
import retrofit2.http.GET

interface ApiService {

    @GET("characters/")
    suspend fun getCharacters(): List<Character>
}