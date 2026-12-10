package com.github.mh321Productions.pgMurder.data

import kotlinx.serialization.Serializable

@Serializable
data class ConfigData(val playerCount: PlayerCount, val timer: TimerData, val lobbies: LobbyData, val triggers: List<LocationWithWorldString>)

@Serializable
data class PlayerCount(val min: Int, val max: Int)

@Serializable
data class TimerData(val lobby: Int, val spawn: Int, val arrow: Int, val kill: Int, val clue: Int)

@Serializable
data class LobbyData(val main: LocationWithWorldString, val waiting: LocationWithWorldString)