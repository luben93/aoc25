package com.postnord.mtc.receiptlist

fun main() {

    println(day03(Reader.getResource("/day03.txt")).also { println(it) } == 2640)
    println(day03(Reader.getResource("/day03-full.txt")))
//    println(day03p2(Reader.getResource("/day03.txt")).also { println(it) } == 2448)
//    println(day03p2(Reader.getResource("/day03-full.txt")))
}

fun day03(file: String): Int {
    return file.lines().map { line ->
        0
    }.sum()
}