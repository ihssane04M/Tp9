package Tp9

class MyRunnable : Runnable {
    override fun run() {
        while (true) {
            println("Message toutes les secondes")
            Thread.sleep(1000)
        }
    }
}

fun main() {
    val thread1 = Thread(MyRunnable())
    val thread2 = Thread(MyRunnable())

    thread1.start()
    thread2.start()
}