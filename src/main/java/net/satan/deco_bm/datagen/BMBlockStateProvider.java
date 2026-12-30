package net.satan.deco_bm.datagen;

import net.minecraft.core.Direction;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

import net.minecraftforge.client.model.generators.*;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

import net.satan.deco_bm.block.TemplatePanelBlock;
import net.satan.deco_bm.datagen.util.BMSupGen;
import net.satan.deco_bm.register.BMBlocks;
import net.satan.deco_bm.satans_deco_bm;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class BMBlockStateProvider extends BlockStateProvider {
    public BMBlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, satans_deco_bm.MODID, existingFileHelper);
        this.bmBlockModels = new BMBlockModelProvider(output, existingFileHelper) {
            @Override public CompletableFuture<?> run(CachedOutput cache) { return CompletableFuture.allOf(); }

            @Override protected void registerModels() {}
        };
    }

    private final BMBlockModelProvider bmBlockModels;
//inputs
@Override
    protected void registerStatesAndModels() {
        //bars
    //ALMOST identical to the one in model provider
    for(List<RegistryObject<Block>> list : BMBlocks.BARS) for (int i=0; i<list.size(); i++) {
        if (!list.get(i).getId().getPath().equals("iron_bars")) {
            if (i == 1 || i == 20) {barsNonstraightBlockState(list.get(i));
            } else if (i == 3) {barsUNoCapBlockState(list.get(i));
            } else if (i == 4 || i == 6) {barsVBlockState(list.get(i));
            } else if (i == 5 || i == 13) {barsUBlockState(list.get(i));
            } else if (i == 7) {barsReverseUNoCapBlockState(list.get(i));
            } else if (i == 8 || i == 10) {barsReverseVBlockState(list.get(i));
            } else if (i == 9 || i == 12) {barsReverseUBlockState(list.get(i));
            } else if (i == 30) {barsNoCapBlockState(list.get(i));
            } else if (i == 21 || i==11) { barsNonstraightFalseEndsBlockState(list.get(i));
            } else {barsBlockState(list.get(i));
            }
        }
    }
    vanillaBarsBlockState(BMBlocks.IRON_BARS0);

    //panels
    for (List<RegistryObject<Block>> list : BMBlocks.PANELS) for (RegistryObject<Block> block : list) panelBlockState(block);
}

    private void vanillaBarsBlockState(RegistryObject<Block> block) {
    barsBlock(block.get(),
            new ModelFile.ExistingModelFile(ResourceLocation.withDefaultNamespace("block/iron_bars_post"), this.bmBlockModels.existingFileHelper),
            new ModelFile.ExistingModelFile(ResourceLocation.withDefaultNamespace("block/iron_bars_post_ends"), this.bmBlockModels.existingFileHelper),
            new ModelFile.ExistingModelFile(ResourceLocation.withDefaultNamespace("block/iron_bars_side"), this.bmBlockModels.existingFileHelper),
            new ModelFile.ExistingModelFile(ResourceLocation.withDefaultNamespace("block/iron_bars_side_alt"), this.bmBlockModels.existingFileHelper),
            new ModelFile.ExistingModelFile(ResourceLocation.withDefaultNamespace("block/iron_bars_cap"), this.bmBlockModels.existingFileHelper),
            new ModelFile.ExistingModelFile(ResourceLocation.withDefaultNamespace("block/iron_bars_cap_alt"), this.bmBlockModels.existingFileHelper));
    }

    //inputs manipulation
