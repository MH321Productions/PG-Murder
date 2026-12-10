package com.github.mh321Productions.pgMurder.game

import org.bukkit.entity.Player
import com.github.mh321Productions.pgMurder.game.Arena.State.Waiting

interface MurderPlayer {

    enum class Role {
        Murder,
        Detective,
        Bystander,

        /**
         * A catch-all-term for players outside the round. It is used for:
         *
         * 1. All players in the Waiting lobby while the arena is in [Waiting] state
         * 2. "Visitors" like hidden mods or players "jumping" to their friends
         */
        Other
    }

    val player: Player
    val role: Role
    val isMurder: Boolean
    val isDetective: Boolean
    val isAlive: Boolean
}