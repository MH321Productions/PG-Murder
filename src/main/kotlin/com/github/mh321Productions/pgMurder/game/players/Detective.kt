package com.github.mh321Productions.pgMurder.game.players

import com.github.mh321Productions.pgMurder.game.MurderPlayer
import org.bukkit.entity.Player

class Detective(override val player: Player): MurderPlayer {

    override val role = MurderPlayer.Role.Detective
    override val isMurder = false
    override val isDetective = true

    override var isAlive = true
        private set
}