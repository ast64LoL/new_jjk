package com.ultimatesorcery.jjk.registry;

import com.ultimatesorcery.jjk.UltimateSorcery;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item CURSED_TALISMAN = register("cursed_talisman", new Item(new Item.Settings().maxCount(1)));
    private static Item register(String name, Item item) { return Registry.register(Registries.ITEM, new Identifier(UltimateSorcery.MOD_ID, name), item); }
    public static void register() { UltimateSorcery.LOGGER.info("Registering Ultimate Sorcery items"); }
}
