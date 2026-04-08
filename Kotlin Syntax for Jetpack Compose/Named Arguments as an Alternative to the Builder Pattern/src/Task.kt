fun MyText(text: String, color: String = "Black", fontSize: Int = 14): String {
    return "Text: $text, Color: $color, Size: $fontSize"
}

fun callText(): String = MyText(text = "Compose", fontSize = 24)

fun main() {
    println(callText())  // Виведе: Text: Compose, Color: Black, Size: 24
}