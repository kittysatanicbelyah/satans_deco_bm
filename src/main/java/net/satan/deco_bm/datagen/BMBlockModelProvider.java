package net.satan.deco_bm.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.BlockModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

import net.satan.deco_bm.datagen.util.BMSupGen;
import net.satan.deco_bm.register.BMBlocks;
import net.satan.deco_bm.satans_deco_bm;

import java.util.Arrays;
import java.util.List;


public class BMBlockModelProvider extends BlockModelProvider {
    public BMBlockModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, satans_deco_bm.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
     //blocks go here
            //bars
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS);
       // barsNonstraightNoCapModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS1);
      //  barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS2);
      //  barsUNoCapModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS3);
      //  barsVModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS4);
      //  barsUModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS5);
       // barsVModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS6);
       // barsReverseUNoCapModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS7);
       // barsReverseVModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS8);
       // barsReverseUModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS9);
       // barsReverseVModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS10);
       // barsNonstraightNoCapModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS11);
      //  barsUModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS13);
       // barsReverseUModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS12);
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS14);
      //  barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS15);
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS16);
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS17);
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS18);
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS19);
       // barsNonstraightNoCapModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS20);
      //  barsNonstraightNoCapModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS21);
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS22);
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS23);
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS24);
      //  barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS26);
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS27);
       // barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS28);
      //  barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS30);
      //  barsModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS33);
      //  barsNoCapModels(BMBlocks.WAXED_OXIDIZED_COPPER_BARS34);


        for(List<RegistryObject<Block>> list : BMBlocks.BARS) for (int i=0; i<list.size(); i++) {
            if (!list.get(i).getId().getPath().equals("iron_bars")) {
                if (i == 1 || i == 11 || i == 20 || i == 21) {barsNonstraightNoCapModels(list.get(i));
                } else if (i == 3) {barsUNoCapModels(list.get(i));
                } else if (i == 4 || i == 6) {barsVModels(list.get(i));
                } else if (i == 5 || i == 13) {barsUModels(list.get(i));
                } else if (i == 7) {barsReverseUNoCapModels(list.get(i));
                } else if (i == 8 || i == 10) {barsReverseVModels(list.get(i));
                } else if (i == 9 || i == 12) {barsReverseUModels(list.get(i));
                } else if (i == 30) {barsNoCapModels(list.get(i));
                } else {barsModels(list.get(i));
                }
            }
        }

        //panels
        for(List<RegistryObject<Block>> list : BMBlocks.PANELS) for (RegistryObject<Block> block : list) panelModels(block);
        //blocks end here
    }
    //registry objects

    private BlockModelBuilder barsModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().toString();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);

        ResourceLocation bars = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath());
        ResourceLocation edge = ResourceLocation.fromNamespaceAndPath(mId, blockId);
        for (BlockModelBuilder blockModelBuilder : Arrays.asList(barsPost(name, bars, edge),
                barsPostEnds(name, bars, edge),
                barsSide(name, bars, bars, edge),
                barsSideAlt(name, bars, bars, edge),
                barsCap(name, bars, edge, edge),
                barsCapAlt(name, bars, edge, edge))) {
            return blockModelBuilder;
        }
        return null;
    }

    private BlockModelBuilder barsNoCapModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().toString();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);

        ResourceLocation bars = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath());
        ResourceLocation edge = ResourceLocation.fromNamespaceAndPath(mId, blockId);
        for (BlockModelBuilder blockModelBuilder : Arrays.asList(barsPost(name, bars, edge),
                barsPostEnds(name, bars, edge),
                barsSide(name, bars, bars, edge),
                barsSideAlt(name, bars, bars, edge))) {
            return blockModelBuilder;
        }
        return null;
    }

    private BlockModelBuilder barsNonstraightNoCapModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().toString();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);

        ResourceLocation bars = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath());
        ResourceLocation edge = ResourceLocation.fromNamespaceAndPath(mId, blockId);
        for (BlockModelBuilder blockModelBuilder : Arrays.asList(barsPost(name, bars, edge),
                barsPostEnds(name, bars, edge),
                barsSideNonstraight(name, bars, bars, bars),
                barsSideAltNonstraight(name, bars, bars, bars))) {
            return blockModelBuilder;
        }
        return null;
    }

    private BlockModelBuilder barsNonstraightModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().toString();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);

        ResourceLocation bars = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath());
        ResourceLocation edge = ResourceLocation.fromNamespaceAndPath(mId, blockId);
        for (BlockModelBuilder blockModelBuilder : Arrays.asList(barsPost(name, bars, edge),
                barsPostEnds(name, bars, edge),
                barsSideNonstraight(name, bars, bars, bars),
                barsSideAltNonstraight(name, bars, bars, bars),
                barsCap(name, bars, edge, edge),
                barsCapAlt(name, bars, edge, edge))) {
            return blockModelBuilder;
        }
        return null;
    }

    private BlockModelBuilder barsVModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().toString();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);

        ResourceLocation bars = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath());
        ResourceLocation edge = ResourceLocation.fromNamespaceAndPath(mId, blockId);
        for (BlockModelBuilder blockModelBuilder : Arrays.asList(barsPost(name, bars, edge),
                barsPostEnds(name, bars, edge),
                barsSideV(name, bars, bars, bars),
                barsSideAltV(name, bars, bars, bars),
                barsCap(name, bars, edge, edge),
                barsCapAlt(name, bars, edge, edge))) {
            return blockModelBuilder;
        }
        return null;
    }

    private BlockModelBuilder barsUNoCapModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().toString();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);

        ResourceLocation bars = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath());
        ResourceLocation edge = ResourceLocation.fromNamespaceAndPath(mId, blockId);
        for (BlockModelBuilder blockModelBuilder : Arrays.asList(barsPost(name, bars, edge),
                barsPostEnds(name, bars, edge),
                barsSideU(name, bars, bars, edge),
                barsSideAltU(name, bars, bars, edge))) {
            return blockModelBuilder;
        }
        return null;
    }

    private BlockModelBuilder barsReverseVModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().toString();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);

        ResourceLocation bars = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath());
        ResourceLocation edge = ResourceLocation.fromNamespaceAndPath(mId, blockId);
        for (BlockModelBuilder blockModelBuilder : Arrays.asList(barsPost(name, bars, edge),
                barsPostEnds(name, bars, edge),
                barsSideReverseV(name, bars, bars, bars),
                barsSideAltReverseV(name, bars, bars, bars),
                barsCap(name, bars, edge, edge),
                barsCapAlt(name, bars, edge, edge))) {
            return blockModelBuilder;
        }
        return null;
    }

    private BlockModelBuilder barsReverseUNoCapModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().toString();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);

        ResourceLocation bars = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath());
        ResourceLocation edge = ResourceLocation.fromNamespaceAndPath(mId, blockId);
        for (BlockModelBuilder blockModelBuilder : Arrays.asList(barsPost(name, bars, edge),
                barsPostEnds(name, bars, edge),
                barsSideReverseU(name, bars, bars, edge),
                barsSideAltReverseU(name, bars, bars, edge))) {
            return blockModelBuilder;
        }
        return null;
    }

    private BlockModelBuilder barsUModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().toString();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);

        ResourceLocation bars = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath());
        ResourceLocation edge = ResourceLocation.fromNamespaceAndPath(mId, blockId);
        for (BlockModelBuilder blockModelBuilder : Arrays.asList(barsPost(name, bars, edge),
                barsPostEnds(name, bars, edge),
                barsSideU(name, bars, bars, edge),
                barsSideAltU(name, bars, bars, edge),
                barsCap(name, bars, edge, edge),
                barsCapAlt(name, bars, edge, edge))) {
            return blockModelBuilder;
        }
        return null;
    }

    private BlockModelBuilder barsReverseUModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().toString();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);

        ResourceLocation bars = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath());
        ResourceLocation edge = ResourceLocation.fromNamespaceAndPath(mId, blockId);
        for (BlockModelBuilder blockModelBuilder : Arrays.asList(barsPost(name, bars, edge),
                barsPostEnds(name, bars, edge),
                barsSideReverseU(name, bars, bars, edge),
                barsSideAltReverseU(name, bars, bars, edge),
                barsCap(name, bars, edge, edge),
                barsCapAlt(name, bars, edge, edge))) {
            return blockModelBuilder;
        }
        return null;
    }

    private BlockModelBuilder panelModels(RegistryObject<Block> block) {
        assert block.getId() != null;
        String name = block.getId().getPath();
        if (block.getId().getPath().contains("waxed_")) block = BMSupGen.getBMNonWaxed(block);
        ResourceLocation texture1 = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + BMSupGen.getPanelTexture(block,0));
        ResourceLocation texture2 = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + BMSupGen.getPanelTexture(block,1));
        ResourceLocation texture3 = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + BMSupGen.getPanelTexture(block,2));
        ResourceLocation texture4 = ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + BMSupGen.getPanelTexture(block,3));

        for (BlockModelBuilder blockModelBuilder : Arrays.asList(panelRot0(name, texture1, texture1),
                panelRot1(name, texture2, texture2),
                panelRot2(name, texture3, texture3),
                panelRot3(name, texture4, texture4))) {
            return blockModelBuilder;
        }
        return null;
    }

    //models

    public BlockModelBuilder barsPost(String name, ResourceLocation particle, ResourceLocation bars) {
        return withExistingParent(name + "_post", ResourceLocation.withDefaultNamespace("block/iron_bars_post"))
                .texture("particle", particle)
                .texture("bars", bars).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsPostEnds(String name, ResourceLocation particle, ResourceLocation edge) {
        return withExistingParent(name + "_post_ends", ResourceLocation.withDefaultNamespace("block/iron_bars_post_ends"))
                .texture("particle", particle)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSide(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side", ResourceLocation.withDefaultNamespace("block/iron_bars_side"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideAlt(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side_alt", ResourceLocation.withDefaultNamespace("block/iron_bars_side_alt"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsCap(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_cap", ResourceLocation.withDefaultNamespace("block/iron_bars_cap"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsCapAlt(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_cap_alt", ResourceLocation.withDefaultNamespace("block/iron_bars_cap_alt"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideNonstraight(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/bars/nonstraight_bars_side"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideAltNonstraight(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side_alt",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/bars/nonstraight_bars_side_alt"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideV(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/bars/v_bars_side"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideAltV(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side_alt",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/bars/v_bars_side_alt"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideReverseV(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/bars/reverse_v_bars_side"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideAltReverseV(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side_alt",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/bars/reverse_v_bars_side_alt"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideU(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/bars/u_bars_side"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideAltU(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side_alt",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/bars/u_bars_side_alt"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideReverseU(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/bars/reverse_u_bars_side"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder barsSideAltReverseU(String name, ResourceLocation particle, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_side_alt",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/bars/reverse_u_bars_side_alt"))
                .texture("particle", particle)
                .texture("bars", bars)
                .texture("edge", edge).renderType("cutout_mipped");
    }

    public BlockModelBuilder panelRot0(String name, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_rotation_0",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/panel/template_panel"))
                .texture("bars", bars)
                .texture("edge", edge)
                .texture("particle", bars).renderType("cutout_mipped");
    }

    public BlockModelBuilder panelRot1(String name, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_rotation_1",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/panel/template_panel"))
                .texture("bars", bars)
                .texture("edge", edge)
                .texture("particle", bars).renderType("cutout_mipped");
    }

    public BlockModelBuilder panelRot2(String name, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_rotation_2",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/panel/template_panel"))
                .texture("bars", bars)
                .texture("edge", edge)
                .texture("particle", bars).renderType("cutout_mipped");
    }

    public BlockModelBuilder panelRot3(String name, ResourceLocation bars, ResourceLocation edge) {
        return withExistingParent(name + "_rotation_3",
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID,"block/panel/template_panel"))
                .texture("bars", bars)
                .texture("edge", edge)
                .texture("particle", bars).renderType("cutout_mipped");
    }
}