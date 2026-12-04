import java.io.File

val alphabet = "roygbv".toCharArray()

fun main() {
    val input = File("input.txt").readLines()

    runPart1(input)
    runPart2(input.joinToString(""))
}
