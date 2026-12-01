import java.io.File

fun main() {
    val packageIds = File("input.txt").readLines().map { it.toInt() }
    val countById = packageIds.groupingBy { it }.eachCount()

    val mostCommon = countById.entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key }

    val leastCommon = countById.entries
        .sortedBy { it.value }
        .take(3)
        .map { it.key }

    println("Part 1: Product of the 3 most common ids: ${product(mostCommon)}")
    println("Part 2: Product of the 3 least common ids: ${product(leastCommon)}")
}

fun product(numbers: List<Int>) : Long {
    return numbers.fold(1L) { r, n -> r * n }
}
