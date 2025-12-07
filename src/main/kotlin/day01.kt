package com.postnord.mtc.receiptlist

import kotlin.div
import kotlin.math.abs


//L68
//L30 pass 0
//R48 -> 0
//L5
//R60 pass0
//L55 -> 0
//L1
//L99 -> 0
//R14
//L82 pass 0


//6652 is too high
class Reader{
    companion object{
        fun getResource(path: String): String {
            return this::class.java.getResource(path).readText()
        }
    }
}

fun main() {

    println(day01("/day01.txt").also { println(it)} == 6)
    println(day01("/day01-full.txt").also{println(it > 6448)}.also { println(it)}  <  6629)
}

fun day01(file: String):Int  {
    var countZeros = 0
    val rotations = Reader.getResource(file).lines().map { when(it.first()){
        'R' -> it.drop(1).toInt()
        'L' -> it.drop(1).toInt().unaryMinus()
        else -> 0
    } }
    val finalDial = rotations.fold(50) { acc, rotation ->
        val new = (acc + rotation % 100 + 100) % 100
        val r = abs(rotation)

        val zerosHit = if (rotation > 0) {
            ((acc + r) / 100) - (acc / 100)
        } else if (rotation < 0) {
            ((100 - acc + r) / 100) - ((100 - acc) / 100)
        } else {
            0
        }

        countZeros += zerosHit

        new
    }
    return countZeros
}
