package com.github.mh321Productions.pgMurder.api

import com.github.mh321Productions.pgMurder.Main
import io.github.mh321productions.serverapi.api.SubPlugin
import io.github.mh321productions.serverapi.module.config.ConfigInfo
import io.github.mh321productions.serverapi.util.trigger.Trigger
import org.bukkit.World
import org.bukkit.entity.Player

class MurderSubPlugin(private val main: Main) : SubPlugin {
    override val name = main.name
    override val dataFolder = main.dataFolder
    override val logger = main.logger
    override val configInfo = ConfigInfo("murder", null, null)
    override val startTriggers = listOf<Trigger>() //TODO: Implement triggers

    override fun isPlayerInGame(player: Player) = main.arenas.loaded.any { it.players.any { p -> p.player == player } }

    override fun getWorldName(world: World) = world.name

    override fun getPlayersRelativeTo(focus: Player, filter: SubPlugin.PlayerFilter): List<Player> {
        TODO("Not yet implemented")
    }
}