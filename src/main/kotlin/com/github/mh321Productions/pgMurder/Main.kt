package com.github.mh321Productions.pgMurder

import com.github.mh321Productions.pgMurder.data.serialization.LocationSerializer
import kotlinx.serialization.json.Json
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.plugin.java.JavaPlugin

class Main : JavaPlugin(), Listener {

    override fun onEnable() {
        logger.info("Starting up PG-Murder")
        val loc = Json.decodeFromString(LocationSerializer, "[1, -2, 3.5]")
        logger.info("Found loc: $loc")

        server.pluginManager.registerEvents(this, this)
    }

    override fun onDisable() {
        logger.info("Shutting down PG-Murder")
    }

    @EventHandler
    fun onPlayerJoin(event: PlayerJoinEvent) {
        event.player.sendMessage("Hi, ${event.player.name}")
    }
}