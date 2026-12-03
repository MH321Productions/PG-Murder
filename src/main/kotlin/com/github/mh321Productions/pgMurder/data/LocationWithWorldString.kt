package com.github.mh321Productions.pgMurder.data

import com.github.mh321Productions.pgMurder.data.serialization.LocationSerializer
import kotlinx.serialization.Serializable
import org.bukkit.Location

@Serializable
data class LocationWithWorldString(val world: String, val loc: @Serializable(LocationSerializer::class) Location)
