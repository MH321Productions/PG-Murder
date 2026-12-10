package com.github.mh321Productions.pgMurder.game.players

import com.github.mh321Productions.pgMurder.game.MurderPlayer
import org.bukkit.entity.Player

class Murder(override val player: Player): MurderPlayer {

    override val role = MurderPlayer.Role.Murder
    override val isMurder = true
    override val isDetective = false

    override var isAlive = true
        private set

}