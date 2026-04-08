fun MyButton(onClick: String, enabled: Boolean): String = "Button($onClick, $enabled)"

fun renderButton(): String = MyButton(enabled = false, onClick = "Action")

fun main() {
    println(renderButton())  // Виведе: Button(Action, false)
}