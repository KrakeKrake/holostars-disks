package org.krake.holostar_disks

import net.fabricmc.api.ModInitializer

class Holostar_disks : ModInitializer {
    companion object {
        const val MOD_ID = "holostar_disks"
    }
    override fun onInitialize() {
        HolostarItems.initialise()
        HolostarSounds.initialise()
    }
}
