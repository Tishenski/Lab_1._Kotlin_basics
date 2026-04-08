// TODO: Оголосіть val Int.dp: String та реалізуйте get() = "${this}dp"
// Оголошення extension property
val Int.dp: String
    get() = "${this}dp"

fun main() {
    println(16.dp)    // Виведе: 16dp
    println(24.dp)    // Виведе: 24dp
    println(0.dp)     // Виведе: 0dp
    println((-5).dp)  // Виведе: -5dp
}