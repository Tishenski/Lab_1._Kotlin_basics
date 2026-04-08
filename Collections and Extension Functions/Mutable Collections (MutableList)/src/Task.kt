fun createMutableList(): MutableList<Int> {
    // Створюємо змінний список із початковими значеннями 1 та 2
    val numbers = mutableListOf(1, 2)

    // Додаємо число 3 до списку
    numbers.add(3)

    // Повертаємо змінений список
    return numbers
}