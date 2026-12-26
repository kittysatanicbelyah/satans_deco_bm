package net.satan.deco_bm.datagen.loot;

import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

import net.minecraftforge.registries.RegistryObject;

import net.satan.deco_bm.register.BMBlocks;

import java.util.List;
import java.util.Set;

public class BMBlockLootTables extends BlockLootSubProvider {
    public BMBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        //loot tables go here
        for(List<RegistryObject<Block>> list : BMBlocks.BARS) for(RegistryObject<Block> block : list) if(!block.getId().getPath().equals("iron_bars")) this.dropSelf(block.get());
        for(List<RegistryObject<Block>> list : BMBlocks.PANELS) for(RegistryObject<Block> block : list) this.dropSelf(block.get());
        this.dropOther(BMBlocks.IRON_BARS0.get(), Items.IRON_BARS);
        //loot tables end here
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return BMBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }

}