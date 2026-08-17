package link.joaomagfreitas.compass.model

enum class Direction {
    North, South, East, West;

    fun letter() = when (this) {
        North -> "N"
        South -> "S"
        East -> "E"
        West -> "W"
    }
}