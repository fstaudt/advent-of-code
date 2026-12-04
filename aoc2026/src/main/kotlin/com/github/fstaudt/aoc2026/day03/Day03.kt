package com.github.fstaudt.aoc2026.day03

import com.github.fstaudt.aoc.shared.Day
import com.github.fstaudt.aoc.shared.Input.readInputLines
import com.github.fstaudt.aoc.shared.Matrix
import com.github.fstaudt.aoc.shared.MatrixExtensions.entry
import kotlin.math.min

fun main() {
    Day03().run()
}

class Day03(fileName: String = "day_03.txt") : Day {
    override val input: List<String> = readInputLines(fileName)
    val grid: Matrix<Position> = input.map { line -> line.map { Position(it) }}

    override fun part1(): Long {
        var count = 0L
        grid.forEachIndexed { i, line ->
            line.forEachIndexed { j, position ->
                if (position.isTree()) {
                    for (edge in 1..<min(grid.size - i, line.size - j)) {
                        if (grid.entry(i,j+edge).isTree()
                            && grid.entry(i+edge,j+edge).isTree()
                            && grid.entry(i+edge,j).isTree()) {
                            count++
                        }
                    }
                }
            }
        }
        return count
    }

    override fun part2(): Long {
        var count = 0L
        grid.forEachIndexed { i, line ->
            line.forEachIndexed { j, position ->
                if (position.isTree()) {
                    for (edge in 1..grid.size) {
                        for (rotation in 0..<edge) {
                            if (grid.entry(i + rotation, j + edge - rotation).isTree()
                                && grid.entry(i + edge, j + edge - 2 * rotation).isTree()
                                && grid.entry(i + edge - rotation, j - rotation).isTree()) {
                                count++
                            }
                        }
                    }
                }
            }
        }
        return count
    }

    fun Position?.isTree() = this?.isTree() ?: false
    data class Position(private val char: Char) {
        fun isTree() = char == '#'
    }
}