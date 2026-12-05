package com.github.fstaudt.aoc2026.day04

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day04Test {
    @Test
    fun `part 1 should produce expected result for example`() {
        assertThat(Day04("example_day04_1.txt").part1()).isEqualTo(16)
    }

    @Test
    fun `part 1 should produce expected result for my input`() {
        assertThat(Day04().part1()).isEqualTo(8076)
    }

    @Test
    fun `part 2 should produce expected result for example`() {
        assertThat(Day04("example_day04_2.txt").part2()).isEqualTo(16)
    }

    @Test
    fun `part 2 should produce expected result for my input`() {
        assertThat(Day04().part2()).isEqualTo(1520)
    }
}