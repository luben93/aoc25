package com.postnord.mtc.receiptlist


fun main() {

    println(day02(Reader.getResource("/day02.txt"))  .also { println(it)} == 1227775554L)
    println(day02(Reader.getResource("/day02-full.txt") ))
    println(day02p2(Reader.getResource("/day02.txt")).also { println(it)} == 4174379265L)
    println(day02p2(Reader.getResource("/day02-full.txt") ))
}

fun day02(file: String): Long  {
    return file.splitToSequence(",").map {
        val range = it.split("-")
//        range.first() to range.last()
        range.first().toLong() until range.last().toLong() + 1
    }.map {range ->
        val matches = range.map{it.toString()}
            .filter { it.length % 2 == 0 }
            .filter {
                val half = it.length/2
                val first = it.subSequence(0, half)
                val second = it.subSequence(half, it.length)
                first == second
            }
//        println(matches)
        matches.sumOf { it.toLong() }
    }.sum()

}


fun day02p2(file: String): Long  {
    val regex = Regex("^(\\d+)\\1+\$")
    return file.splitToSequence(",").map {
        val range = it.split("-")
        range.first().toLong() until range.last().toLong() + 1
    }.map {range ->
        val matches = range.map{it.toString()}
            .filter { regex.matches(it) }
        matches.sumOf { it.toLong() }
    }.sum()

}
