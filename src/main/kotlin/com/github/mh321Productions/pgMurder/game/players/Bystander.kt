package com.github.mh321Productions.pgMurder.game.players

import com.github.mh321Productions.pgMurder.game.MurderPlayer
import org.bukkit.entity.Player

class Bystander(override val player: Player) : MurderPlayer {

    override val role = MurderPlayer.Role.Bystander
    override val isMurder = false
    override val isDetective = false

    override var isAlive = true
        private set
}