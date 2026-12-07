package com.github.fstaudt.aoc2026.day06

import com.github.fstaudt.aoc2026.day06.Day06.Graph.Coordinates
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day06Test {
    @Test
    fun `part 1 should produce expected result for example`() {
        assertThat(Day06("example_day06.txt").part1()).isEqualTo(6)
    }

    @Test
    fun `part 1 should produce expected result for my input`() {
        assertThat(Day06().part1()).isEqualTo(787)
    }

    @Test
    fun `part 2 should produce expected result for example`() {
        val testCoordinates = listOf(Coordinates(11, 20), Coordinates(10, 22), Coordinates(12, 20))
        assertThat(Day06("example_day06.txt", 7, testCoordinates).part2()).isEqualTo(12022)
    }

    @Test
    fun `part 2 should produce expected result for my input`() {
        assertThat(Day06().part2()).isEqualTo(32050)
    }
}