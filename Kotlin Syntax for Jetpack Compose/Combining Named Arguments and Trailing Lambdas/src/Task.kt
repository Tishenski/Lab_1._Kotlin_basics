fun Button(onClick: String, content: () -> String): String = "Btn($onClick) [${content()}]"

fun clickBtn(): String = Button(onClick = "Submit") { "Text inside" }

fun main() {
    println(clickBtn())  // Виведе: Btn(Submit) [Text inside]
}