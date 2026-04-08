fun Icon(iconId: Int, tint: String = "Black", size: Int = 24, contentDescription: String? = null): String {
    return "Icon $iconId ($contentDescription)"
}

fun drawIcon(): String = Icon(iconId = 101, contentDescription = "Search")

fun main() {
    println(drawIcon())  // Виведе: Icon 101 (Search)
}