fun main() {
    val randomNumber = (0..10).random()
    println("Угадайте число от 0 до 10")

    while (true) {
        print("Ваш вариант: ")
        val userGuess = readln().toInt()

        when {
            userGuess > randomNumber -> println("Много")
            userGuess < randomNumber -> println("Мало")
            else -> {
                println("Угадал!")
                break
            }
        }
    }
}