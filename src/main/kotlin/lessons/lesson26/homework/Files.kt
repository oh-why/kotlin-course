package lessons.lesson26.homework

import java.io.File


// Задача 1
//Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!",
// а затем проверьте, существует ли файл. Реши задачу с использованием scope функции без создания переменной.
fun main() {
    File("workspace/task1/example.txt").apply {
        parentFile.mkdirs()
        createNewFile()
        writeText("Hello, Kotlin!")
        println(exists())
    }

//Задача 2
//Создайте директорию workspace/task2/testDir. Проверьте, является ли она директорией, и выведите
// её абсолютный путь.
    val e2 = File("workspace/task2/testDir")
    e2.mkdirs()
    println(e2.isDirectory)
    println(e2.absolutePath)

//Задача 3
//Создайте директорию workspace/task3/structure. Внутри директории structure создайте папку myDir
// с двумя вложенными поддиректориями subDir1 и subDir2. Проверьте, что myDir действительно содержит
// эти поддиректории. Используй scope функции для минимизации создания переменных а так же метод
// file.resolve("myDir") для создания нового объекта File путём добавления к существующему пути ещё
// одной секции. И так же для других директорий.
    File("workspace/task3/structure").apply {
        mkdirs()
        resolve("myDir").apply {
            mkdirs()
            resolve("subDir1").mkdirs()
            resolve("subDir2").mkdirs()
            val children = list().orEmpty()
            println("subDir1 exists: ${"subDir1" in children}")
            println("subDir2 exists: ${"subDir2" in children}")
        }
    }

//Задача 4
//Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов
// и директорий. Удалите директорию workspace/task4 со всем содержимым
    File("workspace/task4/temp").apply {
        mkdirs()

        resolve("file1.txt").writeText("one")
        resolve("file2.txt").writeText("two")

        resolve("nested1").mkdirs()
        resolve("nested2").mkdirs()
        resolve("nested1/deep.txt").writeText("deep")
    }
    File("workspace/task4").deleteRecursively()

//Задача 5
//Создайте файл workspace/task5/config/config.txt. запишите в него список параметров (в формате ключ=значение),
// а затем прочитайте файл и выведите только значения.
    File("workspace/task5/config/config.txt").apply {
        parentFile.mkdirs()
        writeText(
            """
            key=value
            key1=value10
            """.trimIndent()
        )
        // читаем и выводим только значения (то, что после "=")
        readLines()
            .filter { it.isNotBlank() }
            .forEach { line ->
                val value = line.substringAfter("=")
                println(value)
            }
    }

//Задача 6
//Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом пути файлов
    File("workspace").apply {
        println("=== Директории ===")
        walkTopDown()
            .filter { it.isDirectory }
            .forEach { println(it.path) }

        println("=== Файлы ===")
        walkTopDown()
            .filter { it.isFile }
            .forEach { println(it.path) }
    }

//Задача 7
//Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md. Если файла нет,
// создайте его и запишите текст "This is a README file.". Проверьте текст в файле.
    File("workspace/task7/docs").apply {
        mkdirs()
        val readme = resolve("readme.md")
        if (!readme.exists()) {
            readme.writeText("This is a README file.")
        }
        // проверяем текст в файле
        println(readme.readText())
    }

//Задача 8
//Создайте файлы
//workspace/task8/data/1/4/prod/data14.mysql
//workspace/task8/data/2/3/prod/data23.mysql
//workspace/task8/data/5/2/prod/data52.mysql
//Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data
// сохраняя структуру директорий. Для копирования используй метод copyTo. Для получения относительного
// пути начиная от data используй relativeTo от пути до файла, передавая в него путь до базовой
// директории (то-есть data). Полученный relative фрагмент можно присоединить к пути бэкапа через
// resolve и таким образом получить путь назначения копирования, например
// workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь.
    val dataDir = File("workspace/task8/data")
    val backupDir = File("workspace/task8/backup")

    // создаём файлы
    listOf(
        "1/4/prod/data14.mysql",
        "2/3/prod/data23.mysql",
        "5/2/prod/data52.mysql"
    ).forEach { relativePath ->
        dataDir.resolve(relativePath).apply {
            parentFile.mkdirs()
            writeText("-- data for $relativePath")
        }
    }

    backupDir.mkdirs()

    dataDir.walkTopDown()
        .filter { it.isFile }
        .forEach { file ->
            // относительный путь от data: например 1/4/prod/data14.mysql
            val relative = file.relativeTo(dataDir)
            // путь назначения: backup/1/4/prod/data14.mysql
            val destination = backupDir.resolve(relative)
            destination.parentFile.mkdirs()
            file.copyTo(destination, overwrite = true)
        }

    println("=== backup содержимое ===")
    backupDir.walkTopDown()
        .filter { it.isFile }
        .forEach { println(it.path) }
}
