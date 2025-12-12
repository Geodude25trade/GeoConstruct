package net.geodude25trade.geoconstruct.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.geodude25trade.geoconstruct.GeoConstruct;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item RAW_DARK_ORE = registerItem("raw_dark_ore", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(GeoConstruct.MOD_ID, name), item);
    }

    public static void registerModItems() {
        GeoConstruct.LOGGER.info("Registering mod items for " + GeoConstruct.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(RAW_DARK_ORE);
        });
    }
}
