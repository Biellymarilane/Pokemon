import Experiencia
import com.google.gson.Gson
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.util.Locale
import java.util.Scanner

fun main() {

    val leitor = Scanner(System.`in`)
    print("Digite um ID: ")
    val buscador = leitor.nextInt()

    val client: HttpClient = HttpClient.newHttpClient()
    val request = HttpRequest.newBuilder()
        .uri(URI.create("https://pokeapi.co/api/v2/pokemon/$buscador"))
        .build()

    val response = client
        .send(request, HttpResponse.BodyHandlers.ofString())

    val dados = response.body()

    val gson = Gson()

    val buscarAPI = gson.fromJson(dados, Informacoes::class.java)

    val meuPokemom =
        Pokemon(nome = buscarAPI.name, habilidades = buscarAPI.abilities, experiencia = buscarAPI.base_experience)

    println("NOME: ")
    println(meuPokemom.nome.replaceFirstChar { it.uppercase() })
    println()
    println("HABILIDADES: ")
    for (i in meuPokemom.habilidades) {
        print("- ")
        println(i.ability.name.replaceFirstChar { it.uppercase() })
    }
    println("")
    println("EXPERIENCIA: ")
    println(meuPokemom.experiencia)


}