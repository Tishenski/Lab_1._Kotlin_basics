// Змінюємо тип повернення на List<String>
fun getReadOnlyList(): List<String> {
    val list = mutableListOf("A", "B", "C")
    list.add("D")

    // Хоча ми повертаємо MutableList, зовні він буде сприйматися як List
    return list
}