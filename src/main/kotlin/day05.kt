package com.postnord.mtc.receiptlist

fun main() {

    println(day05(Reader.getResource("/day05.txt")).also { println(it) } == 3)
    println(day05(Reader.getResource("/day05-full.txt")))
    println(day05p2(Reader.getResource("/day05.txt")).also { println(it) } == 14L)
    println(day05p2(Reader.getResource("/day05-full.txt")).also { println(it) } > 332782149251747)
}

fun day05(data: String): Int {
    val split = data.split("\n\n")
    val ranges = split.first().lines().map { val r = it.split("-")
    r.first().toLong()..r.last().toLong()}
    return split.last().lines().count { ranges.any { r -> r.contains(it.toLong()) } }

}

fun day05p2(data: String): Long {
    val split = data.split("\n\n")
    val ranges = split.first().lines().map { val r = it.split("-")
        r.first().toLong()..r.last().toLong()}.sortedBy { it.first }

    val acc = mutableListOf<LongRange>()
    val last = ranges.fold( LongRange.EMPTY ) { current, next ->
        if(current.endCollieds(next)){
            current.first ..maxOf(current.last,next.last)
        } else {
            acc.add(current)
            next
        }
    }

    acc.add(last)

    acc.forEach { println(it) }
    return acc.sumOf { it.countLong() }

}

fun LongRange.countLong() : Long {
    return this.last - this.first + 1
}

fun LongRange.endCollieds(other: LongRange): Boolean {
    return this.last + 1 >= other.first
}
