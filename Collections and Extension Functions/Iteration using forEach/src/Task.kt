fun processNames(names: List<String>): String {
    var result = ""

    // Використовуємо forEach для ітерації по кожному імені
    names.forEach {
        result += "$it, "
    }

    return result
}