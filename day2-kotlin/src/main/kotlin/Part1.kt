private val waypoints = sequence {
    while (true) {
        yieldAll("roygbv".asSequence())
    }
}

fun runPart1(program: String): Int {
    val iterator = waypoints.iterator()

    var distance = 0

    // Skip the initial red waypoint
    iterator.next()

    for (color in program) {
        do {
            distance++
        } while (iterator.next() != color)
    }

    return distance
}