package Tp9

class DatabaseConnection {
    init {
        println("Connexion à la base de données établie.")
    }
}
class DatabaseManager {
    lateinit var connection: DatabaseConnection

    fun initializeConnection() {
        connection = DatabaseConnection()
    }
    fun performDatabaseOperation() {
        if (::connection.isInitialized) {
            println("Opération de base de données exécutée.")
        } else {
            println("Erreur : Connexion non initialisée.")
        }
    }
}
fun main() {
    val dbManager = DatabaseManager()
    dbManager.initializeConnection()
    dbManager.performDatabaseOperation()
}
