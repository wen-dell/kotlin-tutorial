package controlflow

fun main() {
    for (i in 0..3) {
        println(i)
    }

    for (i in 0 until 3) {
        println(i)
    }

    for (i in 2..8 step 2) {
        println(i)
    }

    for (i in 3 downTo 0) {
        println(i)
    }
}