fun main() {
    print("Введите целое положительное число: ")
    val input = readln()

    // Способ 1: через преобразование в число
    val number = input.toInt()
    val lastDigit = number % 10
    var firstDigit = number
    while (firstDigit >= 10) {
        firstDigit /= 10
    }
    println("Способ 1: Сумма = ${firstDigit + lastDigit}")

    // Способ 2: через символы строки
    val sum = input.first().digitToInt() + input.last().digitToInt()
    println("Способ 2: Сумма = $sum")
}