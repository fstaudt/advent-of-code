package com.github.fstaudt.aoc2026.day08

import com.github.fstaudt.aoc.shared.Day
import com.github.fstaudt.aoc.shared.Input.readInputLines

fun main() {
    Day08().run()
}

class Day08(fileName: String = "day_08.txt") : Day {
    override val input: List<String> = readInputLines(fileName)
    private val seed= input[0].removePrefix("Seed:").trim()
    private val start = input[1].removePrefix("Password start:").trim().toInt()
    private val length = input[2].removePrefix("Password length:").trim().toInt()

    override fun part1(): Long = 0L
    fun part1AsString(): String {
        var string = seed
        var step = 1
        while (string.length < start+length+1) {
            string += string.substring(step-1, 2*step-1).reversed()
            step++
        }
        return string.substring(start-1, start+length-1)
    }

    override fun part2() = 0L
    val stringSizes: MutableList<Long> = mutableListOf(seed.length.toLong())
    fun part2AsString(): String {
        val startWithOffset = start + 100000000000000L
        var step = 1
        var stringSize: Long = seed.length.toLong()
        while (stringSize <= startWithOffset + length) {
            stringSize += step
            stringSizes.add(stringSize)
            step++
        }
        return (0..<length).map { seed.myCharAt(startWithOffset + it) }.joinToString("")
    }

    fun String.myCharAt(index: Long): Char {
        if (index <= length) return toCharArray()[index.toInt()-1]
        val step = stringSizes.indexOfFirst { it >= index }
        val stringSize = stringSizes[step]
        return myCharAt(step + stringSize - index)
    }
}