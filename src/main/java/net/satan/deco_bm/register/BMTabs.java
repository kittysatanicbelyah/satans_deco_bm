package net.satan.deco_bm.register;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraftforge.registries.RegistryObject;
import net.satan.deco_bm.satans_deco_bm;

import java.util.List;

public class BMTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB_DEFERRED_REGISTER =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, satans_deco_bm.MODID);
//Tabs go here
public static final RegistryObject<CreativeModeTab> BARS_TAB = CREATIVE_MODE_TAB_DEFERRED_REGISTER.register("bars_tab",
        () -> CreativeModeTab.builder().icon(() -> new ItemStack(BMBlocks.GOLD_BARS.get(0).get()))
                .title(Component.translatable("creativetab.bars_tab"))
                .displayItems((ItemDisplayParameters, output) -> {
                    for(List<RegistryObject<Block>> list : BMBlocks.BARS) for (RegistryObject<Block> blockRegistryObject : list) output.accept(blockRegistryObject.get());
                })
                .build());

    public static final RegistryObject<CreativeModeTab> PANELS_TAB = CREATIVE_MODE_TAB_DEFERRED_REGISTER.register("panels_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(BMBlocks.GOLD_PANELS.get(2).get()))
                    .title(Component.translatable("creativetab.panels_tab"))
                    .displayItems((ItemDisplayParameters, output) -> {
                        for(List<RegistryObject<Block>> list : BMBlocks.PANELS) for (RegistryObject<Block> blockRegistryObject : list) output.accept(blockRegistryObject.get());
                    })
                    .build());


    //Tabs end here
    public static void register (IEventBus eventBus) {
        CREATIVE_MODE_TAB_DEFERRED_REGISTER.register(eventBus);
    }
}
