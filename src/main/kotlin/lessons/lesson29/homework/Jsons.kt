package lessons.lesson29.homework

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.io.File

// Задание 1
//Создай дата класс сотрудника компании Employee, содержащий:
//имя
//статус трудоустройства (булево)
//дата рождения (строка)
//должность CharacterTypes
//список подчинённых с типом Employee
enum class CharacterTypes {
   CTO,
   UX_UI,
   CRM, // Customer Relationship Manager
   FRONTEND_DEV,
   TEAM_LEAD,
   BACKEND_DEV,
   PM,
   SYSADMIN,
   QA
}
data class Employee(
    var name: String,
    var employmentStatus: Boolean,
    val birthDate: String,
    var position: CharacterTypes,
    var reportersList: MutableList<Employee>
)
//Задание 2
//Создай объекты рабочей группы так, чтобы у CTO был PM и CRM, у PM было два тим-лида (на фронт и бэк)
// и у каждого было по группе сотрудников подходящего для его стека профиля.
val e1 = Employee(
    name = "Petya", employmentStatus = true, birthDate = "1985", position = CharacterTypes.CRM,
    reportersList = mutableListOf())
val e4 = Employee(
    name = "Vasya", employmentStatus = true, birthDate="1995", position = CharacterTypes.TEAM_LEAD,
    reportersList=mutableListOf(
        Employee(
            name = "Vasyas1", employmentStatus = true, birthDate="1975", position = CharacterTypes.BACKEND_DEV,
            reportersList=mutableListOf()),
        Employee(
            name = "Vasyas2", employmentStatus = true, birthDate="1990", position = CharacterTypes.BACKEND_DEV,
            reportersList=mutableListOf()),
    )
)
val e5 = Employee(
    name = "Vasilisa", employmentStatus = true, birthDate="1995", position = CharacterTypes.TEAM_LEAD,
    reportersList=mutableListOf(
        Employee(
            name = "Vasilisas1", employmentStatus = true, birthDate="1975", position = CharacterTypes.FRONTEND_DEV,
            reportersList=mutableListOf()),
        Employee(
            name = "Vasilisas2", employmentStatus = true, birthDate="1990", position = CharacterTypes.FRONTEND_DEV,
            reportersList=mutableListOf()),
    )
)
val e2 = Employee(
    name = "Fatima", employmentStatus = true, birthDate = "1990", position = CharacterTypes.PM,
    reportersList = mutableListOf(e4, e5)
)
val e3 = Employee(
    name = "Marina", employmentStatus = true, birthDate="1980", position = CharacterTypes.CTO,
    reportersList=mutableListOf(e1, e2))
//Задание 3
//Создай функцию в которой:
//сериализуй CTO в текст с настройкой prettyPrinting
//текст запиши в файл в корне проекта.
fun serializeCTOtoFile() {
    val gson = GsonBuilder().setPrettyPrinting().create()
    gson.toJson(e3).also {
        File("structure.json").writeText(it)
    }
}
//Задание 4
//Создай функцию в которой:
//прочитай текст из файла
//десериализуй его в объект класса Employee
//распечатай в консоль
fun deserializeFromFile() {
    val gson = Gson()
    val json = File("structure.json").readText()
    val cto = gson.fromJson(json, Employee::class.java)
    println(cto)
    // Задание 5
//    ex5(cto).groupBy { it.position }
//        .map { group -> "${group.key}: ${group.value.joinToString { it.name }}" }
//        .forEach { println(it) }
}
//Задание 5
//Для любителей алгоритмов. Не обязательное для выполнения.
//Прочитай текст из файла и десериализуй в объект класса Employee.
//Сгруппируй всех сотрудников по их должности.
//Выведи в консоль в виде секций: должность и имена сотрудников через запятую.
//Получение всех сотрудников выполняется через рекурсивную функцию, которая принимает объект
// Employee а возвращает список всех Employee без вложений.
//fun ex5(arg: Employee): List<Employee> {
//    return if (arg.reportersList.isNotEmpty()) {
//        arg.reportersList
//            .flatMap {
//                ex5(it)
//            } + arg.copy(reportersList = emptyList())
//    } else {
//        listOf(arg)
//    }
//}

fun main() {
    serializeCTOtoFile()
    deserializeFromFile()
}