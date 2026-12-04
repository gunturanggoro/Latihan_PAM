package id.ac.itera.laporkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// Soal 3: buatClient() — satu tempat konfigurasi Ktor.
fun buatClient(): HttpClient = HttpClient {
    expectSuccess = true
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 15_000
    }
}

// Kelas Api: GET semua, GET satu, POST.
class Api(
    private val client: HttpClient = buatClient(),
    private val baseUrl: String = "https://jsonplaceholder.typicode.com"
) {
    suspend fun getSemua(): List<TugasDto> =
        client.get("$baseUrl/todos").body()

    suspend fun getSatu(id: Int): TugasDto =
        client.get("$baseUrl/todos/$id").body()

    suspend fun post(baru: TugasBaruDto): TugasDto =
        client.post("$baseUrl/todos") {
            contentType(ContentType.Application.Json)
            setBody(baru)
        }.body()
}
