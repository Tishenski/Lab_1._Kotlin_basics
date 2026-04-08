fun ListItem(builder: (Int) -> String): String = builder(42)

fun drawList(): String = ListItem { "Item $it" }

fun main() {
    println(drawList())  // Виведе: Item 42
}