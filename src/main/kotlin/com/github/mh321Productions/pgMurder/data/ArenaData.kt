package com.github.mh321Productions.pgMurder.data

import com.github.mh321Productions.pgMurder.data.serialization.LocationSerializer
import kotlinx.serialization.Serializable
import org.bukkit.Location

@Serializable
data class ArenaData(
    val name: String, val displayName: String? = null, val builder: String,
    val world: String,
    val spawns: List<@Serializable(LocationSerializer::class) Location>,
    val clues: List<@Serializable(LocationSerializer::class) Location>) {

    val titleName: String
        get() = displayName ?: name
}