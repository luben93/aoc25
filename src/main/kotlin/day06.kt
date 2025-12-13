package com.postnord.mtc.receiptlist

fun main() {

    println(day06(Reader.getResource("/day06.txt")).also { println(it) } == 4277556L)
    println(day06(Reader.getResource("/day06-full.txt")).also { println(it) } > 2079722650)
    println(day06p2(Reader.getResource("/day06.txt")).also { println(it) } == 3263827L)
//    println(day06p2(Reader.getResource("/day06-full.txt")))
}

fun day06p2(string: String): Long {
    val lines =  string.lines()
    val first = lines.component1()
    val second = lines.component2()
    val third = lines.component3()
    val fourth = lines.component4()
    val operator = string.lines().last()
    return 0
}


fun day06(string: String): Long {
    val regex = Regex("\\W")
    val lines =  string.lines().map { it.split(regex).filterNot(String::isEmpty).map{ str -> str.toLong()} }
    val first = lines.component1()
    val second = lines.component2()
    val third = lines.component3()
    val fourth = lines.component4()
    val operator = string.lines().last().replace(" ","")
    val sums = operator.mapIndexed { index, op ->  if (op == '*') {
            first[index] * second[index] * third[index] * fourth[index]
        } else {
            first[index] + second[index] + third[index] + fourth[index]
        }
    }
    return sums.sum()
}