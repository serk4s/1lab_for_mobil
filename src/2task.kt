fun main() {
    var count = 0
    var sum = 0.0

    while (true) {
        print("Введите число (0 для выхода): ")
        val number = readln().toDouble()
        if (number == 0.0) break

        count++
        sum += number
    }

    val average = if (count > 0) sum / count else 0.0
    println("Количество чисел: $count")
    println("Сумма: $sum")
    println("Среднее арифметическое: $average")
}