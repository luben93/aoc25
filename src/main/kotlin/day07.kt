package com.postnord.mtc.receiptlist

fun main() {
    println(day07(Reader.getResource("/day07.txt")).also { println(it) } == 21)
    println(day07(Reader.getResource("/day07-full.txt")).also { println(it) } < 1699)
    println(day07p2(Reader.getResource("/day07.txt")).also { println(it) } == 40L)
    println(day07p2(Reader.getResource("/day07-full.txt")))
}
fun day07(string: String): Int {
    var counter = 0
    val rows = string.lines().drop(1).toMutableList()
    fun splitOrKeep(line: String, index: Int): String {
        val char = line[index]
        return when (char) {
            '|' -> line.replaceRange(index, index + 1, "|")
            '^' -> {
                counter++
                line.replaceRange(index - 1, index + 2, "|^|")
            }

            else -> line.replaceRange(index, index + 1, "|")
        }
    }
    val start = string.indexOf("S")
    rows[0] = splitOrKeep(rows[0], start)
    for (i in rows.indices) {
        if (i == rows.size - 1) break
        var nextRow = rows[i + 1]
        for (column in rows[i].indices) {
            if (rows[i][column] == '|') {
                nextRow = splitOrKeep(nextRow, column)
            }
        }
        print("$counter \t")
        println(nextRow)
        rows[i + 1] = nextRow
    }
    return counter
}

//fun day07p2(string: String): Int {
//    val rows = string.lines()
//    return recurse(rows.first().replace("S","|"), rows) + 1
//}

fun day07p2(string: String): Long {
    val lines = string.lines()
    val width = lines.first().length
    val startCol = lines.first().indexOf('S')
    require(startCol >= 0) { "No start 'S' found in first row" }

//    val initial = LongArray(width).apply { this[startCol] = 1L }
//    initial[startCol] = 1L

    val result = lines.drop(1).runningFold(LongArray(width).apply { this[startCol] = 1L }) { counts, row ->
        val next = LongArray(width)
        row.forEachIndexed { index, ch ->
            val ways = counts[index]
            if (ways == 0L) return@forEachIndexed
            when (ch) {
                '^' -> {
                    next[index + 1] += ways
                    next[index - 1] += ways
                }
                else -> next[index] += ways
            }
        }
        next
    }

    return result.last().sum()
}

fun day07p2old(string: String): Long {
    val lines = string.lines()
//    if (lines.isEmpty()) return 0L

    val width = lines.first().length
    val startCol = lines.first().indexOf('S')
    require(startCol >= 0) { "No start 'S' found in first row" }

    var counts = LongArray(width)
    counts[startCol] = 1L

    for (r in 1 until lines.size) {
        val row = lines[r]
        val next = LongArray(width)

        for (c in 0 until width) {
            val ways = counts[c]
            if (ways == 0L) continue

            when (row[c]) {
                '^' -> {
                    if (c - 1 >= 0) next[c - 1] += ways
                    if (c + 1 < width) next[c + 1] += ways
                }
                else -> next[c] += ways
            }
        }

        counts = next
    }

    return counts.sum()
}

fun recurse(current: String, rows: List<String>) : Int{
    val newLines = rows.drop(1)
    if( newLines.isEmpty()) return 0
    var nextLine = newLines.first()
    for( index in rows.first().indices) {
        val char = current[index]
        if (char == '|') {
            if (nextLine[index] == '^') {
                val leftBranch = nextLine.replaceRange(index - 1, index + 1, "|^")
                val rightBranch = nextLine.replaceRange(index, index + 1, "^|")
                return recurse(leftBranch, newLines) + recurse(rightBranch , newLines) + 1 //todo cannot return here we are just looping and never counting every column
           }
           nextLine = nextLine.replaceRange(index, index + 1, "|")
        }
    }
    return recurse(nextLine,newLines)
}
