package org.krake.holostar_disks

import net.minecraft.block.jukebox.JukeboxSong
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.registry.RegistryKey
import net.minecraft.registry.RegistryKeys
import net.minecraft.sound.SoundEvent
import net.minecraft.util.Identifier


import org.krake.holostar_disks.Holostar_disks.Companion.MOD_ID

object HolostarSounds {
    fun registerSoundEvent(name: String) : SoundEvent {
        val id = Identifier.of(MOD_ID, name)
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id))
    }


    val ALWAYS_TIED = registerSoundEvent("always_tied")
    val ALWAYS_TIED_KEY: RegistryKey<JukeboxSong?>? =
        RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(MOD_ID, "always_tied"))

    val BLOODHOUNDS = registerSoundEvent("bloodhounds")
    val BLOODHOUNDS_KEY: RegistryKey<JukeboxSong?>? =
        RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(MOD_ID, "bloodhounds"))

    val FLEX = registerSoundEvent("flex")
    val FLEX_KEY: RegistryKey<JukeboxSong?>? =
        RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(MOD_ID, "flex"))

    val TAKEEM_DOWN = registerSoundEvent("takeem_down")
    val TAKEEM_DOWN_KEY: RegistryKey<JukeboxSong?>? =
        RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(MOD_ID, "takeem_down"))

    val TOP_OF_THE_WORLD = registerSoundEvent("top_of_the_world")
    val TOP_OF_THE_WORLD_KEY: RegistryKey<JukeboxSong?>? =
        RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(MOD_ID, "top_of_the_world"))

    val UNCHAINED = registerSoundEvent("unchained")
    val UNCHAINED_KEY: RegistryKey<JukeboxSong?>? =
        RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(MOD_ID, "unchained"))

    val WOVEN_FATES = registerSoundEvent("woven_fates")
    val WOVEN_FATES_KEY: RegistryKey<JukeboxSong?>? =
        RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(MOD_ID, "woven_fates"))

    val YATTA = registerSoundEvent("yatta")
    val YATTA_KEY: RegistryKey<JukeboxSong?>? =
        RegistryKey.of(RegistryKeys.JUKEBOX_SONG, Identifier.of(MOD_ID, "yatta"))

    fun initialise() {

    }


}