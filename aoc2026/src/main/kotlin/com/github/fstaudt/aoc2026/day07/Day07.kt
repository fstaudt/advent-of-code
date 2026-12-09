package com.github.fstaudt.aoc2026.day07

import com.github.fstaudt.aoc.shared.Day
import com.github.fstaudt.aoc.shared.Input.readInputLines
import com.github.fstaudt.aoc.shared.StringExtensions.toGroupValues
import com.microsoft.z3.Context
import com.microsoft.z3.Expr
import com.microsoft.z3.Model
import com.microsoft.z3.RealExpr
import com.microsoft.z3.Status.UNSATISFIABLE
import kotlin.use

fun main() {
    Day07().run()
}

class Day07(fileName: String = "day_07.txt") : Day {
    override val input: List<String> = readInputLines(fileName)
    private val locations = mutableMapOf<String, Location>()
    private val instructions = input.map { it.toInstruction(locations) }

    override fun part1(): Long {
        val shovel = locations["SHOVEL"]!!
        while (!shovel.isResolved()) {
            instructions.filter { it.isResolvable() }.forEach { it.resolve() }
        }
        return shovel.x!! * 1_000_000 + shovel.y!!
    }

    override fun part2(): Long {
        Context().use { context ->
            with(context) {
                // Solver
                val solver = mkSolver()
                // Variables as real constants (not all locations are integer)
                val z3Locations = locations.mapValues { (id,_) ->
                    Z3Location(mkRealConst("x$id"), mkRealConst("y$id"))
                }
                // Constraints
                instructions.forEach { instruction ->
                    when(instruction) {
                        is At -> {
                            val z3Location = z3Locations[instruction.location.id]!!
                            solver.add(mkEq(z3Location.x, mkInt(instruction.x)))
                            solver.add(mkEq(z3Location.y, mkInt(instruction.y)))
                        }
                        is From -> {
                            val z3Location = z3Locations[instruction.location.id]!!
                            val z3From = z3Locations[instruction.from.id]!!
                            solver.add(mkEq(z3Location.x, mkAdd(z3From.x, mkInt(instruction.dx))))
                            solver.add(mkEq(z3Location.y, mkAdd(z3From.y, mkInt(instruction.dy))))
                        }
                        is Between -> {
                            val z3Location = z3Locations[instruction.location.id]!!
                            val z3Between = z3Locations[instruction.between.id]!!
                            val z3And = z3Locations[instruction.and.id]!!
                            solver.add(mkEq(mkMul(z3Location.x, mkInt(2)), mkAdd(z3Between.x, z3And.x)))
                            solver.add(mkEq(mkMul(z3Location.y, mkInt(2)), mkAdd(z3Between.y, z3And.y)))
                        }
                    }
                }
                // SOLVE
                if (solver.check() == UNSATISFIABLE) return 0L
                val z3Barrel = z3Locations["X"]!!
                return solver.model.run { evalAsLong(z3Barrel.x) * 1_000_000 + evalAsLong(z3Barrel.y) }
            }
        }
    }

    companion object {
        val AT = "([A-Z]+) is at ([0-9]+),([0-9]+)".toRegex()
        val FROM = "([A-Z]+) is ([+-][0-9]+),([+-][0-9]+) from ([A-Z]+)".toRegex()
        val BETWEEN = "([A-Z]+) is between ([A-Z]+) and ([A-Z]+)".toRegex()
    }
    private fun MutableMap<String, Location>.getOrNew(id: String) = getOrPut(id) { Location(id) }
    private fun String.toInstruction(locations: MutableMap<String, Location>): Instruction {
        return when {
            matches(AT) -> toGroupValues(AT.pattern).let {
                At(locations.getOrNew(it[1]), it[2].toLong(), it[3].toLong())
            }
            matches(FROM) -> toGroupValues(FROM.pattern).let {
                From(locations.getOrNew(it[1]), it[2].toLong(), it[3].toLong(), locations.getOrNew(it[4]))
            }
            matches(BETWEEN) -> toGroupValues(BETWEEN.pattern).let {
                Between(locations.getOrNew(it[1]), locations.getOrNew(it[2]), locations.getOrNew(it[3]))
            }
            else -> throw IllegalArgumentException(this)
        }
    }
    private data class Location(val id: String, var x: Long? = null, var y: Long? = null) {
        fun isResolved() = x != null
    }
    private data class Z3Location(val x: RealExpr, val y: RealExpr)

    private sealed interface Instruction {
        fun isResolvable(): Boolean
        fun resolve()
    }
    private data class At(val location: Location, val x: Long, val y: Long): Instruction {
        override fun isResolvable() = true
        override fun resolve() {
            location.x = x
            location.y = y
        }
    }
    private data class From(val location: Location, val dx: Long, val dy: Long, val from: Location): Instruction {
        override fun isResolvable() = from.x != null
        override fun resolve() {
            location.x = from.x!! + dx
            location.y = from.y!! + dy
        }
    }
    private data class Between(val location: Location, val between: Location, val and: Location): Instruction {
        override fun isResolvable() = between.x != null && and.x != null
        override fun resolve() {
            location.x = (between.x!! + and.x!!) / 2
            location.y = (between.y!! + and.y!!) / 2
        }
    }
    private fun Model.evalAsLong(expr: Expr<*>) = eval(expr, false).toString().toLong()
}