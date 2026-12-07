package com.github.fstaudt.aoc2026.day06

import com.github.fstaudt.aoc.shared.Day
import com.github.fstaudt.aoc.shared.Input.readInputLines
import com.github.fstaudt.aoc2026.day06.Day06.Graph.Light
import com.github.fstaudt.aoc2026.day06.Day06.Graph.Connection
import com.github.fstaudt.aoc2026.day06.Day06.Graph.Coordinates

fun main() {
    Day06().run()
}

class Day06(fileName: String = "day_06.txt",
    private val targetLight: Long = 2026,
    private val coordinates: List<Coordinates> = listOf(
        Coordinates(47, 30),
        Coordinates(29, 59),
        Coordinates(56, 35)
    ),
) : Day {
    override val input: List<String> = readInputLines(fileName)

    fun graph(): Graph {
        val lights = mutableMapOf<Long, Light>()
        val connections = input.flatMap { line -> line.split("-").let { (from,tos) ->
            val fromLight = lights.getOrPut(from.toLong()) {Light(from.toLong()) }
            tos.split(",").map { it.toLong() }.map { to ->
                Connection(fromLight, lights.getOrPut(to) { Light(to) })
            }
        }}
        return Graph(lights, connections)
    }

    override fun part1(): Long {
        val graph = graph()
        while (graph.lights.size > 1) graph.peelEdges()
        return graph.lights.values.first().id
    }

    override fun part2(): Long {
        val graph = graph()
        val center = graph.lights[part1()]!!
        center.connectedLights.forEach { up ->
            val down = center.connectedLights.first { down ->
                up.connectedLights.minus(center).none { it in down.connectedLights }
            }
            center.connectedLights.minus(up).minus(down).forEach { left ->
                val right = center.connectedLights.minus(up).minus(down).minus(left).first()
                graph.lights.values.forEach { it.coordinates = null }
                center.coordinates = Coordinates(0, 0)
                up.coordinates = Coordinates(0, 1)
                down.coordinates = Coordinates(0, -1)
                left.coordinates = Coordinates(-1, 0)
                right.coordinates = Coordinates(1, 0)
                while (graph.lights.values.any { it.coordinates == null }) {
                    graph.lights.values.filter { it.coordinates == null }.forEach { light ->
                        val fixedLights = light.connectedLights.filter { it.coordinates != null }
                        if (fixedLights.size == 2) {
                            val commonLight = fixedLights[0].connectedLights.minus(light).firstOrNull {
                                it.connectedLights.contains(fixedLights[1])
                            }
                            if (commonLight?.coordinates != null) {
                                light.coordinates = Coordinates(
                                    fixedLights[0].x() + fixedLights[1].x() - commonLight.x(),
                                    fixedLights[0].y() + fixedLights[1].y() - commonLight.y(),
                                )
                            }
                        }
                    }
                    graph.lights.values.filter { it.coordinates != null }.forEach { fixedLight ->
                        val connectedFixedLights = fixedLight.connectedLights.filter { it.coordinates != null }
                        if (connectedFixedLights.size ==  3) {
                            fixedLight.connectedLights.firstOrNull { it.coordinates == null }?.let { light ->
                                light.coordinates = Coordinates(
                                    4 * fixedLight.x() - connectedFixedLights.sumOf { it.x() },
                                    4 * fixedLight.y() - connectedFixedLights.sumOf { it.y() }
                                )
                            }
                        }

                    }
                }
                val one = graph.lights[1]!!
                val fixedOne = coordinates[0]
                val diffX = fixedOne.x - one.x()
                val diffY = fixedOne.y - one.y()
                graph.lights.values.forEach {
                    it.coordinates = Coordinates(it.x()+diffX, it.y()+diffY)
                }
                val two = graph.lights[2]!!
                val three = graph.lights[3]!!
                if (coordinates[1] == two.coordinates
                    && coordinates[2] == three.coordinates) {
                    val target = graph.lights[targetLight]!!
                    return target.x().toLong() * 1000 + target.y().toLong()
                }
            }
        }
        return 0L
    }

    data class Graph(
        val lights: MutableMap<Long, Light>,
        val connections: List<Connection>,
    ) {

        init {
            lights.forEach { (_, light) ->
                light.connectedLights.addAll(connections.filter { it.from === light }.map { it.to })
                light.connectedLights.addAll(connections.filter { it.to === light }.map { it.from })
            }
        }

        fun peelEdges() {
            val maxConnections = lights.values.maxOf { it.connectedLights.size }
            lights.toList().forEach { (id, light) ->
                if (light.connectedLights.size < maxConnections) lights.remove(id)
            }
            lights.forEach { (_, light) ->
                light.connectedLights.toList().forEach { connectedLight ->
                    if (!lights.contains(connectedLight.id)) light.connectedLights.remove(connectedLight)
                }
            }
        }

        data class Light(
            val id: Long,
        ) {
            var connectedLights: MutableList<Light> = mutableListOf()
            var coordinates: Coordinates? = null
            fun x() = coordinates!!.x
            fun y() = coordinates!!.y
        }
        data class Coordinates(val x: Int, val y: Int)
        data class Connection(val from: Light, val to: Light)
    }
}