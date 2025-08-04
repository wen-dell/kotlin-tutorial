package controlflow

fun main() {
    dayOfTheWeek(1)
    dayOfTheWeek(2)
    dayOfTheWeek(3)
    dayOfTheWeek(4)
    dayOfTheWeek(5)
    dayOfTheWeek(6)
    dayOfTheWeek(7)
}

fun dayOfTheWeek(day: Int) {
    when(day) {
        1 -> println("Monday")
        2 -> println("Tuesday")
        3 -> println("Wednesday")
        4 -> println("Thursday")
        5 -> println("Friday")
        6 -> println("Saturday")
        7 -> println("Sunday")
    }
}