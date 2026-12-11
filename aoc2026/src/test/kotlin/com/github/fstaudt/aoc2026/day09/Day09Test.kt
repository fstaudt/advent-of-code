package com.github.fstaudt.aoc2026.day09

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day09Test {
    @Test
    fun `part 1 should produce expected result for example`() {
        assertThat(Day09("example_day09.txt").part1()).isEqualTo(1853455)
    }

    @Test
    fun `part 1 should produce expected result for my input`() {
        assertThat(Day09().part1()).isEqualTo(0)
    }

    @Test
    fun `part 2 should produce expected result for example`() {
        assertThat(Day09("example_day09.txt").part2()).isEqualTo(0)
    }

    @Test
    fun `part 2 should produce expected result for my input`() {
        assertThat(Day09().part2()).isEqualTo(0)
    }
}