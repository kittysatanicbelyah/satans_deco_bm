package net.satan.deco_bm.datagen;

import net.minecraft.data.PackOutput;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

import net.satan.deco_bm.register.BMBlocks;
import net.satan.deco_bm.satans_deco_bm;

import java.util.List;

public class BMItemModelProvider extends ItemModelProvider {
    public BMItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, satans_deco_bm.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
            //bars
        for(List<RegistryObject<Block>> list : BMBlocks.BARS) for(RegistryObject<Block> block : list) {
            assert block.getId() != null;
            if(!block.getId().getPath().equals("iron_bars")) {
                if (block.getId().getPath().contains("waxed_")) simpleBlockItemWaxed(block);
                else simpleBlockItem(block);
            }
        }
        simpleIronBars(BMBlocks.IRON_BARS0);

            //panel
        for(List<RegistryObject<Block>> list : BMBlocks.PANELS) for(RegistryObject<Block> block : list) {
            assert block.getId() != null;
            if(block.getId().getPath().contains("waxed_")) simpleBlockItemNoLWaxed(block);
            else simpleBlockItemNoL(block);
        }
    }

    private ItemModelBuilder simpleIronBars(RegistryObject<Block> block) {
        assert block.getId() != null;
        return withExistingParent(block.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated"))
                .texture("layer0", ResourceLocation.withDefaultNamespace("block/iron_bars"));
    }

    private ItemModelBuilder simpleBlockItem(RegistryObject<Block> block) {
        assert block.getId() != null;
        return withExistingParent(block.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated"))
                        .texture("layer0", ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath()));
    }

    private ItemModelBuilder simpleBlockItemWaxed(RegistryObject<Block> block) {
        assert block.getId() != null;
        return withExistingParent(block.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated"))
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath()).toString()
                        .replace("waxed_",""));
    }

    private ItemModelBuilder simpleBlockItemNoL(RegistryObject<Block> block) {
        int num1 = (Integer.parseInt(block.getId().getPath().replaceAll("[^\\d]", "")) * 4) - 3;
        String panel1 = block.getId().getPath().replaceAll("[\\dl]", "") + num1;
        return withExistingParent(block.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated"))
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + panel1
                        .replace("l","")));
    }
    private ItemModelBuilder simpleBlockItemNoLWaxed(RegistryObject<Block> block) {
        assert block.getId() != null;
        int num1 = (Integer.parseInt(block.getId().getPath().replaceAll("[^\\d]", "")) * 4) - 3;
        String panel1 = block.getId().getPath().replaceAll("[\\dl]", "") + num1;
        return withExistingParent(block.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated"))
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + panel1
                        .replace("l","").replace("waxed_", "")));
    }
}