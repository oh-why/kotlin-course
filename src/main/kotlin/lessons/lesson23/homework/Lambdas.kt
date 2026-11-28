package lessons.lesson23.homework

// 1. Создай функцию, которая принимает список чисел и возвращает среднее арифметическое
// всех чётных чисел этого списка. С помощью require проверь, что список не пустой.
fun averageEven(args: List<Int>): Double {
    require(args.isNotEmpty())  {"empty list!"}
    val evens = mutableListOf<Int>()
    for (i in args) {
        if (i % 2 == 0) {
            evens.add(i)
        }
    }
    return evens.average()
}
//1 Создай аналогичную анонимную функцию.
val averageEvenAnon = fun (args: List<Int>): Double {
    require(args.isNotEmpty())  {"empty list!"}
    val evens = mutableListOf<Int>()
    for (i in args) {
        if (i % 2 == 0) {
            evens.add(i)
        }
    }
    return evens.average()
}
//2 Создай аналогичное лямбда выражение с указанием типа.
val averageEvenLambdaTyped: (List<Int>) -> Double = {
    require(it.isNotEmpty())  {"empty list!"}
    val evens = mutableListOf<Int>()
    for (i in it) {
        if (i % 2 == 0) {
            evens.add(i)
        }
    }
    evens.average()
}
//3 Создай лямбда выражение без указания типа.
val averageEvenLambda = { args: List<Int> ->
    require(args.isNotEmpty())  {"empty list!"}
    val evens = mutableListOf<Int>()
    for (i in args) {
        if (i % 2 == 0) {
            evens.add(i)
        }
    }
    evens.average()
}
//4 Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных
// (в том числе пустого).

// 2. Создай функцию, которая принимает большое число и возвращает сумму цифр этого числа.
// Сделай проверку, что входящее число больше нуля. Подсказка: для парсинга символа в число
// можно использовать функцию digitToInt()
fun e2(arg: Int): Int {
    require(arg > 0) { "number must be positive" }
    var sum = 0
    for (ch in arg.toString()) {
        sum += ch.digitToInt()
    }
    return sum
}
//1 Создай аналогичную анонимную функцию.
val e2Anon = fun(arg: Int): Int {
    require(arg > 0) { "number must be positive" }
    var sum = 0
    for (ch in arg.toString()) sum += ch.digitToInt()
    return sum
}
//2 Создай аналогичное лямбда выражение с указанием типа.
val e2LambdaTyped: (Int) -> Int = { n ->
    require(n > 0) { "number must be positive" }
    var sum = 0
    for (ch in n.toString()) sum += ch.digitToInt()
    sum
}
//3 Создай лямбда выражение без указания типа.
val e2Lambda = { n: Int ->
    require(n > 0) { "number must be positive" }
    var sum = 0
    for (ch in n.toString()) sum += ch.digitToInt()
    sum
}
//4 Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.

// 3. Создай функцию-расширение списка чисел, которая будет возвращать множество
// дубликатов чисел (встречающихся в списке более одного раза).
fun List<Int>.duplicates(): Set<Int> {
    val seen = mutableSetOf<Int>()
    val dup = mutableSetOf<Int>()
    for (x in this) {
        if (!seen.add(x)) dup.add(x)
    }
    return dup
}
//1 Создай аналогичную анонимную функцию.
val duplicatesAnon = fun(list: List<Int>): Set<Int> {
    val seen = mutableSetOf<Int>()
    val dup = mutableSetOf<Int>()
    for (x in list) {
        if (!seen.add(x)) dup.add(x)
    }
    return dup
}
//2 Создай аналогичное лямбда выражение с указанием типа.
val duplicatesLambdaTyped: (List<Int>) -> Set<Int> = { list ->
    val seen = mutableSetOf<Int>()
    val dup = mutableSetOf<Int>()
    for (x in list) {
        if (!seen.add(x)) dup.add(x)
    }
    dup
}
//3 Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.

fun main() {
    // val e1 = averageEvenLambdaTyped(listOf())
    val e11 = averageEvenLambdaTyped(listOf(1))
    println(e11)
    val e12 = averageEvenLambdaTyped(listOf(2, 1))
    println(e12)
    // val e13 = averageEvenLambda(listOf())
    val e14 = averageEvenLambda(listOf(3))
    println(e14)
    val e15 = averageEvenLambda(listOf(4, 6))
    println(e15)

    println(e2(12345))          // 15
    println(e2Anon(999))        // 27
    println(e2LambdaTyped(100)) // 1
    println(e2Lambda(7))        // 7

    println(listOf(1, 2, 2, 3, 3, 3).duplicates())        // [2, 3]
    println(duplicatesAnon(listOf(1, 1, 2)))               // [1]
    println(duplicatesLambdaTyped(listOf(5, 5, 5, 1)))     // [5]
    println(duplicatesLambdaTyped(listOf(1, 2, 3)))        // []
}