class LazyItemScope {
    fun item(block: () -> String): String = "Item(${block()})"
}

fun LazyColumn(content: LazyItemScope.() -> String): String {
    return "Lazy[${LazyItemScope().content()}]"
}

fun renderList(): String = LazyColumn { item { "Data" } }

fun main() {
    println(renderList())  // Виведе: Lazy[Item(Data)]
}