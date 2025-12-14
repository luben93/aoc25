package com.postnord.mtc.receiptlist

fun main() {
    println(day07(Reader.getResource("/day07.txt")).also { println(it) } == 21)
    println(day07(Reader.getResource("/day07-full.txt")).also { println(it) } < 1699)
    println(day07p2(Reader.getResource("/day07.txt")).also { println(it) } == 40)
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

fun day07p2(string: String): Int {
    val rows = string.lines()
    return recurse(rows.first().replace("S","|"), rows.drop(1)) + 1
}

fun recurse(current: String, rows: List<String>) : Int{
    val newLines = rows.drop(1)
    if( newLines.isEmpty()) return 0
    for( index in rows.first().indices) {
        val char = current[index]
        val nextLine = newLines.first()
        if (char == '|') {
           return when (nextLine[index]) {
            '^' -> {
                (recurse(nextLine.replaceRange(index - 1, index + 1, "|^"), newLines) +
                        recurse(nextLine.replaceRange(index, index + 1, "^|"), newLines) + 1)
            }
           '|' -> recurse(nextLine.replaceRange(index, index + 1, "|"), newLines)
           else -> recurse(nextLine.replaceRange(index, index + 1, "|") , newLines)
        }
        }
    }
    return recurse("",rows.drop(1))
}
