package com.github.fstaudt.aoc2026.day02

import com.github.fstaudt.aoc.shared.Day
import com.github.fstaudt.aoc.shared.Input.readInputLines

fun main() {
    Day02().run()
}

class Day02(fileName: String = "day_02.txt") : Day {
    override val input: List<String> = readInputLines(fileName)
    private val waypoints = "roygbv".repeat(2)

    override fun part1() = distanceFor(input[0].map{ it })

    override fun part2() = distanceFor(input[0].map{ it }.sortedBy { "rvbgyo".indexOf(it) })

    private fun distanceFor(program: List<Char>): Long {
        var currentWaypoint = 'r'
        return program.fold(0L) { distance, nextWaypoint ->
            val current = waypoints.indexOf(currentWaypoint)
            val next = waypoints.indexOf(nextWaypoint, current + 1)
            currentWaypoint = nextWaypoint
            distance + next - current
        }
    }
}