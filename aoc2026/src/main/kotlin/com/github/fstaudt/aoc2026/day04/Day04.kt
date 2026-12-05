package com.github.fstaudt.aoc2026.day04

import com.github.fstaudt.aoc.shared.Day
import com.github.fstaudt.aoc.shared.Input.readInputLines
import com.github.fstaudt.aoc.shared.MatrixExtensions.flip

fun main() {
    Day04().run()
}

class Day04(fileName: String = "day_04.txt") : Day {
    override val input: List<String> = readInputLines(fileName)
    private val barcodes = input.map { line -> line.map { it }}

    override fun part1() = barcodes.sumOf { it.toShortestSequenceSize() }

    override fun part2() = barcodes.flatten().toShortestSequenceSize()

    private fun List<Char>.toShortestSequenceSize(): Long {
        return (1..size).first { size ->
            chunked(size).flip('?').all { it.filter { it != '?' }.distinct().size <= 1 }
        }.toLong()
    }
}