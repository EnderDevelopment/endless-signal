package com.example.infinitesignal;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {
    public static final Block INFINITE_SIGNAL_BLOCK = registerBlock("infinite_signal_block",
            new InfiniteSignalBlock(BlockBehaviour.Properties.of()
                    .mapColor(net.minecraft.world.item.DyeColor.RED)
                    .strength(3.0f, 6.0f)
                    .sound(SoundType.STONE)));

    private ModBlocks() {
    }

    private static Block registerBlock(String name, Block block) {
        ResourceKey<Block> blockKey =
                ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(InfinitesignalMod.MOD_ID, name));
        ResourceKey<Item> itemKey =
                ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(InfinitesignalMod.MOD_ID, name));
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
        Item item = Registry.register(BuiltInRegistries.ITEM, itemKey,
                new BlockItem(block, new Item.Properties().setId(itemKey)));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.REDSTONE_BLOCKS).register(output -> output.accept(item));
        return block;
    }

    public static void init() {
    }
}
