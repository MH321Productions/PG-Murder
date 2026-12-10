package com.github.mh321Productions.pgMurder.managers

import com.github.mh321Productions.pgMurder.Main
import com.github.mh321Productions.pgMurder.data.ArenaData
import com.github.mh321Productions.pgMurder.data.Reloadable
import com.github.mh321Productions.pgMurder.game.Arena
import kotlinx.serialization.SerializationException
import java.io.File
import java.util.logging.Level
import kotlin.random.Random

class ArenaManager(private val main: Main) : Reloadable {

    val loaded: List<Arena>
        field = mutableListOf()

    val dataFiles: List<ArenaData>
        field = mutableListOf()

    private val dataDir = File(main.dataFolder, "arenas")
    private val rand = Random(System.currentTimeMillis())

    init {
        if (!dataDir.exists()) dataDir.mkdirs()
        loadDataFiles()
        (1 .. main.conf.triggers.size).forEach { _ -> loadArena(pickArena()) }
    }

    private fun loadDataFiles() {
        val foundFiles = dataDir.listFiles { it.extension == "json" } ?: return
        main.logger.info("Loading ${foundFiles.size} arena data files")
        dataFiles.addAll(foundFiles.mapNotNull {
            try {
                main.json.decodeFromString<ArenaData>(it.readText())
            } catch (e: SerializationException) {
                main.logger.log(Level.WARNING, "Could not load arena data: ${it.name}", e)
                null
            }
        })
    }

    private fun loadArena(data: ArenaData) {
        //TODO: Register with trigger
        val arena = Arena(main, this, data)
        loaded.add(arena)
    }

    private fun pickArena(): ArenaData {
        while (true) {
            val entry = dataFiles[rand.nextInt(dataFiles.size)]
            if (loaded.none { it.data == entry }) return entry
        }
    }

    override fun onReload() {
        main.logger.info("Reloading arenas")
        dataFiles.clear()
        loadDataFiles()
    }
}