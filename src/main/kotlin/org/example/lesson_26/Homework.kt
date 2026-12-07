package org.example.lesson_26

// Задание 1. Функция высшего порядка.
//Создайте функцию timeTracker, которая принимает другую функцию в качестве аргумента и измеряет время её выполнения.
//Функция timeTracker должна возвращать затраченное время в миллисекундах.
//Для измерения времени используйте System.currentTimeMillis() до и после выполнения переданной функции.

fun timeTracker(action: () -> Unit): Long {
    val start = System.currentTimeMillis()
    action()
    return System.currentTimeMillis() - start
}

// Классы для выполнения заданий

class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
}

// Задание 2: Использование apply для инициализации объекта Employee
// Создайте объект Employee и используйте apply для инициализации его полей email и department.

val employee = Employee("Ivan", 14, "Bomzh").apply {
    email = "ivan@mail.ru"
    department = "Bomzhi"
}

// Задание 3: Использование also для логирования
//
//Создайте функцию, принимающую объект Person и выводящую информацию об объекте в консоль в красивом,
// отформатированном виде. Используй with для создания контекста Person и возможности использовать
// поля объекта напрямую без обращения к переменной.

fun printPerson(person: Person) {
    with(person) {
        println("""
            Name: $name
            Age: $age
            email: $email
        """.trimIndent())
    }
}

val person = Person("Ivan", 22).also {
    it.email = "ivan@mail.ru"
    printPerson(it)
}

// Использование with для преобразование Person в Employee
//
// Создайте объект класса Person. Используйте функцию with, чтобы создать из этого объекта Employee,
// указав дополнительно должность. Возвращаемым значением должен быть новый объект Employee.

val person1 = Person("Ivan", 22)

val employee1 = with(person) {
    Employee(
        name = name,
        age = age,
        position = "Bezrabotnyi"
    )
}

// Задание 5: Использование run для преобразования и инициализации Employee
//
// Перепиши предыдущую задачу на использование run вместо with.

val person2 = Person("Neivan", 23)

val employee2 = person.run {
    Employee(
        name = name,
        age = age,
        position = "Boss"
    ).apply {
        email = this@run.email
        department = "Boss"
    }
}

// Задание 6. let безопасное преобразование Person в Employee

fun Person?.toEmployee(position: String): Employee? {
    return this?.let {
        Employee(
            name = it.name,
            age = it.age,
            position = position
        ).apply {
            email = it.email
        }
    }
}