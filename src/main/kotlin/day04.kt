package com.postnord.mtc.receiptlist

import kotlin.text.substring


fun main() {

    println(day04(Reader.getResource("/day04.txt")).also { println(it) } == 13)
    println(day04(Reader.getResource("/day04-full.txt")))
    println(day04p2(Reader.getResource("/day04.txt")).also { println(it) } == 43)
//    println(day03p2(Reader.getResource("/day03-full.txt")))
}

fun day04(data: String): Int {
    val rows = data.lines()
    val columnLength = rows.first().length
    val neighbours: (y:Int, x:Int) -> Int = { y, x ->
        val lowX = if (x-1 < 0) 0 else x-1
        val highX = if (x+1 >= columnLength) columnLength -1 else x+1
        val xRange = lowX..highX

        val area = when (y) {
            0 -> rows[y+1].substring(xRange)
            rows.size - 1 -> rows[y-1].substring(xRange)
            else -> rows[y-1].substring(xRange) + rows[y+1].substring(xRange)
        } + rows[y].substring(xRange)
//        rows[lowY].substring(xRange))
        area.count{it == '@'}
    }
    var count = 0
    for (y in 0 until rows.size) {
        for (x in 0 until columnLength) {
            if(rows[y][x] == '@' && neighbours(y, x) < 5) {
                count++
            }
        }
    }
    return count
}



fun day04p2(data: String): Int {
    val rows = data.lines().map { it.toMutableList() }
    val columnLength = rows.first().size
    val neighbours: (y:Int, x:Int) -> Int = { y, x ->
        val lowX = if (x-1 < 0) 0 else x-1
        val highX = if (x+1 >= columnLength) columnLength -1 else x+1
        val xRange = lowX..highX

        val area = when (y) {
            0 -> rows[y+1].joinToString().substring(xRange)
            rows.size - 1 -> rows[y-1].joinToString().substring(xRange)
            else -> rows[y-1].joinToString().substring(xRange) + rows[y+1].joinToString().substring(xRange)
        } + rows[y].joinToString().substring(xRange)
        area.count{it == '@'} - 1
    }
//    var count = 0
    for (y in 0 until rows.size) {
        for (x in 0 until columnLength) {
            if(rows[y][x] == '@' && neighbours(y, x) < 4) {
//                count++
                rows[y][x] = '#'
            }
        }
    }
    rows.forEach { println(it) }
    return rows.flatten().count{ it == '#'}
}



