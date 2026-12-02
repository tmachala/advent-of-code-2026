import java.io.File

fun main() {
    val program = File("input.txt").readText().trimEnd()

    println("Part 1: Distance travelled: ${runPart1(program)}")
    println("Part 2: Distance travelled: ${runPart2(program)}")
}