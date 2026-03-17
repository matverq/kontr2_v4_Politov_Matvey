package pastryproject

import kotlinx.coroutines.*
import java.util.*

fun main() = runBlocking {
    val sc = Scanner(System.`in`)
    println("---Введите три вида пирожных---")
    val cakes = arrayOf( // Десятичные значения для price вводить после , от целых чисел. Например 499,99
        Cake(print("1. Название: ").run {sc.next() }, print("Тесто: ").run { sc.next() }, print("Крем: ").run {sc.next() }, print("Вес: ").run { sc.nextInt() }, print("Калории: ").run { sc.nextInt() }, print("Цена: ").run { sc.nextDouble() }),
        Cake(print("\n2. Название: ").run {sc.next() }, print("Тесто: ").run { sc.next() }, print("Крем: ").run {sc.next() }, print("Вес: ").run { sc.nextInt() }, print("Калории: ").run { sc.nextInt() }, print("Цена: ").run { sc.nextDouble() }),
        Cake(print("\n3 . Название: ").run {sc.next() }, print("Тесто: ").run { sc.next() }, print("Крем: ").run {sc.next() }, print("Вес: ").run { sc.nextInt() }, print("Калории: ").run { sc.nextInt() }, print("Цена: ").run { sc.nextDouble() })
    )
    println("Введите количество повторений: ")
    val n = sc.nextInt()
    cakes.forEach { cake ->
        cake.Info()
        launch { cake.Processing(n)}
    }
    delay(n * 400L + 1500L)
    println("Введите название: ")//Поиск по названию
    val ser = sc.next()
    cakes.find { it.name.equals(ser, ignoreCase = true) }?.let {
        println("Найдено: ${it.name}  Тесто: ${it.dough} Крем: ${it.cream} Вес: ${it.weight} Калорийность: ${it.calories} Цена: ${it.price}")
    }?: println("Обьект не найден")
}