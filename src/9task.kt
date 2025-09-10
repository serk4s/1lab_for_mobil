open class Vehicle(
    open val speed: Double = 0.0,
    open val name: String = "Транспорт"
) {
    open fun start() {
        println("$name начал движение со скоростью $speed км/ч")
    }

    open fun stop() {
        println("$name остановился")
    }
}

class Boat(override val speed: Double, override val name: String) : Vehicle() {
    override fun start() {
        println("$name поплыл со скоростью $speed узлов")
    }

    override fun stop() {
        println("$name пришвартовался")
    }
}

class Plane(override val speed: Double, override val name: String) : Vehicle() {
    override fun start() {
        println("$name взлетел со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name приземлился")
    }
}

class Tank(override val speed: Double, override val name: String) : Vehicle() {
    override fun start() {
        println("$name поехал со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановился")
    }
}

fun main() {
    val vehicles = listOf(
        Boat(20.0, "Катер"),
        Plane(800.0, "Боинг"),
        Tank(60.0, "Т-90")
    )

    vehicles.forEach {
        it.start()
        it.stop()
        println()
    }
}