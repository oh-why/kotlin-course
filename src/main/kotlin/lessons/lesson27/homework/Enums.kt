package lessons.lesson27.homework

// Задание 1
//Создай Enum со статусами прохождения теста (passed, broken, failed).
enum class TestStatuses {
    passed,
    broken,
    failed
}
//Создай Enum с типами жилой недвижимости для сайта аренды, включая человекопонятные названия этих типов.
enum class EstateTypes(val readableName: String) {
    APARTMENT("Апартаменты"),
    APARTMENT_REGISTERED("Квартира"),
    HOUSE("Дом"),
    TOWNHOUSE("Таунхас")
}
//Создай Enum с планетами солнечной системы, включая расстояние до солнца в астрономических единицах и вес планеты.
enum class Planets(val distanceToSun: Double, val weight: Double) {
    MERCURY(0.39, 3.3e23),
    VENUS(0.71, 4.87e24),
    EARTH(1.0, 5.97e24)
}
//Задание 2
//Создай функцию, которая выводит на печать человекочитаемые названия типов недвижимости
// в порядке возрастания длины названия enum.
fun printEstateTypes() {
    EstateTypes.entries
        .sortedBy { it.name.length }
        .forEach { println(it.readableName) }
}

//Задание 3
//Создай функцию, которая принимает лямбду без аргументов и возвращаемого значения и
// возвращает Enum со статусом прохождения теста в зависимости от того как выполнится принятая лямбда:
//если без исключений - PASSED
//если будет AssertionError - FAILED
//прочие исключения  - BROKEN
fun runTest(block: () -> Unit): TestStatuses {
    return try {
        block()
        TestStatuses.passed
    } catch (e: AssertionError) {
        TestStatuses.failed
    } catch (e: Throwable) {
        TestStatuses.broken
    }
}
//Задание 4
//Создай функцию, которая принимает лямбду и возвращает enum планеты. Лямбда должна принимать
// планету и возвращать булево значение. Лямбда здесь выступает в качестве фильтра,
// который должен отфильтровать список всех планет по какому-либо признаку (расстояние или вес).
// Вернуть нужно первый элемент из отфильтрованного списка или выкинуть исключение если список пустой.
fun findPlanet(filter: (Planets) -> Boolean): Planets {
    val found = Planets.entries.firstOrNull(filter)
        ?: throw NoSuchElementException("No planet matches the filter")
    return found
}
