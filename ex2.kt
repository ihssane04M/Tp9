package Tp9

fun main() {
    println("Entrez la note du premier examen : ")
    val note1 = readLine()!!.toInt()

    println("Entrez la note du deuxieme examen :")
    val note2 = readLine()!!.toInt()

    println("Entrez la note du troisième examen :")
    val note3 = readLine()!!.toDouble()

    val moyenne = (note1 + note2 + note3)/3
    println("le moyenne est : $moyenne")
    if (moyenne>=80)
        println("l'etudiant est reussé a montion")
    else(moyenne>=50)
        println("l'etudiant est reussé ")
        println("l'etudian est Echoue")
}
