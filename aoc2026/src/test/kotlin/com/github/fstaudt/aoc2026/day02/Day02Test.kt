package com.github.fstaudt.aoc2026.day02

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day02Test {
    @Test
    fun `part 1 should produce expected result for example`() {
        assertThat(Day02("example_day02_1.txt").part1()).isEqualTo(16)
        assertThat(Day02("example_day02_2.txt").part1()).isEqualTo(11)
        assertThat(Day02("example_day02_3.txt").part1()).isEqualTo(30)
        assertThat(Day02("example_day02_4.txt").part1()).isEqualTo(35)
    }

    @Test
    fun `part 1 should produce expected result for my input`() {
        assertThat(Day02().part1()).isEqualTo(3625)
    }

    @Test
    fun `part 2 should produce expected result for example`() {
        assertThat(Day02("example_day02_5.txt").part2()).isEqualTo(32)
        assertThat(Day02("example_day02_6.txt").part2()).isEqualTo(33)
        assertThat(Day02("example_day02_7.txt").part2()).isEqualTo(55)
        assertThat(Day02("example_day02_8.txt").part2()).isEqualTo(103)
    }

    @Test
    fun `part 2 should produce expected result for my input`() {
        assertThat(Day02().part2()).isEqualTo(6007)
    }
}