fun Column(content: () -> String): String = "C[${content()}]"
fun Row(content: () -> String): String = "R[${content()}]"

fun drawNested(): String = Column { Row { "Text" } }

fun main() {
    println(drawNested())  // Виведе: C[R[Text]]
}