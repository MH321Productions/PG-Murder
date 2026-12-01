package com.github.mh321Productions.pgMurder.data.serialization

import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.listSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import org.bukkit.Location

object LocationSerializer: KSerializer<Location> {
    override val descriptor = listSerialDescriptor(PrimitiveSerialDescriptor("com.github.mh321Productions.pgMurder.data.serialization.LocationSerializer", PrimitiveKind.DOUBLE))

    override fun serialize(encoder: Encoder, value: Location) {
        val list = if (value.pitch != 0.0f || value.yaw != 0.0f) listOf(value.x, value.y, value.z, value.yaw.toDouble(), value.pitch.toDouble()) else listOf(value.x, value.y, value.z)
        encoder.encodeSerializableValue(ListSerializer(Double.serializer()), list)
    }

    override fun deserialize(decoder: Decoder): Location {
        val list = decoder.decodeSerializableValue(ListSerializer(Double.serializer()))
        return when(list.size) {
            3 -> Location(null, list[0], list[1], list[2])
            5 -> Location(null, list[0], list[1], list[2], list[3].toFloat(), list[4].toFloat())
            else -> throw SerializationException("The list ${list.toDoubleArray()} has to contain exactly 3 or 5 elements")
        }
    }
}