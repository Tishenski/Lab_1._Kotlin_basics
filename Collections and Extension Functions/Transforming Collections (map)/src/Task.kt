fun getWordLengths(words: List<String>): List<Int> {
    // Використовуємо map, щоб перетворити кожен рядок (String) на його довжину (Int)
    return words.map { it.length }
}