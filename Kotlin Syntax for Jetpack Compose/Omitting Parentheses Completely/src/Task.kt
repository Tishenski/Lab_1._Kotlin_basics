fun Column(content: () -> String): String = "Col:\n  ${content()}"

fun drawColumn(): String = Column { "Item" }

fun main() {
    println(drawColumn())
    // Виведе:
    // Col:
    //   Item
}