package com.github.mh321Productions.pgMurder

import com.github.mh321Productions.pgMurder.api.MurderSubPlugin
import io.github.mh321productions.serverapi.api.ServerAPI
import io.github.mh321productions.serverapi.module.ModuleType
import org.bukkit.plugin.java.JavaPlugin

class Main : JavaPlugin() {

    lateinit var api: ServerAPI

    private lateinit var subPlugin: MurderSubPlugin

    override fun onEnable() {
        logger.info("Starting up PG-Murder")

        saveDefaultConfig()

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
    }

    override fun onDisable() {
        logger.info("Shutting down PG-Murder")
    }
}