package Tp9

class UtilisateurService {
    fun init() {
        println("Service utilisateur initialisé.")
    }
}
class Application {
    lateinit var service: UtilisateurService
    fun initializeService() {
        service = UtilisateurService()
        service.init()
    }
    fun useService() {
        println("Utilisation du service utilisateur.")
    }
}
fun main() {
    val app = Application()
    app.initializeService()
    app.useService()
}