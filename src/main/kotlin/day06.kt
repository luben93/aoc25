package com.postnord.mtc.receiptlist

fun main() {

//    println(day06(Reader.getResource("/day06.txt")).also { println(it) } == 4277556L)
    println(day06(Reader.getResource("/day06-full.txt")).also { println(it) } > 2079722650)
//    println(day06p2(Reader.getResource("/day06.txt")).also { println(it) } == 3263827L)
    println(day06p2(Reader.getResource("/day06-full.txt")))
}

fun day06p2(string: String): Long {
    val lines =  string.lines()
    val first = lines.component1()
    val second = lines.component2()
    val third = lines.component3()
    val fourth = lines.component4()
    val operator = lines.last() //component5()
//    val isTimes = string.lines().last().replace(" ","").map { it == '*' }
    var count = 0L
    val components = mutableListOf<Long>()
    val size = listOf(first.length,second.length,third.length).max() -1
    for (i in size downTo -1){
        val one = "${first.getOrElse(i,{' '})}${second.getOrElse(i,{' '})}${third.getOrElse(i, { ' ' })}${fourth.getOrElse(i,{' '})}".trim().takeIf { it.isNotEmpty() }?.toLong()
        if(one != null){
            components.add(one)
        } else {
            count += if (operator[i+1] == '*') {
                components.reduce { acc, l -> acc * l }
            } else {
                components.sum()
            }
            components.clear()
        }
    }
    return count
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