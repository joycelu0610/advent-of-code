package com.jpmorgan.aoc

import java.io.File
import java.io.InputStream
import kotlin.sequences.forEach

fun day1(file: String) {
    var dial = 50
    var count = 0
    val inputStream: InputStream = File (file).inputStream()

    inputStream.reader().useLines { lines -> lines.forEach {
        when (it[0]) {
            'L' -> {
                if (dial == 0) {
                    count--
                }
                dial -= it.substring(1).toInt()
                while (dial < 0) {
                    dial += 100
                    count += 1
                }
                if (dial == 0) {
                    count++
                }

            }
            'R' -> {
                dial += it.substring(1).toInt()
                while (dial > 99) {
                    dial -= 100
                    count += 1
                }
            }

        }
    }}
    println(count)
}
