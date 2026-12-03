import java.io.File

fun main() {
    val map = File("input.txt")
        .readLines()
        .map { line ->
            BooleanArray(line.length) { column -> line[column] == '#' }
        }
        .toTypedArray()

    runPart1(map)
    runPart2(map)
}


