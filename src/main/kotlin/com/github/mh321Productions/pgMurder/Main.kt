package com.github.mh321Productions.pgMurder

import org.bukkit.plugin.java.JavaPlugin

class Main : JavaPlugin() {

    override fun onEnable() {
        logger.info("Starting up PG-Murder")
    }

    override fun onDisable() {
        logger.info("Shutting down PG-Murder")
    }
}