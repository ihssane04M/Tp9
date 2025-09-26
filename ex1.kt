package Tp9

fun main() {
    println("Entrez le premier nombre :")
    val number1 = readLine()!!.toInt()
    println("Entrez le deuxième nombre :")
    val number2 = readLine()!!.toInt()
    val sum = number1 + number2
    println("Addition : $sum")
    val subtraction = number1 - number2
    println("Soustraction : $subtraction")
    val multiplication = number1 * number2
    println("Multiplication : $multiplication")
    try {
        val division = number1 / number2
        println("Division : $division")
    } catch (e: ArithmeticException) {
        println("Erreur : Division par zéro.")
    }
    if (number1 > number2) {
        println("Le premier nombre est supérieur au second.")
    }
    if (sum % 2 == 0) {
        println("La somme est paire.")
    } else {
        println("La somme est impaire.")
    }
}