//default bars. Don't think much about textures. They're set in DecoBlockModProvider currently
    private void barsBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        RegistryObject<Block> wax = block;
        if (block.getId().getPath().contains("waxed_")){
            block = BMSupGen.getBMNonWaxed(block);
            assert block.getId() != null;
        }
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);
        barsBlockInternal(wax.get(), wax.getId().toString(),
            ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath()),
            ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath()),
            ResourceLocation.fromNamespaceAndPath(mId, blockId));

    }
    private void barsBlockInternal(Block block, String baseName,
                                                 ResourceLocation particle, ResourceLocation bars,
                                                 ResourceLocation edge) {
        ModelFile post = bmBlockModels.barsPost(baseName, particle, bars);
        ModelFile postEnds = bmBlockModels.barsPostEnds(baseName, particle, edge);
        ModelFile side = bmBlockModels.barsSide(baseName, particle, bars, edge);
        ModelFile sideAlt = bmBlockModels.barsSideAlt(baseName, particle, bars, edge);
        ModelFile cap = bmBlockModels.barsCap(baseName, particle, bars, edge);
        ModelFile capAlt = bmBlockModels.barsCapAlt(baseName, particle, bars, edge);
        barsBlock(block, post, postEnds, side, sideAlt, cap, capAlt);
    }

    private void barsNoCapBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        RegistryObject<Block> wax = block;
        if (block.getId().getPath().contains("waxed_")){
            block = BMSupGen.getBMNonWaxed(block);
            assert block.getId() != null;
        }
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);
        barsNoCapBlockInternal(wax.get(), wax.getId().toString(),
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath()),
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath()),
                ResourceLocation.fromNamespaceAndPath(mId, blockId));

    }
    private void barsNoCapBlockInternal(Block block, String baseName,
                                   ResourceLocation particle, ResourceLocation bars,
                                   ResourceLocation edge) {
        ModelFile post = bmBlockModels.barsPost(baseName, particle, bars);
        ModelFile postEnds = bmBlockModels.barsPostEnds(baseName, particle, edge);
        ModelFile side = bmBlockModels.barsSide(baseName, particle, bars, edge);
        ModelFile sideAlt = bmBlockModels.barsSideAlt(baseName, particle, bars, edge);
        barsNoCapBlock(block, post, postEnds, side, sideAlt);
    }

    //bars with different side and side_alt UV
    private void barsNonstraightBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        RegistryObject<Block> wax = block;
        if (block.getId().getPath().contains("waxed_")){
            block = BMSupGen.getBMNonWaxed(block);
            assert block.getId() != null;
        }
        String blockId = BMSupGen.BlockIdFilter(block);
        String mId = BMSupGen.ModIdFilter(block);
        barsBlockNonstraightInternal(wax.get(), wax.getId().toString(),
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath()),
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath()),
                ResourceLocation.fromNamespaceAndPath(mId, blockId));

    }
    private void barsBlockNonstraightInternal(Block block, String baseName,
                                   ResourceLocation particle, ResourceLocation bars,
                                   ResourceLocation edge) {
        ModelFile post = bmBlockModels.barsPost(baseName, particle, bars);
        ModelFile postEnds = bmBlockModels.barsPostEnds(baseName, particle, edge);
        ModelFile side = bmBlockModels.barsSideNonstraight(baseName, particle, bars, edge);
        ModelFile sideAlt = bmBlockModels.barsSideAltNonstraight(baseName, particle, bars, edge);
        barsNoCapBlock(block, post, postEnds, side, sideAlt);
    }

    //bars with different side and side_alt UV and false ends
    private void barsNonstraightFalseEndsBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        barsBlockNonstraightFalseEndsInternal(block.get(), block.getId().toString(),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"));

    }
    private void barsBlockNonstraightFalseEndsInternal(Block block, String baseName,
                                              ResourceLocation particle, ResourceLocation bars,
                                              ResourceLocation edge) {
        ModelFile post = bmBlockModels.barsPost(baseName, particle, bars);
        ModelFile postEnds = bmBlockModels.barsPostEnds(baseName, particle, edge);
        ModelFile side = bmBlockModels.barsSideNonstraight(baseName, particle, bars, edge);
        ModelFile sideAlt = bmBlockModels.barsSideAltNonstraight(baseName, particle, bars, edge);
        barsNoCapFalseEndsBlock(block, post, postEnds, side, sideAlt);
    }

    //bars with no lower cap of side and side_alt
    private void barsVBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        barsBlockVInternal(block.get(), block.getId().toString(),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"));

    }
    private void barsBlockVInternal(Block block, String baseName,
                                   ResourceLocation particle, ResourceLocation bars,
                                   ResourceLocation edge) {
        ModelFile post = bmBlockModels.barsPost(baseName, particle, bars);
        ModelFile postEnds = bmBlockModels.barsPostEnds(baseName, particle, edge);
        ModelFile side = bmBlockModels.barsSideV(baseName, particle, bars, edge);
        ModelFile sideAlt = bmBlockModels.barsSideAltV(baseName, particle, bars, edge);
        ModelFile cap = bmBlockModels.barsCap(baseName, particle, bars, edge);
        ModelFile capAlt = bmBlockModels.barsCapAlt(baseName, particle, bars, edge);
        barsBlock(block, post, postEnds, side, sideAlt, cap, capAlt);
    }

    //bars with no lower parts of side and side_alt + false post_ends
    private void barsUBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        barsBlockUInternal(block.get(), block.getId().toString(),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"));

    }
    private void barsBlockUInternal(Block block, String baseName,
                                    ResourceLocation particle, ResourceLocation bars,
                                    ResourceLocation edge) {
        ModelFile post = bmBlockModels.barsPost(baseName, particle, bars);
        ModelFile postEnds = bmBlockModels.barsPostEnds(baseName, particle, edge);
        ModelFile side = bmBlockModels.barsSideU(baseName, particle, bars, edge);
        ModelFile sideAlt = bmBlockModels.barsSideAltU(baseName, particle, bars, edge);
        ModelFile cap = bmBlockModels.barsCap(baseName, particle, bars, edge);
        ModelFile capAlt = bmBlockModels.barsCapAlt(baseName, particle, bars, edge);
        barsFalseEndsBlock(block, post, postEnds, side, sideAlt, cap, capAlt);
    }
    //bars with no cap and cap_alt + no lower parts of side and side_alt + false post_ends
    private void barsUNoCapBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        barsBlockUNoCapInternal(block.get(), block.getId().toString(),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"));
    }
    private void barsBlockUNoCapInternal(Block block, String baseName,
                                    ResourceLocation particle, ResourceLocation bars,
                                    ResourceLocation edge) {
        ModelFile post = bmBlockModels.barsPost(baseName, particle, bars);
        ModelFile postEnds = bmBlockModels.barsPostEnds(baseName, particle, edge);
        ModelFile side = bmBlockModels.barsSideU(baseName, particle, bars, edge);
        ModelFile sideAlt = bmBlockModels.barsSideAltU(baseName, particle, bars, edge);
        barsNoCapFalseEndsBlock(block, post, postEnds, side, sideAlt);
    }

    //bars with no lower cap of side and side_alt and upside down
    private void barsReverseVBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        barsBlockReverseVInternal(block.get(), block.getId().toString(),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"));

    }
    private void barsBlockReverseVInternal(Block block, String baseName,
                                    ResourceLocation particle, ResourceLocation bars,
                                    ResourceLocation edge) {
        ModelFile post = bmBlockModels.barsPost(baseName, particle, bars);
        ModelFile postEnds = bmBlockModels.barsPostEnds(baseName, particle, edge);
        ModelFile side = bmBlockModels.barsSideReverseV(baseName, particle, bars, edge);
        ModelFile sideAlt = bmBlockModels.barsSideAltReverseV(baseName, particle, bars, edge);
        ModelFile cap = bmBlockModels.barsCap(baseName, particle, bars, edge);
        ModelFile capAlt = bmBlockModels.barsCapAlt(baseName, particle, bars, edge);
        barsBlock(block, post, postEnds, side, sideAlt, cap, capAlt);
    }

    //bars with no lower parts of side and side_alt
    private void barsReverseUBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        barsBlockReverseUInternal(block.get(), block.getId().toString(),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"));

    }
    private void barsBlockReverseUInternal(Block block, String baseName,
                                    ResourceLocation particle, ResourceLocation bars,
                                    ResourceLocation edge) {
        ModelFile post = bmBlockModels.barsPost(baseName, particle, bars);
        ModelFile postEnds = bmBlockModels.barsPostEnds(baseName, particle, edge);
        ModelFile side = bmBlockModels.barsSideReverseU(baseName, particle, bars, edge);
        ModelFile sideAlt = bmBlockModels.barsSideAltReverseU(baseName, particle, bars, edge);
        ModelFile cap = bmBlockModels.barsCap(baseName, particle, bars, edge);
        ModelFile capAlt = bmBlockModels.barsCapAlt(baseName, particle, bars, edge);
        barsFalseEndsBlock(block, post, postEnds, side, sideAlt, cap, capAlt);
    }

    //bars with no cap and cap_alt + no lower parts of side and side_alt
    private void barsReverseUNoCapBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        barsBlockReverseUNoCapInternal(block.get(), block.getId().toString(),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"),
                ResourceLocation.withDefaultNamespace("block/iron_bars"));

    }
    private void barsBlockReverseUNoCapInternal(Block block, String baseName,
                                           ResourceLocation particle, ResourceLocation bars,
                                           ResourceLocation edge) {
        ModelFile post = bmBlockModels.barsPost(baseName, particle, bars);
        ModelFile postEnds = bmBlockModels.barsPostEnds(baseName, particle, edge);
        ModelFile side = bmBlockModels.barsSideReverseU(baseName, particle, bars, edge);
        ModelFile sideAlt = bmBlockModels.barsSideAltReverseU(baseName, particle, bars, edge);
        barsNoCapFalseEndsBlock(block, post, postEnds, side, sideAlt);
    }

    //bars models definitions
    private void barsBlock(Block block, ModelFile post, ModelFile postEnds, ModelFile side, ModelFile sideAlt,
                           ModelFile cap, ModelFile capAlt) {
        MultiPartBlockStateBuilder builder = getMultipartBuilder(block).part().modelFile(postEnds).addModel().end()
                .part().modelFile(post).addModel().condition(PipeBlock.SOUTH, false)
                .condition(PipeBlock.NORTH, false).condition(PipeBlock.WEST, false).condition(PipeBlock.EAST, false)
                .end();
        PipeBlock.PROPERTY_BY_DIRECTION.entrySet().forEach(e -> {
            Direction dir = e.getKey();

            if (dir.getAxis().isHorizontal()) {
                boolean alt = dir == Direction.SOUTH;
                builder.part().modelFile(alt || dir == Direction.WEST ? sideAlt : side)
                        .rotationY(dir.getAxis() == Direction.Axis.X ? 90 : 0).addModel()
                        .condition(e.getValue(), true).end()

                        .part().modelFile(alt || dir == Direction.WEST ? capAlt : cap)
                        .rotationY(dir.getAxis() == Direction.Axis.X ? 90 : 0).addModel()
                        .condition(e.getValue(), true)
                        .condition(getOppositeProperty(dir), false)
                        .condition(getLeftProperty(dir), false)
                        .condition(getRightProperty(dir), false);
            }
        });
    }

    private void barsNoCapBlock(Block block, ModelFile post, ModelFile postEnds, ModelFile side, ModelFile sideAlt) {
        MultiPartBlockStateBuilder builder = getMultipartBuilder(block).part().modelFile(postEnds).addModel().end()
                .part().modelFile(post).addModel().condition(PipeBlock.SOUTH, false)
                .condition(PipeBlock.NORTH, false).condition(PipeBlock.WEST, false).condition(PipeBlock.EAST, false)
                .end();
        PipeBlock.PROPERTY_BY_DIRECTION.entrySet().forEach(e -> {
            Direction dir = e.getKey();
            if (dir.getAxis().isHorizontal()) {
                boolean alt = dir == Direction.SOUTH;
                builder.part().modelFile(alt || dir == Direction.WEST ? sideAlt : side)
                        .rotationY(dir.getAxis() == Direction.Axis.X ? 90 : 0).addModel()
                        .condition(e.getValue(), true).end();
            }
        });
    }

    private void barsNoCapFalseEndsBlock(Block block, ModelFile post, ModelFile postEnds, ModelFile side, ModelFile sideAlt) {
        MultiPartBlockStateBuilder builder = getMultipartBuilder(block).part().modelFile(postEnds).addModel()
                .condition(PipeBlock.SOUTH, false).condition(PipeBlock.NORTH, false)
                .condition(PipeBlock.WEST, false).condition(PipeBlock.EAST, false)
                .end()

                .part().modelFile(post).addModel().condition(PipeBlock.SOUTH, false)
                .condition(PipeBlock.NORTH, false).condition(PipeBlock.WEST, false).condition(PipeBlock.EAST, false)
                .end();
        PipeBlock.PROPERTY_BY_DIRECTION.entrySet().forEach(e -> {
            Direction dir = e.getKey();
            if (dir.getAxis().isHorizontal()) {
                boolean alt = dir == Direction.SOUTH;
                builder.part().modelFile(alt || dir == Direction.WEST ? sideAlt : side)
                        .rotationY(dir.getAxis() == Direction.Axis.X ? 90 : 0).addModel()
                        .condition(e.getValue(), true).end();
            }
        });
    }

    private void barsFalseEndsBlock(Block block, ModelFile post, ModelFile postEnds, ModelFile side, ModelFile sideAlt,
                                    ModelFile cap, ModelFile capAlt) {
        MultiPartBlockStateBuilder builder = getMultipartBuilder(block).part().modelFile(postEnds).addModel()
                .condition(PipeBlock.SOUTH, false).condition(PipeBlock.NORTH, false)
                .condition(PipeBlock.WEST, false).condition(PipeBlock.EAST, false)
                .end()

                .part().modelFile(post).addModel().condition(PipeBlock.SOUTH, false)
                .condition(PipeBlock.NORTH, false).condition(PipeBlock.WEST, false).condition(PipeBlock.EAST, false)
                .end();
        PipeBlock.PROPERTY_BY_DIRECTION.entrySet().forEach(e -> {
            Direction dir = e.getKey();
            if (dir.getAxis().isHorizontal()) {
                boolean alt = dir == Direction.SOUTH;
                builder.part().modelFile(alt || dir == Direction.WEST ? sideAlt : side)
                        .rotationY(dir.getAxis() == Direction.Axis.X ? 90 : 0).addModel()
                        .condition(e.getValue(), true).end()

                        .part().modelFile(alt || dir == Direction.WEST ? capAlt : cap)
                        .rotationY(dir.getAxis() == Direction.Axis.X ? 90 : 0).addModel()
                        .condition(e.getValue(), true)
                        .condition(getOppositeProperty(dir), false)
                        .condition(getLeftProperty(dir), false)
                        .condition(getRightProperty(dir), false);
            }
        });
    }

    //default panels. Dont think much about textures just make sure they actually exist. In actuality they're set in DecoBlockModelProvider
    private void panelBlockState(RegistryObject<Block> block) {
        assert block.getId() != null;
        RegistryObject<Block> wax = block;
        if (block.getId().getPath().contains("waxed_")){
            block = BMSupGen.getBMNonWaxed(block);
            assert block.getId() != null;
        }
        panelBlockInternal(wax.get(), wax.getId().toString(),
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath().replace("l", "")),
                ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, "block/" + block.getId().getPath().replace("l", "")));
    }
    private void panelBlockInternal(Block block, String baseName,
                                    ResourceLocation bars, ResourceLocation edge) {
        ModelFile rot0 = bmBlockModels.panelRot0(baseName, bars, edge);
        ModelFile rot1 = bmBlockModels.panelRot1(baseName, bars, edge);
        ModelFile rot2 = bmBlockModels.panelRot2(baseName, bars, edge);
        ModelFile rot3 = bmBlockModels.panelRot3(baseName, bars, edge);
        panelBlock(block, rot0, rot1, rot2, rot3);
        }
        private void panelBlock (Block block, ModelFile rot0, ModelFile rot1, ModelFile rot2, ModelFile rot3){
            getVariantBuilder(block).forAllStates(state -> {
                            int YRot = 0;
                                if (state.getValue(BlockStateProperties.HORIZONTAL_AXIS) == Direction.Axis.Z) YRot = 270;
                            ModelFile model = rot0;
                              if (state.getValue(TemplatePanelBlock.ROTATION) == 1) {model = rot1;}
                              if (state.getValue(TemplatePanelBlock.ROTATION) == 2) {model = rot2;}
                              if (state.getValue(TemplatePanelBlock.ROTATION) == 3) {model = rot3;}
                              return ConfiguredModel.builder()
                                      .modelFile(model)
                                      .rotationY(YRot)
                                      .build();
        });
}

    //supply methods
BooleanProperty getOppositeProperty (Direction dir){return PipeBlock.PROPERTY_BY_DIRECTION.get(dir.getOpposite());}

BooleanProperty getLeftProperty (Direction dir){return PipeBlock.PROPERTY_BY_DIRECTION.get(dir.getCounterClockWise());}

BooleanProperty getRightProperty (Direction dir){return PipeBlock.PROPERTY_BY_DIRECTION.get(dir.getClockWise());}


}