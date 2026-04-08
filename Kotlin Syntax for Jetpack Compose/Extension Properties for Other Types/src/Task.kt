// TODO: Оголосіть val Float.sp: String та реалізуйте get()
// Оголошення extension property
val Float.sp: String
    get() = "${this}sp"

fun main() {
    println(24.5f.sp)   // Виведе: 24.5sp
    println(0.5f.sp)    // Виведе: 0.5sp
    println(100f.sp)    // Виведе: 100.0sp
}