package com.github.mh321Productions.pgMurder.game

import com.github.mh321Productions.pgMurder.Main
import com.github.mh321Productions.pgMurder.data.ArenaData
import com.github.mh321Productions.pgMurder.managers.ArenaManager
import org.bukkit.NamespacedKey
import org.bukkit.World
import org.bukkit.WorldCreator

class Arena(private val main: Main, private val manager: ArenaManager, val data: ArenaData) {

    companion object {
        private fun createWorldCreator(key: NamespacedKey) = WorldCreator(key)
            .bonusChest(false)
            .environment(World.Environment.NORMAL)
            .generateStructures(false)
            .hardcore(false)
    }

    /**
     * The different states of an Arena
     */
    enum class State {
        /**
         * The Arena is just created and the world is loading
         */
        Loading,

        /**
         * The arena is loaded, players can join via triggers
         */
        Waiting,

        /**
         * The game is running
         */
        Running,

        /**
         * The game has ended, the players get teleported back shortly
         */
        Ending,

        /**
         * The players are teleported out, the world starts unloading
         */
        Unloading
    }

    var state = State.Loading
        private set

    val players: List<MurderPlayer>
        field = mutableListOf()

    private val world: World

    init {
        val key = NamespacedKey.fromString(data.world, main) ?: NamespacedKey.minecraft(data.world)
        world = main.server.createWorld(createWorldCreator(key)) ?: throw IllegalStateException("Could not create world") //Note: This should never throw
        world.isAutoSave = false
    }
}
