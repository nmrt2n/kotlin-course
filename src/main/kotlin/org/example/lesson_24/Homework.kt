package org.example.lesson_24

//Создай функцию, которая принимает список чисел и возвращает среднее арифметическое всех чётных чисел этого списка.
//С помощью require проверь, что список не пустой.
//
//Создай аналогичную анонимную функцию.
//Создай аналогичное лямбда выражение с указанием типа.
//Создай лямбда выражение без указания типа.
//Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных (в том числе пустого).

fun avgEven(numbers: List<Int>): Double {
    require(numbers.isNotEmpty())
    return numbers.filter { it % 2 == 0 }.average()

}

fun main1() {
    val avgEven1 = fun(numbers: List<Int>): Double {
        require(numbers.isNotEmpty())
        return numbers.filter { it % 2 == 0 }
            .average()
    }

    val avgEven11: (List<Int>) -> Double = { it ->
        require(list.isNotEmpty())
        list.filter { it % 2 == 0}
            .average()
    }

    val avgEven111 = { numbers: List<Int> ->
        require(numbers.isNotEmpty())
        numbers.filter { it % 2 == 0 }
            .average()
    }

    println(avgEven111(listOf(1, 2, 6, 8)))
    println(avgEven111(listOf(1, 3, 5, 7)))
    println(avgEven111(listOf()))
}

//Создай функцию, которая принимает большое число и возвращает сумму цифр этого числа.
//Сделай проверку, что входящее число больше нуля. Подсказка: для парсинга символа в число можно использовать функцию digitToInt()
//
//Создай аналогичную анонимную функцию.
//Создай аналогичное лямбда выражение с указанием типа.
//Создай лямбда выражение без указания типа.
//Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.


fun sumOfDigit(bigDigit: Long): Int {
    require(bigDigit > 0)
    return "$bigDigit".sumOf { it.digitToInt() }
}


fun main2() {
    val bigDigit1 = fun(bigDigit: Long): Int {
        require(bigDigit > 0)
        return "$bigDigit".sumOf { it.digitToInt() }
    }

    val bigDigit11: (Long) -> Int = { number ->
        require(bigDigit > 0)
        "$bigDigit".sumOf { it.digitToInt() }
    }

    val bigDigit111 = { bigDigit: Long ->
        require(bigDigit > 0)
        "$bigDigit".sumOf { it.digitToInt() }
    }

    println(bigDigit111(44444444444L))
    println(bigDigit111(2L))
    println(bigDigit111(0))

}

//Создай функцию-расширение списка чисел, которая будет возвращать множество дубликатов чисел
//(встречающихся в списке более одного раза).
//
//Создай аналогичную анонимную функцию.
//Создай аналогичное лямбда выражение с указанием типа.
//Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.

fun List<Int>.duplicate(): Set<Int> {
    return this
        .groupingBy { it }
        .eachCount()
        .filter { it.value > 1}
        .keys
}

fun main3() {
    val duplicate1 = fun List<Int>.(): Set<Int> {
        return this
            .groupingBy { it }
            .eachCount()
            .filter { it.value > 1 }
            .keys
    }

    val duplicate2: List<Int>.() -> Set<Int> = {
        this
            .groupingBy { it }
            .eachCount()
            .filter { it.value > 1}
            .keys
    }

    val duplicate3: List<Int>.() -> Set<Int> = {
        this
            .groupingBy { it }
            .eachCount()
            .filter { it.value > 1 }
            .keys
    }

    println(duplicate3(listOf(1, 1, 2, 3, 3, 4, 5, 7, 7)))
}

