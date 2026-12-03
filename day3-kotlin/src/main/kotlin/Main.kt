import java.io.File

fun main() {
    val map = File("input.txt")
        .readLines()
        .map { line ->
            BooleanArray(line.length) { column -> line[column] == '#' }
        }
        .toTypedArray()

    var squareCount = 0

    for (y in map.indices) {
        for (x in map[y].indices) {
            squareCount += getSquareCount(map, x, y)
        }
    }

    println("Part 1: $squareCount squares")
}

fun getSquareCount(map : Array<BooleanArray>, upperLeftX: Int, upperLeftY: Int): Int {
    val row = map[upperLeftY]

    // No tree in that corner --> can't be a square
    if (!row[upperLeftX]) return 0

    // Find trees on the same row to the right (there may be more than one)
    val treesToTheRight = row.indices.filter { it > upperLeftX && row[it] }

    // No tree to the right --> can't be a square
    if (treesToTheRight.isEmpty()) return 0

    // With upper left and upper right trees, we now have the upper line.
    // To make a square there need to be other two trees on the correct row below.
    val rowsBelow = map.filterIndexed { index, _ -> index > upperLeftY }

    var squaresFound = 0

    for (upperRightX in treesToTheRight) {
        val rowBelow = map.getOrNull(upperLeftY + upperRightX - upperLeftX) ?: continue

        if (rowBelow[upperLeftX] && rowBelow[upperRightX]) {
            squaresFound++
        }
    }

    return squaresFound
}
