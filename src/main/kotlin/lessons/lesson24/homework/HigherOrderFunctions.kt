package lessons.lesson24.homework

// Задачи на синтаксис функций высшего порядка.
//1. Создай функцию, которая:
//принимает булево значение
//принимает функцию, принимающую строку и ничего не возвращающую
//возвращает целое число
fun e1(arg1: Boolean, arg2: (String) -> Unit): Int {
    return 0
}
//2. Создай функцию расширения целого числа, которая:
//принимает функцию расширения целого числа, принимающую строку и возвращающую список строк
//возвращает список строк
fun Int.e2(arg: Int.(String) -> List<String>): List<String> {
    return listOf<String>()
}
//3. Создай функцию с двумя дженериками расширяющую первый дженерик, которая:
//принимает функцию расширяющую первый дженерик, ничего не принимает и возвращает второй дженерик
//возвращает второй дженерик
fun <T,S> T.e3(arg: T.() -> S): S {
    return arg()
}
//4. Создай функцию, которая:
//принимает строку
//возвращает функцию, которая ничего не принимает и возвращает строку
fun e4(arg: String): () -> String {
    return {arg}
}
//5. Создай функцию расширяющую дженерик, которая:
//ничего не принимает
//возвращает функцию, принимающую строку и возвращающую дженерик
fun <T> T.e5(): (String) -> T {
    return { this }
}
//Задание 6.
//Скопируй набор кодов цвета и функцию окрашивания строки в переданный в неё цвет из набора.
object Colors {
   const val RESET = "\u001B[0m"
   const val RED = "\u001B[31m"
   const val GREEN = "\u001B[32m"
   const val YELLOW = "\u001B[33m"
   const val BLUE = "\u001B[34m"
   const val PURPLE = "\u001B[35m"
   const val CYAN = "\u001B[36m"
   const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
   return "$color$this${Colors.RESET}"
}
//Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого по пробелу разным цветом.
// Правило подбора цвета для каждого слова нужно передавать в виде функции, которая принимает слово и возвращает
// это же слово но уже "в цвете" через функцию colorize.
//Функция colorizeWords должна расширять строку и эту же строку и обрабатывать.
fun String.colorizeWords(colorizer: (String) -> String) {
    this.split(" ")
        .filter { it.isNotEmpty() }
        .forEach { println(colorizer(it)) }
}
//Напиши несколько функций обработки слов:
//цвет слова зависит от его характеристик (для каждой характеристики отдельный цвет):
//начинается с большой буквы
fun colorizeCapitalized(word: String): String =
    if (word.isNotEmpty() && word[0].isUpperCase()) word.colorize(Colors.RED) else word
//длина меньше трёх символов
fun colorizeShort(word: String): String =
    if (word.length < 3) word.colorize(Colors.GREEN) else word
//длина больше 6 символов
fun colorizeLong(word: String): String =
    if (word.length > 6) word.colorize(Colors.BLUE) else word
//длина кратна двум
fun colorizeEvenLength(word: String): String =
    if (word.length % 2 == 0) word.colorize(Colors.PURPLE) else word
//для всех прочих отдельный цвет.
fun colorizeOther(word: String): String = word.colorize(Colors.YELLOW)

//цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик.
// Когда счётчик доходит до края списка слов - он обнуляется и начинается заново.
//цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик.
// Счётчиком управляет функция, находящаяся в изменяемой переменной. Сначала это функция с инкрементом счётчика.
// Когда счётчик доходит до края списка цветов, нужно заменить функцию счётчика на функцию с декрементом.
// Когда счётчик доходит до нуля - заменить функцию счётчика на функцию с инкрементом и так далее.
//Создай переменную с длинным текстом (например из этого урока) и вызови у этой переменной функцию
// colorizeWords и передай в неё по очереди каждую из функций, проверь результат в консоли.
val colorList = listOf(
    Colors.RED, Colors.GREEN, Colors.BLUE,
    Colors.PURPLE, Colors.CYAN, Colors.YELLOW
)
var counter = 0
var step: () -> Unit = { counter++ }

fun nextColor(): String {
    val color = colorList[counter]
    step()
    if (counter >= colorList.size) {
        counter = colorList.size - 1
        step = { counter-- }
    } else if (counter < 0) {
        counter = 0
        step = { counter++ }
    }
    return color
}

fun colorizeSequential(word: String): String = word.colorize(nextColor())

fun main() {
    val text = "Kotlin is a modern programming language"

    text.colorizeWords(::colorizeCapitalized)
    text.colorizeWords(::colorizeShort)
    text.colorizeWords(::colorizeLong)
    text.colorizeWords(::colorizeEvenLength)
    text.colorizeWords(::colorizeOther)

    text.colorizeWords(::colorizeSequential) //по очереди (с переключением направления)
}
