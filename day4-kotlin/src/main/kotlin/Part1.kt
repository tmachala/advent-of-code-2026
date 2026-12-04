fun runPart1(input: List<String>) {
    var instructions = 0

    // For each barcode in the input file
    for (barcode in input) {
        // Try every possible sequence of instructions starting by the shortest until we find one
        // that satisfies the pattern
        for (word in words(barcode.length)) {
            if (matchesBarcode(word, barcode)) {
                instructions += word.length
                break
            }
        }
    }

    println("Part 1: $instructions instructions")
}

fun words(maxLen: Int): Sequence<String> = sequence {
    if (maxLen <= 0) return@sequence

    for (char in alphabet) {
        yield(char.toString())
    }

    for (prefix in words(maxLen - 1)) {
        for (char in alphabet) {
            yield(prefix + char)
        }
    }
}

fun matchesBarcode(instructions: String, desiredBarcode: String): Boolean {
    val repeatedInstructions = instructions
        .repeat((desiredBarcode.length + instructions.length - 1) / instructions.length)
        .take(desiredBarcode.length)

    for ((inst, desired) in repeatedInstructions.zip(desiredBarcode)) {
        // '?' is a wildcard that matches any character
        if (desired == '?') continue

        if (inst != desired) return false
    }

    return true
}