fun main() {
    val array = intArrayOf(1, 3, 2, 5, 4, 6)

    // Элементы больше соседних
    println("Элементы больше соседних:")
    for (i in 1 until array.size - 1) {
        if (array[i] > array[i - 1] && array[i] > array[i + 1]) {
            print("${array[i]} ")
        }
    }
    println()

    // Произведение, min, max
    var productFor = 1
    for (num in array) productFor *= num
    println("Произведение (for): $productFor")

    var productWhile = 1
    var index = 0
    while (index < array.size) {
        productWhile *= array[index]
        index++
    }
    println("Произведение (while): $productWhile")

    var productForEach = 1
    array.forEach { productForEach *= it }
    println("Произведение (forEach): $productForEach")

    val productReduce = array.reduce { acc, num -> acc * num }
    println("Произведение (reduce): $productReduce")

    println("Min: ${array.min()}, Max: ${array.max()}")
}