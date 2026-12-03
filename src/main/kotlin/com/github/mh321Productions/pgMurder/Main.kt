package com.github.mh321Productions.pgMurder

import com.github.mh321Productions.pgMurder.api.MurderSubPlugin
import com.github.mh321Productions.pgMurder.data.ConfigData
import kotlinx.serialization.json.Json
import org.bukkit.Location
import org.bukkit.NamespacedKey
import org.bukkit.World
import org.bukkit.WorldCreator
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.plugin.java.JavaPlugin
import java.io.File
import java.io.FileOutputStream

class Main : JavaPlugin(), Listener {

    val json = Json { ignoreUnknownKeys = true; allowComments = true; prettyPrint = true }

    //lateinit var api: ServerAPI
    lateinit var conf: ConfigData

    private lateinit var subPlugin: MurderSubPlugin
    private lateinit var world: World

    override fun onEnable() {
        logger.info("Starting up PG-Murder")

        saveDefaultJsonConfig()

        conf = json.decodeFromString(File(dataFolder, "config.json").readText())

        server.pluginManager.registerEvents(this, this)

        world = server.createWorld(WorldCreator(NamespacedKey(this, "test"))) ?: return
        //world = server.createWorld(WorldCreator("test2")) ?: return

        /*val apiResult = server.servicesManager.getRegistration(ServerAPI::class.java)
        if (apiResult == null) {
            logger.severe("The Server API could not be loaded, shutting down")
            server.pluginManager.disablePlugin(this)
            return
        }
        api = apiResult.provider

        subPlugin = MurderSubPlugin(this)
        api.getModule(ModuleType.Config).registerSubPlugin(subPlugin)
        api.getModule(ModuleType.Logging).registerSubPlugin(subPlugin)*/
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

    @EventHandler
    fun onPlayerJoin(event: PlayerJoinEvent) {
        event.player.teleport(Location(world, 22.0, 27.0, 40.0))
    }
}