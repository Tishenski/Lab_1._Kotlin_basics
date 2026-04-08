// Оголошуємо функцію-розширення для класу String
fun String.removeSpaces(): String {
    // 'this' вказує на конкретний рядок, для якого викликано функцію
    return this.replace(" ", "")
}

// Приклад використання:
fun main() {
    val text = "Kotlin is awesome"
    val result = text.removeSpaces()
    println(result) // Виведе: Kotlinisawesome
}