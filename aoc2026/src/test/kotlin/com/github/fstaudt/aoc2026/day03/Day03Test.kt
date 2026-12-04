package com.github.fstaudt.aoc2026.day03

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day03Test {
    @Test
    fun `part 1 should produce expected result for example`() {
        assertThat(Day03("example_day03_1.txt").part1()).isEqualTo(1)
        assertThat(Day03("example_day03_2.txt").part1()).isEqualTo(2)
        assertThat(Day03("example_day03_3.txt").part1()).isEqualTo(5)
        assertThat(Day03("example_day03_4.txt").part1()).isEqualTo(30)
    }

    @Test
    fun `part 1 should produce expected result for my input`() {
        assertThat(Day03().part1()).isEqualTo(368)
    }

    @Test
    fun `part 2 should produce expected result for example`() {
        assertThat(Day03("example_day03_5.txt").part2()).isEqualTo(1)
        assertThat(Day03("example_day03_6.txt").part2()).isEqualTo(6)
        assertThat(Day03("example_day03_7.txt").part2()).isEqualTo(5)
        assertThat(Day03("example_day03_8.txt").part2()).isEqualTo(196)
    }

    @Test
    fun `part 2 should produce expected result for my input`() {
        assertThat(Day03().part2()).isEqualTo(2072)
    }
}