class RowScope {
    fun align(): String = "Aligned!"
}

fun Row(content: RowScope.() -> String): String {
    val scope = RowScope()
    return "Row { ${scope.content()} }"
}

fun renderScoped(): String = Row { align() }

fun main() {
    println(renderScoped())  // Виведе: Row { Aligned! }
}