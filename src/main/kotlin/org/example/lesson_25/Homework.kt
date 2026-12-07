package org.example.lesson_25

// Создай функцию, которая:
//принимает булево значение
//принимает функцию, принимающую строку и ничего не возвращающую
//возвращает целое число

fun ex1(arg: Boolean, func: (String) -> Unit): Int {
    TODO()
}

//Создай функцию расширения целого числа, которая:
//принимает функцию расширения целого числа, принимающую строку и возвращающую список строк
//возвращает список строк

fun Int.ex2(func: Int.(String) -> List<String>): List<String> {
    TODO()
}

//Создай функцию с двумя дженериками расширяющую первый дженерик, которая:
//принимает функцию расширяющую первый дженерик, ничего не принимает и возвращает второй дженерик
//возвращает второй дженерик

fun <T, R> T.ex3(func: T.() -> R): R {
    TODO()
}
//Создай функцию, которая:
//принимает строку
//возвращает функцию, которая ничего не принимает и возвращает строку

fun ex4(line: String): () -> String {
    TODO()
}

//Создай функцию расширяющую дженерик, которая:
//ничего не принимает
//возвращает функцию, принимающую строку и возвращающую дженерик

fun <T> T.ex5(): (String) -> T {
    TODO()
}

// 6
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

// Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого по пробелу разным цветом.
// Правило подбора цвета для каждого слова нужно передавать в виде функции,
// которая принимает слово и возвращает это же слово но уже "в цвете" через функцию colorize.

// Функция colorizeWords
fun String.colorizeWords(colorRule: (String) -> String) {
    this.split(" ").forEach { word ->
        print("${colorRule(word)} ")
    }
    println()
}

// Цвет зависит от характеристик слова
fun colorByCharacteristics(word: String): String {
    return when {
        word.first().isUpperCase() -> word.colorize(Colors.RED)
        word.length < 3 -> word.colorize(Colors.GREEN)
        word.length > 6 -> word.colorize(Colors.BLUE)
        word.length % 2 == 0 -> word.colorize(Colors.YELLOW)
        else -> word.colorize(Colors.PURPLE)
    }
}

// Цвета по очереди с циклическим счётчиком
fun colorByCounter(): (String) -> String {
    val colors = listOf(
        Colors.RED,
        Colors.GREEN,
        Colors.YELLOW,
        Colors.BLUE,
        Colors.PURPLE,
        Colors.CYAN
    )

    var counter = 0

    return { word ->
        val coloredWord = word.colorize(colors[counter])
        counter = (counter + 1) % colors.size
        coloredWord
    }
}


// Смена направления счётчика
fun colorByBounceCounter(): (String) -> String {
    val colors = listOf(
        Colors.RED,
        Colors.GREEN,
        Colors.YELLOW,
        Colors.BLUE,
        Colors.PURPLE,
        Colors.CYAN
    )

    var counter = 0

    var changeCounter: () -> Unit = {
        counter++
        if (counter == colors.size - 1) {
            changeCounter = {
                counter--
                if (counter == 0) {
                    changeCounter = { counter++ }
                }
            }
        }
    }

    return { word ->
        val coloredWord = word.colorize(colors[counter])
        changeCounter()
        coloredWord
    }
}