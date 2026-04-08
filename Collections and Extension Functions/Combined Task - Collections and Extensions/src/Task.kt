// TODO: Напишіть функцію-розширення List<String>.getImportantWords(): List<String>
// Оголошуємо функцію-розширення для списку рядків
fun List<String>.getImportantWords(): List<String> {
    return this
        .filter { it.startsWith("K") } // Залишаємо слова на букву "K"
        .map { it.uppercase() }        // Переводимо їх у ВЕРХНІЙ РЕГІСТР
}

// Приклад використання:
fun main() {
    val words = listOf("Kotlin", "java", "Ktor", "apple", "Kafka")
    val important = words.getImportantWords()

    println(important) // Виведе: [KOTLIN, KTOR, KAFKA]
}