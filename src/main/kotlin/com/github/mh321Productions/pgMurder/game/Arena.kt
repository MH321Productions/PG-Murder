package com.github.mh321Productions.pgMurder.game

import com.github.mh321Productions.pgMurder.Main
import com.github.mh321Productions.pgMurder.data.ArenaData
import org.bukkit.NamespacedKey
import org.bukkit.World
import org.bukkit.WorldCreator

class Arena(private val main: Main, private val data: ArenaData) {

    companion object {
        private fun createWorldCreator(key: NamespacedKey) = WorldCreator(key)
            .bonusChest(false)
            .environment(World.Environment.NORMAL)
            .generateStructures(false)
            .hardcore(false)
    }

    private val world: World

    init {
        val key = NamespacedKey.fromString(data.world, main) ?: NamespacedKey.minecraft(data.world)
        world = main.server.createWorld(createWorldCreator(key)) ?: throw IllegalStateException("Could not create world") //Note: This should never throw
    }
}