fun getNumbersGreaterThanTen(numbers: List<Int>): List<Int> {
    // Використовуємо it для звернення до поточного елемента списку
    return numbers.filter { it > 10 }
}