package id.ac.itera.laporkampus.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// DTO untuk entitas utama proyek kelompok (Tugas).
// Disamakan dengan bentuk JSON API (contoh: jsonplaceholder /todos):
// { "userId": 1, "id": 1, "title": "...", "completed": false }
@Serializable
data class TugasDto(
    @SerialName("userId") val userId: Int = 0,
    @SerialName("id") val id: Int,
    @SerialName("title") val judul: String,
    @SerialName("completed") val selesai: Boolean = false
)

// DTO untuk POST (membuat tugas baru).
@Serializable
data class TugasBaruDto(
    @SerialName("userId") val userId: Int = 1,
    @SerialName("title") val judul: String,
    @SerialName("completed") val selesai: Boolean = false
)
