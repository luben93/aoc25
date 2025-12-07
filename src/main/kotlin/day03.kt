package com.postnord.mtc.receiptlist

fun main() {

    println(day03(Reader.getResource("/day03.txt")).also { println(it) } == 357)
    println(day03(Reader.getResource("/day03-full.txt")))
//    println(day03p2(Reader.getResource("/day03.txt")).also { println(it) } == 2448)
//    println(day03p2(Reader.getResource("/day03-full.txt")))
}

fun day03(file: String): Int {
    return file.lines().sumOf { line ->
//        val bank = line.map { it.digitToInt() }
        val max = line.dropLast(1).max()
        val remaining = line.substringAfter(max)

        "$max${remaining.max()}".toInt()
    }
}