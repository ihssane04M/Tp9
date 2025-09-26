package Tp9

class Configuration {
    init {
        println("Configuration chargée.")
    }
}
class App {
    val config: Configuration by lazy {
        println("Chargement de la configuration.")
        Configuration()
    }
}
fun main() {
    val app = App()
    println("Configuration utilisée.")
    println(app.config)
}