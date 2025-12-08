package com.postnord.mtc.receiptlist

fun main() {

    println(day03(Reader.getResource("/day03.txt")).also { println(it) } == 357)
    println(day03(Reader.getResource("/day03-full.txt")))
    println(day03p2(Reader.getResource("/day03.txt")).also { println(it) } == 3121910778619L)
    println(day03p2(Reader.getResource("/day03-full.txt")))
}

fun day03(file: String): Int {
    return file.lines().sumOf { line ->
//        val bank = line.map { it.digitToInt() }
        val max = line.dropLast(1).max()
        val remaining = line.substringAfter(max)

        "$max${remaining.max()}".toInt()
    }
}


fun day03p2(file: String): Long {
    return file.lines().sumOf { line ->
        var remaining = line
        val result = StringBuilder(12)
//        (1 until 12).reversed().fold("" to "") { (acc, remaining), it ->
//            val nextBiggest = remaining.dropLast(it).max()
//            acc+nextBiggest to remaining.substringAfter(nextBiggest)
//        }.first.toLong()
        for (i in 0 until 12){
            val nextBiggest = remaining.dropLast(11-i).max()
            result.append(nextBiggest)
            remaining = remaining.substringAfter(nextBiggest)
        }

        result.toString().toLong()
    }
}
