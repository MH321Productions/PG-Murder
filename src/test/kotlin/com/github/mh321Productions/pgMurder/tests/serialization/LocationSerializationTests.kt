package com.github.mh321Productions.pgMurder.tests.serialization

import com.github.mh321Productions.pgMurder.data.serialization.LocationSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json
import org.bukkit.Location
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import kotlin.test.assertEquals

class LocationSerializationTests {

    @ParameterizedTest
    @ValueSource(strings = ["[1, -2, 3.5]", "[1., -2.0, 3.50]", "[1.0, -2.00, 3.500]"])
    fun `Decode Locations without Yaw and Pitch`(input: String) {
        val loc = Json.decodeFromString(LocationSerializer, input)
        val expected = Location(null, 1.0, -2.0, 3.5)

        assertEquals(expected, loc)
    }

    @Test
    fun `Decode Locations with Yaw and Pitch`() {
        val input = "[1, -2, 3.5, 45, 30]"
        val loc = Json.decodeFromString(LocationSerializer, input)
        val expected = Location(null, 1.0, -2.0, 3.5, 45.0f, 30.0f)

        assertEquals(expected, loc)
    }

    @Test
    fun `Decode List of Locations`() {
        val input = """
        [
            [1, -2, 3.5],
            [5, 6, 0.75, 15, 0],
            [8.75, 10, 42]
        ] 
        """.trimIndent()
        val locs = Json.decodeFromString(ListSerializer(LocationSerializer), input)
        val expected = listOf(
            Location(null, 1.0, -2.0, 3.5),
            Location(null, 5.0, 6.0, 0.75, 15.0f, 0.0f),
            Location(null, 8.75, 10.0, 42.0),
        )

        assertEquals(expected, locs)
    }

    @Test
    fun `Encode Location without Yaw and Pitch`() {
        val loc = Location(null, 1.0, -2.0, 3.5)
        val encoded = Json.encodeToString(LocationSerializer, loc)
        val expected = "[1.0, -2.0, 3.5]".filterNot { it.isWhitespace() }

        assertEquals(expected, encoded)
    }

    @Test
    fun `Encode Location with Yaw and Pitch`() {
        val loc = Location(null, 1.0, -2.0, 3.5, 15.0f, 42.0f)
        val encoded = Json.encodeToString(LocationSerializer, loc)
        val expected = "[1.0, -2.0, 3.5, 15.0, 42.0]".filterNot { it.isWhitespace() }

        assertEquals(expected, encoded)
    }

    @Test
    fun `Encode List of Locations`() {
        val locs = listOf(
            Location(null, 1.0, -2.0, 3.5),
            Location(null, 5.0, 6.0, 0.75, 15.0f, 0.0f),
            Location(null, 8.75, 10.0, 42.0),
        )
        val encoded = Json.encodeToString(ListSerializer(LocationSerializer), locs)
        val expected = """
        [
            [1.0, -2.0, 3.5],
            [5.0, 6.0, 0.75, 15.0, 0.0],
            [8.75, 10.0, 42.0]
        ] 
        """.filterNot { it.isWhitespace() }

        assertEquals(expected, encoded)
    }
}