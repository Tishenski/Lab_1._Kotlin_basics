fun Card(elevation: Int = 0, content: () -> String): String {
    return "Card(elev=$elevation) { ${content()} }"
}

fun drawCard(): String = Card(elevation = 4) { "CardText" }

fun main() {
    println(drawCard())  // Виведе: Card(elev=4) { CardText }
}