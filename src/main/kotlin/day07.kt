package com.postnord.mtc.receiptlist

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.filterNot
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.fold
import kotlinx.coroutines.flow.forEach
import kotlinx.coroutines.flow.map
import kotlin.time.measureTime
import kotlin.time.measureTimedValue

suspend fun main() {
    println(day07(Reader.getResource("/day07.txt")).also { println(it) } == 21)
    println(day07(Reader.getResource("/day07-full.txt")).also { println(it) } < 1699)
    println(day07p2old(Reader.getResource("/day07.txt")).also { println(it) } == 40L)
    val lines = Reader.getResource("/day07-full.txt")

        day07p2(lines)
        day07p2(lines)
        day07p2(lines)
        day07p2(lines)
    val (fold,timeFold) = measureTimedValue {
        day07p2(lines)
    }

        day07p2old(lines)
        day07p2old(lines)
        day07p2old(lines)
        day07p2old(lines)
    val (forloop, timeFor) = measureTimedValue {
        day07p2old(lines)
    }
    println("Folded: $fold in $timeFold")
    println("ForLoop: $forloop in $timeFor")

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


suspend fun day07p2(string: String): Long {
    val lines = string.lineSequence()//.asFlow()
    val first = lines.first()
    val empty = LongArray(first.length)
    return lines
        .drop(1) //replace first with initial memoized array
        .asFlow()
        .fold(LongArray(first.length).apply { this[first.indexOf('S')] = 1L }) { counts, row ->
            row.foldIndexed(empty.copyOf()) { index, acc, char ->
                when {
                    counts[index] == 0L -> {} // no incoming particle
                    char == '^' -> { // split into 2 directions
                        acc[index + 1] += counts[index]
                        acc[index - 1] += counts[index]
                    }
                    else -> acc[index] += counts[index] // go straight down
                }
                acc
            }
        }.sum()
}

suspend fun day07p2new(string: String): Long {
    // Keep it "functional" via Flow.fold, but avoid per-row allocations.
    val lines = string.lineSequence().asFlow()
    val first = lines.first()

    val width = first.length
    val startCol = first.indexOf('S')
    require(startCol >= 0) { "No start 'S' found in first row" }

    val init = LongArray(width).also { it[startCol] = 1L } to LongArray(width)

    val end = lines
        .drop(1)
        .fold(init) { (cur,next), row ->
            // Reset next in-place (no copyOf per row)
            next.fill(0L)



            for (index in 0 until width) {
                val ways = cur[index]
                when  {
                    ways == 0L -> continue
                    row[index] == '^' -> {
                        next[index - 1] += ways
                        next[index + 1] += ways
                    }
                    else -> {
                        next[index] += ways
                    }
                }
            }

            // Swap arrays for the next iteration
            next to cur
        }

    return end.first.sum()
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
