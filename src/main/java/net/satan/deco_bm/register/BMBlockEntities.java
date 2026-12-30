package net.satan.deco_bm.register;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntity;
import net.satan.deco_bm.satans_deco_bm;

public class BMBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, satans_deco_bm.MODID);

    public static final RegistryObject<BlockEntityType<TemplateStainableBarsBlockEntity>> TEMPLATE_STAINABLE_BARS_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("template_stainable_bars_block_entity",
                    () -> {
                        return BlockEntityType.Builder.of(TemplateStainableBarsBlockEntity::new,
                          BMBlocks.formBarsBlockList().toArray(Block[]::new))
                        //BMBlocks.IRON_BARS0.get())
                                .build(null);
                    });

    public static void register (IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}