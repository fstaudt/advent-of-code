package com.github.fstaudt.aoc2026.day01

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day01Test {
    @Test
    fun `part 1 should produce expected result for example`() {
        assertThat(Day01("example_day01.txt").part1()).isEqualTo(186276)
    }

    @Test
    fun `part 1 should produce expected result for my input`() {
        assertThat(Day01().part1()).isEqualTo(52416072)
    }

    @Test
    fun `part 2 should produce expected result for example`() {
        assertThat(Day01("example_day01.txt").part2()).isEqualTo(193050)
    }

    @Test
    fun `part 2 should produce expected result for my input`() {
        assertThat(Day01().part2()).isEqualTo(21901376)
    }
}