import kotlin.collections.indices

fun runPart2(map: Array<BooleanArray>) {
    var squareCount = 0

    for ((tree1, tree2) in findEveryTwoTrees(map)) {
        val deltaX = tree2.x - tree1.x
        val deltaY = tree2.y - tree1.y

        // Prevents counting the same square multiple times.
        // PERF: Could be embedded in `findEveryTwoTrees`
        if (deltaX <= 0 || deltaY < 0) continue

        // Rotating the delta by 90° gives (-dy, dx). This preserves the length and makes it
        // perpendicular, so adding it to tree1 and 2 gives tree 3 and 4.
        val tree3 = Tree(tree2.x - deltaY, tree2.y + deltaX)
        val tree4 = Tree(tree1.x - deltaY, tree1.y + deltaX)

        // We still need to check that trees 3 and 4 exist to make a square
        if (hasTree(map, tree3) && hasTree(map, tree4)) {
            squareCount++
        }
    }

    println("Part 2: $squareCount squares")
}

private fun hasTree(map: Array<BooleanArray>, tree: Tree): Boolean {
    val row = map.getOrNull(tree.y) ?: return false
    return row.getOrNull(tree.x) ?: false
}

private fun findEveryTwoTrees(
    map: Array<BooleanArray>
): Sequence<Pair<Tree, Tree>> = sequence {
    for (tree1Y in map.indices) {
        for (tree1X in map[tree1Y].indices) {
            val tree1 = Tree(tree1X, tree1Y)
            // Tree found --> find a pair
            if (map[tree1Y][tree1X]) {
                for (tree2Y in map.indices) {
                    for (tree2X in map[tree2Y].indices) {
                        if (tree1X == tree2X && tree1Y == tree2Y) continue

                        if (map[tree2Y][tree2X]) {
                            val tree2 = Tree(tree2X, tree2Y)
                            yield(tree1 to tree2)
                        }
                    }
                }
            }
        }
    }
}

private data class Tree(val x: Int, val y: Int)