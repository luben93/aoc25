package com.postnord.mtc.receiptlist

fun main() {

    println(day05(Reader.getResource("/day05.txt")).also { println(it) } == 3)
    println(day05(Reader.getResource("/day05-full.txt")))
    println(day05p2(Reader.getResource("/day05.txt")).also { println(it) } == 14)
    println(day05p2(Reader.getResource("/day05-full.txt")))
}

fun day05(data: String): Int {
    val split = data.split("\n\n")
    val ranges = split.first().lines().map { val r = it.split("-")
    r.first().toLong()..r.last().toLong()}
    return split.last().lines().count { ranges.any { r -> r.contains(it.toLong()) } }

}

fun day05p2(data: String): Int {
    val split = data.split("\n\n")
    val ranges = split.first().lines().map { val r = it.split("-")
        r.first().toLong()..r.last().toLong()}.sortedBy { it.first }


    val (mutable,last) = ranges.fold(mutableListOf<LongRange>() to LongRange.EMPTY ) { (acc, current), next ->
        //does next overlap
        if(current.overlaps(next)){
            acc to (current.first ..next.last)
        } else {
            acc.add(current)
      acc to next
        }
    }

    mutable.add(last)

    mutable.forEach { println(it) }
    return mutable.sumOf { it.count() }

}

fun LongRange.endCollieds(other: LongRange): Boolean {
    return this.last <= other.first
}

fun LongRange.overlaps(other: LongRange): Boolean {
    return this.first <= other.last && other.first <= this.last
}