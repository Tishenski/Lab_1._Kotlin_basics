fun processData(numbers: List<Int>): List<Int> {
    return numbers
        .filter { it > 0 }      // фільтруємо лише додатні числа
        .map { it * 2 }         // множимо кожне на 2
}