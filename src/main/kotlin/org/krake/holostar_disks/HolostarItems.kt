package org.krake.holostar_disks

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents.ModifyEntries
import net.minecraft.component.type.TooltipDisplayComponent
import net.minecraft.item.Item
import net.minecraft.item.ItemGroups
import net.minecraft.item.ItemStack
import net.minecraft.item.tooltip.TooltipType
import net.minecraft.registry.Registries
import net.minecraft.registry.Registry
import net.minecraft.registry.RegistryKey
import net.minecraft.registry.RegistryKeys
import net.minecraft.text.Text
import net.minecraft.util.Formatting
import net.minecraft.util.Identifier
import org.krake.holostar_disks.Holostar_disks.Companion.MOD_ID
import java.util.function.Consumer
import java.util.function.Function

class MusicDiscItem(settings: Item.Settings?) : Item(settings) {
    override fun getName(stack: ItemStack?): Text? {
        return super.getName(stack).copy().formatted(Formatting.YELLOW)
    }
}

object HolostarItems {
    fun register(name: String, itemFactory: Function<Item.Settings?, Item?>, settings: Item.Settings): Item {
        val itemKey = RegistryKey.of<Item?>(RegistryKeys.ITEM, Identifier.of(MOD_ID, name))
        val item = itemFactory.apply(settings.registryKey(itemKey))
        return Registry.register<Item, Item>(Registries.ITEM, itemKey, item)
    }

    val SUSPICIOUS_SUBSTANCE: Item =
        register("suspicious_substance", Function { settings: Item.Settings? -> Item(settings) }, Item.Settings())


    val ALWAYS_TIED_MUSIC_DISC: Item =
        register("always_tied", Function { settings: Item.Settings? -> MusicDiscItem(settings) },
            Item.Settings().jukeboxPlayable(HolostarSounds.ALWAYS_TIED_KEY).maxCount(1))

    val BLOODHOUNDS_MUSIC_DISC: Item =
        register("bloodhounds", Function { settings: Item.Settings? -> MusicDiscItem(settings) },
            Item.Settings().jukeboxPlayable(HolostarSounds.BLOODHOUNDS_KEY).maxCount(1))

    val FLEX_MUSIC_DISC: Item =
        register("flex", Function { settings: Item.Settings? -> MusicDiscItem(settings) },
            Item.Settings().jukeboxPlayable(HolostarSounds.FLEX_KEY).maxCount(1))

    val TAKEEM_DOWN_MUSIC_DISC: Item =
        register("takeem_down", Function { settings: Item.Settings? -> MusicDiscItem(settings) },
            Item.Settings().jukeboxPlayable(HolostarSounds.TAKEEM_DOWN_KEY).maxCount(1))

    val TOP_OF_THE_WORLD_MUSIC_DISC: Item =
        register("top_of_the_world", Function { settings: Item.Settings? -> MusicDiscItem(settings) },
            Item.Settings().jukeboxPlayable(HolostarSounds.TOP_OF_THE_WORLD_KEY).maxCount(1))

    val UNCHAINED_MUSIC_DISC: Item =
        register("unchained", Function { settings: Item.Settings? -> MusicDiscItem(settings) },
            Item.Settings().jukeboxPlayable(HolostarSounds.UNCHAINED_KEY).maxCount(1))

    val WOVEN_FATES_MUSIC_DISC: Item =
        register("woven_fates", Function { settings: Item.Settings? -> MusicDiscItem(settings) },
            Item.Settings().jukeboxPlayable(HolostarSounds.WOVEN_FATES_KEY).maxCount(1))

    val YATTA_MUSIC_DISC: Item =
        register("yatta", Function { settings: Item.Settings? -> MusicDiscItem(settings) },
            Item.Settings().jukeboxPlayable(HolostarSounds.YATTA_KEY).maxCount(1))

    fun initialise() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup!!.add(ALWAYS_TIED_MUSIC_DISC) })
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup!!.add(BLOODHOUNDS_MUSIC_DISC) })
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup!!.add(FLEX_MUSIC_DISC) })
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup!!.add(TAKEEM_DOWN_MUSIC_DISC) })
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup!!.add(TOP_OF_THE_WORLD_MUSIC_DISC) })
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup!!.add(UNCHAINED_MUSIC_DISC) })
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup!!.add(WOVEN_FATES_MUSIC_DISC) })
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup!!.add(YATTA_MUSIC_DISC) })
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
            .register(ModifyEntries { itemGroup: FabricItemGroupEntries? -> itemGroup!!.add(SUSPICIOUS_SUBSTANCE) })

    }
}