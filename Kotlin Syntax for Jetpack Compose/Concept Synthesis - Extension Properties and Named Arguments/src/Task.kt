val Int.dp: String get() = "${this}dp"

fun Padding(all: String): String = "Pad: $all"

fun setupPadding(): String = Padding(all = 16.dp)

fun main() {
    println(setupPadding())  // Виведе: Pad: 16dp
}