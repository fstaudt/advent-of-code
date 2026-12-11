package com.github.fstaudt.aoc2026.day09

import com.github.fstaudt.aoc.shared.Day
import com.github.fstaudt.aoc.shared.Input.readInputLines
import com.github.fstaudt.aoc.shared.Matrix
import com.github.fstaudt.aoc.shared.MatrixExtensions.entry
import com.github.fstaudt.aoc.shared.MatrixExtensions.print
import com.github.fstaudt.aoc2026.day09.Day09.Trace.Companion.validTraces
import com.github.fstaudt.aoc2026.day09.Day09.Trace.DAMAGED
import com.github.fstaudt.aoc2026.day09.Day09.Trace.DOWN_LEFT
import com.github.fstaudt.aoc2026.day09.Day09.Trace.DOWN_RIGHT
import com.github.fstaudt.aoc2026.day09.Day09.Trace.HORIZONTAL
import com.github.fstaudt.aoc2026.day09.Day09.Trace.OBSTRUCTION
import com.github.fstaudt.aoc2026.day09.Day09.Trace.UP_LEFT
import com.github.fstaudt.aoc2026.day09.Day09.Trace.UP_RIGHT
import com.github.fstaudt.aoc2026.day09.Day09.Trace.VERTICAL

fun main() {
    Day09().run()
}

class Day09(fileName: String = "day_09.txt") : Day {
    override val input: List<String> = readInputLines(fileName)

    override fun part1(): Long {
        val mainboard: Matrix<Tile> = input.map { it.map { Tile(Trace.from(it)) }}
        var previousPrintTime = 0L
        var printTime = mainboard.printTime()
        while (printTime != previousPrintTime) {
            previousPrintTime = printTime
            mainboard.deduceTraces()
            printTime = mainboard.printTime()
        }
        mainboard.print { it.type.char }
        return printTime
    }

    override fun part2() = 0L

    private fun Matrix<Tile>.deduceTraces() {
        forEachIndexed { i, line ->
            line.forEachIndexed { j, tile ->
                if (tile.type == DAMAGED) {
                    val options = validTraces().filter { isValidFor(it, i, j) }
                    if (options.size == 1) {
                        tile.type = options[0]
                    }
                }
            }
        }
    }
    private fun Matrix<Tile>.printTime() = flatMapIndexed { i, line ->
        line.mapIndexed { j, tile ->
            tile.type.microseconds * (1 + i + 1000 * j)
        }
    }.sumOf { it }
    fun Matrix<Tile>.isValidFor(trace: Trace, i: Int, j: Int): Boolean {
        return when(trace) {
            VERTICAL -> entry(i-1, j).down() && entry(i+1, j).up()
            HORIZONTAL -> entry(i, j-1).right() && entry(i, j+1).left()
            DOWN_RIGHT -> entry(i+1, j).up() && entry(i, j+1).left()
            DOWN_LEFT -> entry(i+1, j).up() && entry(i, j-1).right()
            UP_RIGHT -> entry(i-1, j).down() && entry(i, j+1).left()
            UP_LEFT -> entry(i-1, j).down() && entry(i, j-1).right()
            DAMAGED -> false
            OBSTRUCTION -> false
        }
    }
    private fun Tile?.down() = this?.type?.down ?: false
    private fun Tile?.up() = this?.type?.up ?: false
    private fun Tile?.left() = this?.type?.left ?: false
    private fun Tile?.right() = this?.type?.right ?: false

    data class Tile(var type: Trace)
    enum class Trace(val char: Char, val microseconds: Long,
        val up: Boolean, val down: Boolean, val left: Boolean, val right: Boolean) {
        OBSTRUCTION('#', 0, false, false, false, false),
        DAMAGED('.', 0, true, true, true, true),
        VERTICAL('|', 2, true, true, false, false),
        HORIZONTAL('-', 3, false, false, true, true),
        DOWN_RIGHT('F', 5, false, true, false, true),
        DOWN_LEFT('7', 7, false, true, true, false),
        UP_RIGHT('L', 11, true, false, false, true),
        UP_LEFT('J', 13, true, false, true, false);
        companion object {
            fun validTraces() = listOf(VERTICAL, HORIZONTAL, DOWN_RIGHT, DOWN_LEFT, UP_RIGHT, UP_LEFT)
            fun from(char: Char): Trace {
                return entries.first { it.char == char }
            }
        }
    }
}