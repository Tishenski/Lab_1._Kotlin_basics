fun Row(modifier: String, content: () -> String): String = "Row($modifier) { ${content()} }"

fun buildUI(): String = Row("Fill") { "Child" }

fun main() {
    println(buildUI())  // Виведе: Row(Fill) { Child }
}