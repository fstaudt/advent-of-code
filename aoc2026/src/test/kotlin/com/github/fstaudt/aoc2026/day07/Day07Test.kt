package com.github.fstaudt.aoc2026.day07

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

class Day07Test {
    @Test
    fun `part 1 should produce expected result for example`() {
        assertThat(Day07("example_day07.txt").part1()).isEqualTo(10185013797)
    }

    @Test
    fun `part 1 should produce expected result for my input`() {
        assertThat(Day07().part1()).isEqualTo(11866013526)
    }

    @Test
    @Disabled("no valid input")
    fun `part 2 should produce expected result for example`() {
        assertThat(Day07("example_day07.txt").part2()).isEqualTo(0)
    }

    @Test
    fun `part 2 should produce expected result for my input`() {
        assertThat(Day07().part2()).isEqualTo(14335014975)
    }
}