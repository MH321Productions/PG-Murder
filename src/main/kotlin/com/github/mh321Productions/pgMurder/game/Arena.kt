package com.github.mh321Productions.pgMurder.game

import com.github.mh321Productions.pgMurder.Main
import com.github.mh321Productions.pgMurder.data.ArenaData

class Arena(private val main: Main, private val data: ArenaData) {
    init {
        val world = main.server.getWorld(data.world)
    }
}