package com.github.fstaudt.aoc2026.day08

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class Day08Test {
    @Test
    fun `part 1 should produce expected result for example`() {
        assertThat(Day08("example_day08.txt").part1AsString()).isEqualTo("dceacbed")
    }

    @Test
    fun `part 1 should produce expected result for my input`() {
        assertThat(Day08().part1AsString()).isEqualTo("stbgfjqgvstqfjvs")
    }

    @Test
    fun `part 2 should produce expected result for example`() {
        assertThat(Day08("example_day08.txt").part2AsString()).isEqualTo("edebcaac")
    }

    @Test
    fun `part 2 should produce expected result for my input`() {
        assertThat(Day08().part2AsString()).isEqualTo("gfjvvgqtbjvstbgf")
    }
}