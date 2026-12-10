package com.github.mh321Productions.pgMurder

import com.github.mh321Productions.pgMurder.api.MurderSubPlugin
import com.github.mh321Productions.pgMurder.data.ConfigData
import com.github.mh321Productions.pgMurder.managers.ArenaManager
import io.github.mh321productions.serverapi.api.ServerAPI
import io.github.mh321productions.serverapi.module.ModuleType
import kotlinx.serialization.json.Json
import org.bukkit.plugin.java.JavaPlugin
import java.io.File
import java.io.FileOutputStream

class Main : JavaPlugin() {

    val json = Json { ignoreUnknownKeys = true; allowComments = true; prettyPrint = true }

    lateinit var api: ServerAPI
    lateinit var conf: ConfigData
    lateinit var arenas: ArenaManager

    private lateinit var subPlugin: MurderSubPlugin

    override fun onEnable() {
        logger.info("Starting up PG-Murder")

        saveDefaultJsonConfig()

        conf = json.decodeFromString(File(dataFolder, "config.json").readText())

        val apiResult = server.servicesManager.getRegistration(ServerAPI::class.java)
        if (apiResult == null) {
            logger.severe("The Server API could not be loaded, shutting down")
            server.pluginManager.disablePlugin(this)
            return
        }
        api = apiResult.provider

        subPlugin = MurderSubPlugin(this)
        api.getModule(ModuleType.Config).registerSubPlugin(subPlugin)
        api.getModule(ModuleType.Logging).registerSubPlugin(subPlugin)
        api.getModule(ModuleType.Party).registerSubPlugin(subPlugin)

        arenas = ArenaManager(this)
    }

    override fun onDisable() {
        logger.info("Shutting down PG-Murder")
    }

    private fun saveDefaultJsonConfig() {
        val dataFolder = dataFolder
        if (!dataFolder.exists()) dataFolder.mkdirs()

        val outFile = File(dataFolder, "config.json")
        if (!outFile.exists()) {
            logger.info("The config file doesn't exist, filling it with default config")
            Main::class.java.getResourceAsStream("/config.json")?.transferTo(FileOutputStream(outFile))
        }
    }
}