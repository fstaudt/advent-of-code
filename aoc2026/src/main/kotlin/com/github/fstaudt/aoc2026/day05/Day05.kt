package com.github.fstaudt.aoc2026.day05

import com.github.fstaudt.aoc.shared.Day
import com.github.fstaudt.aoc.shared.Input.readInputLines
import com.github.fstaudt.aoc.shared.StringExtensions.splitNotEmpty
import com.github.fstaudt.aoc.shared.StringExtensions.toGroupValue
import com.github.fstaudt.aoc.shared.StringExtensions.toGroupValues

fun main() {
    Day05().run()
}

class Day05(fileName: String = "day_05.txt") : Day {
    override val input: List<String> = readInputLines(fileName)
    private val buttons = input[0].splitNotEmpty().map { it.toButton() }

    override fun part1(): Long {
        val numbers = mutableSetOf("0")
        (1..3).forEach { _ ->
            numbers.toList().forEach { number ->
                buttons.forEach { button ->
                    numbers.add(button.pressedFor(number))
                }
            }
        }
        return numbers.sumOf { it.toLong() }
    }

    override fun part2(): Long {
        val numbers = mutableSetOf("0")
        var numbersSize = 0
        while (numbersSize != numbers.size) {
            numbersSize = numbers.size
            numbers.toList().forEach { number ->
                buttons.forEach { button ->
                    button.pressedFor(number).takeIf { it.length <= 4 }?.let { numbers.add(it) }
                }
            }
        }
        return numbers.sumOf { it.toLong() }
    }

    companion object {
        private val APPEND = "^\\[([0-9]+)]$".toRegex()
        private val MULTIPLY = "^\\[\\*([0-9]+)]$".toRegex()
        private val DIVIDE = "^\\[/([0-9]+)]$".toRegex()
        private val REPLACE = "^\\[([0-9]+)->([0-9]+)]$".toRegex()
    }
    private fun interface Button {
        fun pressedFor(screen: String): String
    }
    private fun String.toButton(): Button = when {
        equals("[oct]") -> octal()
        equals("[bksp]") -> backspace()
        matches(APPEND) -> append(firstGroupValueFor(APPEND))
        matches(MULTIPLY) -> multiply(firstGroupValueFor(MULTIPLY))
        matches(DIVIDE) -> divide(firstGroupValueFor(DIVIDE))
        matches(REPLACE) -> replace(toGroupValues(REPLACE.pattern))
        else -> throw IllegalArgumentException(this)
    }
    private fun append(a: Int) = Button { screen -> "$screen$a".removePrefix("0") }
    private fun multiply(a: Int) = Button { screen -> "${ screen.toLong() * a }" }
    private fun divide(a: Int) = Button { screen -> "${screen.toLong() / a}" }
    private fun replace(ab: List<String>) = Button { screen -> screen.replace(ab[1], ab[2]) }
    private fun octal() = Button { screen -> screen.toLong().toOctal().toString() }
    private fun backspace() = Button { screen -> screen.dropLast(1).takeIf { it.isNotEmpty() } ?: "0" }
    private fun Long.toOctal(): Long = takeIf { it > 0 }?.let { (it / 8).toOctal() * 10 + it % 8 } ?: 0L
    private fun String.firstGroupValueFor(regex: Regex) = toGroupValue(regex.pattern, 1).toInt()
}