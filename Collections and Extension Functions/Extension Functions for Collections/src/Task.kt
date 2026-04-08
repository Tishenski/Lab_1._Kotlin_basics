fun List<Int>.sumOdd(): Int {
    var sum = 0
    for (item in this) {
        if (item % 2 != 0) {  // перевіряємо, чи число непарне
            sum += item
        }
    }
    return sum
}