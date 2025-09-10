class ArrayProcessor(private val array: IntArray) {
    fun sumPositive(): Int {
        return array.filter { it > 0 }.sum()
    }

    fun product(): Int {
        return array.reduce { acc, num -> acc * num }
    }

    fun average(): Double {
        return array.average()
    }
}

fun main() {
    val processor = ArrayProcessor(intArrayOf(1, -2, 3, 4, -5))
    println("Сумма положительных: ${processor.sumPositive()}")
    println("Произведение: ${processor.product()}")
    println("Среднее арифметическое: ${processor.average()}")
}