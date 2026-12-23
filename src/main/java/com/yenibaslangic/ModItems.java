package com.yenibaslangic;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, YeniBaslangic.MOD_ID);

    public static final RegistryObject<Item> RAW_ZINC = simple("raw_zinc");
    public static final RegistryObject<Item> ZINC_INGOT = simple("zinc_ingot");
    public static final RegistryObject<Item> RAW_TIN = simple("raw_tin");
    public static final RegistryObject<Item> TIN_INGOT = simple("tin_ingot");
    public static final RegistryObject<Item> BRONZE_INGOT = simple("bronze_ingot");
    public static final RegistryObject<Item> ZINC_ALLOY_INGOT = simple("zinc_alloy_ingot");

    private static RegistryObject<Item> simple(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }
}
