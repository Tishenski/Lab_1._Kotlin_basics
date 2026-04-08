fun clickable(action: (String) -> String): String = action("click")

fun addClick(): String = clickable { it.uppercase() }

fun main() {
    println(addClick())  // Виведе: CLICK
}