package com.github.fstaudt.aoc2026.day01

import com.github.fstaudt.aoc.shared.Day
import com.github.fstaudt.aoc.shared.Input.readInputLines

fun main() {
    Day01().run()
}

class Day01(fileName: String = "day_01.txt") : Day {
    override val input: List<String> = readInputLines(fileName)
    private val sortedIds = input.groupBy{ it }.values.sortedBy { it.size }.map { it.first().toLong() }

    override fun part1() = sortedIds.takeLast(3).fold(1L) { product, id -> product * id }
    override fun part2() = sortedIds.take(3).fold(1L) { product, id -> product * id }
}