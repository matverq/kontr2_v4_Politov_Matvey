package pastryproject

import kotlinx.coroutines.delay

class Cake (
    name: String, dough: String, cream: String,
    weight: Int, calories: Int,price: Double) : Pastry(name, dough, cream, weight, calories, price){
    override fun Info() {
        println("Загрузка данных для $name...")
        Thread.sleep(900)
        println("Параметры: Тесто: $dough, Крем: $cream, Калории: $calories ккал.")
    }
    override suspend fun Processing(n: Int) {
        repeat(n) { i->
            delay(500)
            println("$name: выполняется этап ${i + 1}...")
        }
        println("$name: Обработка завершена, цена за $weight грамм: $price руб.")
    }
}