private val waypoints = "roygbv"

private fun getDistance(position: Char, instruction: Char): Int {
    val sourceIndex = waypoints.indexOf(position)
    val targetIndex = waypoints.indexOf(instruction)

    return (targetIndex - sourceIndex - 1).mod(waypoints.length) + 1
}

private data class Move(
    val instruction: Char,
    val distance: Int
)

fun runPart2(program: String): Int {
    // How many of each instruction do we have left
    val availableInstructions = program
        .groupingBy { it }
        .eachCount()
        .toMutableMap()

    // The robot's current position and total distance
    var position = waypoints.first()
    var distance = 0

    while (availableInstructions.isNotEmpty()) {
        // For each available instruction, find the one that will take us the farthest
        val bestMove = availableInstructions
            .map { (inst, _) -> Move(inst, getDistance(position, inst)) }
            .maxBy { it.distance }

        // Consume the instruction (decrement availability or remove if 0)
        availableInstructions.computeIfPresent(bestMove.instruction) { _, count ->
            if (count > 1) count - 1 else null
        }

        position = bestMove.instruction
        distance += bestMove.distance
    }

    return distance
}