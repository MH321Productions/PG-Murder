package com.github.mh321Productions.pgMurder.game.players

import com.github.mh321Productions.pgMurder.game.MurderPlayer
import org.bukkit.entity.Player

class OtherPlayer(override val player: Player) : MurderPlayer {

    override val role = MurderPlayer.Role.Other
    override val isMurder = false
    override val isDetective = false
    override val isAlive = false


}