package com.yenibaslangic;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, YeniBaslangic.MOD_ID);

    public static final RegistryObject<Block> ZINC_ORE = ore("zinc_ore", false);
    public static final RegistryObject<Block> DEEPSLATE_ZINC_ORE = ore("deepslate_zinc_ore", true);
    public static final RegistryObject<Block> TIN_ORE = ore("tin_ore", false);
    public static final RegistryObject<Block> DEEPSLATE_TIN_ORE = ore("deepslate_tin_ore", true);

    private static RegistryObject<Block> ore(String name, boolean deepslate) {
        RegistryObject<Block> block = BLOCKS.register(name, () -> new DropExperienceBlock(
                BlockBehaviour.Properties.copy(deepslate ? Blocks.DEEPSLATE_IRON_ORE : Blocks.IRON_ORE),
                UniformInt.of(0, 2)));
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }
}
