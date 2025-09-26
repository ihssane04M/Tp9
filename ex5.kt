package Tp9

fun expensiveCalculation(): Int {
    Thread.sleep(2000) // Simule un délai
    return 42
}
fun main() {
    val result: Int by lazy { expensiveCalculation() }
    println("Le résultat du calcul est : $result")
}