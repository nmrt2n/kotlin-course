package org.example.lesson_23

//Воспроизвести фрагменты кода, которые могут привести
//к возникновению исключений:
//
//NullPointerException
//IndexOutOfBoundsException
//ClassCastException
//IllegalArgumentException
//NumberFormatException
//IllegalStateException
//OutOfMemoryError
//StackOverflowError


//Задание 9. Оберни все вызовы из предыдущего задания
//в блок try-catch и создай для каждого типа ошибки свой catch блок
//
//Задание 10. Напиши функцию, которая принимает nullable
//aргумент типа Any и в блоке try/catch выполни набор действий
//с этим аргументом которые могут потенциально
//вызвать одно из исключений в этом же порядке:
//
//NullPointerException
//IndexOutOfBoundsException
//ClassCastException
//IllegalArgumentException
//NumberFormatException
//IllegalStateException

//В блоке catch перехватывай исключение
//с общим типом Throwable а внутри через when определи
//тип исключения и выведи сообщение с названием исключения.
//Сразу после when выброси перехваченное исключение через throw,
//чтобы прекратить работу программы.
//Если аргумент функции не вызвал исключение,
//то выведи текст, сообщающий что переданный аргумент
//фантастически хорош!
//
//Задание 11. Создай свой тип исключения в отдельном файле,
//наследуемый от AssertionError и принимающий текст.
//Выброси это исключение в main
//
//Задание 12. Создай свой тип исключения в отдельном файле,
//наследуемый от RuntimeException и принимающий
//IndexOutOfBoundsException тип в качестве аргумента.
//Напиши код, который спровоцирует выброс
//IndexOutOfBoundsException,
//перехвати его с помощью try-catch
//и в блоке catch выведи сообщение в консоль
//и сделай выброс своего типа исключения.



// 1. NullPointerException
val ex1: String = null

// 2. IndexOutOfBoundsException
val ex2: List<String> = listOf("")

// 3. ClassCastException
val ex3: Int = 123
val ex31 = ex3 as String

// 4. IllegalArgumentException
val ex4: Int = 4

// 5. NumberFormatException
val ex5: String? = "Hello".toInt()

// 6. IllegalStateException
check(false)

// 7.OutOfMemoryError
val ex7 = ByteArray(Int.MAX_VALUE)

// 8. StackOverflowError
fun a(){
    a()
}

fun main(){
    // 1
    try {
        ex1!!null
    } catch (e: NullPointerException) {
        println("NullPointerException")
    }

    // 2
    try {
        ex2[1]
    } catch (e: IndexOutOfBoundsException) {
        println("IndexOutOfBoundsException")
    }

    // 3
    try {
        ex3 as String
    } catch (e: ClassCastException) {
        println("ClassCastException")
    }

    // 4
    try {
        ex4 > 5
    } catch (e: IllegalArgumentException){
        println("IllegalArgumentException")
    }

    // 5
    try {
        "".toInt()
    } catch (e: NumberFormatException) {
        println("NumberFormatException")
    }

    // 6
    try {
        check(false)
    } catch (e: IllegalStateException) {
        println("IllegalStateException")
    }

    // 7
    try {
        ex7
    } catch (e: OutOfMemoryError) {
        println("OutOfMemoryError")
    }

    // 8
    try {
        a()
    } catch (e: StackOverflowError) {
        println("StackOverflowError")
    }

}

// 10
fun checkArgument(action: Any?) {
    try {
        val list = action!! as List<*>
        println("Переданный аргумент фантастически хорош!")
    } catch (e: Throwable) {
        when (e) {
            is NullPointerException -> println("NullPointerException")
            is ClassCastException -> println("ClassCastException")
            is IndexOutOfBoundsException -> println("IndexOutOfBoundsException")
            is IllegalArgumentException -> println("IllegalArgumentException")
            is IllegalStateException -> println("IllegalStateException")
            is NumberFormatException -> println("NumberFormatException")
            is OutOfMemoryError -> println("OutOfMemoryError")
            is StackOverflowError -> println("StackOverflowError")
            else -> println("Неизвестная ошибка")
        }
        throw e
    }
}

// 11.
class MutableAssertionError(message: String): AssertionError(message)

//12.
class MutableRuntimeException(argument: IndexOutOfBoundsException): RuntimeException(argument){

fun test() {
    try {
        listOf("")[1]
    } catch (e: IndexOutOfBoundsException) {
        println("IndexOutOfBoundsException")
        throw MutableRuntimeException(e)
    }
}
