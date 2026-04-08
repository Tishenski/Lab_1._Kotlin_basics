class ColumnScope(val name: String = "ColScope")

fun Column(content: ColumnScope.() -> String): String = ColumnScope().content()

fun getName(): String = Column { this.name }

fun main() {
    println(getName())  // Виведе: ColScope
}