package com.github.mh321Productions.pgMurder.managers

import com.github.mh321Productions.pgMurder.Main
import com.github.mh321Productions.pgMurder.data.ArenaData
import com.github.mh321Productions.pgMurder.data.Reloadable
import com.github.mh321Productions.pgMurder.game.Arena
import kotlinx.serialization.SerializationException
import java.io.File
import java.util.logging.Level

class ArenaManager(private val main: Main) : Reloadable {

    val loaded: List<Arena>
        field = mutableListOf()

    val dataFiles: List<ArenaData>
        field = mutableListOf()

    private val dataDir = File(main.dataFolder, "arenas")

    init {
        if (!dataDir.exists()) dataDir.mkdirs()
        loadDataFiles()
    }

    fun loadDataFiles() {
        val foundFiles = dataDir.listFiles { it.extension == "json" } ?: return
        dataFiles.addAll(foundFiles.mapNotNull {
            try {
                main.json.decodeFromString<ArenaData>(it.readText())
            } catch (e: SerializationException) {
                main.logger.log(Level.WARNING, "Could not load arena data: ${it.name}", e)
                null
            }
        })
    }

    fun loadArena(data: ArenaData) {

    }

    override fun onReload() {
        main.logger.info("Reloading arenas")
        dataFiles.clear()
        loadDataFiles()
    }
}