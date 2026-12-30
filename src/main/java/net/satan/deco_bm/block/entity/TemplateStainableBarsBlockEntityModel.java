package net.satan.deco_bm.block.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.state.BlockState;

import net.minecraftforge.client.ChunkRenderTypeSet;
import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.client.model.data.ModelData;

import net.satan.deco_bm.register.BMBlocks;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static net.satan.deco_bm.block.TemplateStainableBarsBlock.IS_STAINED;
import static net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntity.STAINED_GLASS_BARS;

//This shit is so ass
//credits to bigenergy for methods references and fightZFighting method in this class: https://github.com/bigenergy/windowlogging-renewed/tree/master
public class TemplateStainableBarsBlockEntityModel extends BakedModelWrapper<BakedModel> {
    private static final BlockRenderDispatcher DISPATCHER = Minecraft.getInstance().getBlockRenderer();

    //all that differ in cases of different quads, some rendering majucks i don't quite understand :d
    private record GlassKey(BlockState state, @Nullable Direction side, @Nullable RenderType renderType) {}

    private final Map<GlassKey, List<BakedQuad>> glassCache = new ConcurrentHashMap<>();

    public TemplateStainableBarsBlockEntityModel(BakedModel original) {
        super(original);
    }

    //Disclosure: this method and glassCache thing was partially made by Deepseek.
    private List<BakedQuad> getGlassQuads(BlockState glassState, @Nullable Direction side, RandomSource rand, @Nullable RenderType renderType,
                                          BlockPos pos, Level level) {
        GlassKey key = new GlassKey(glassState, side, renderType);

        List<BakedQuad> cached = glassCache.get(key);
        if (cached != null) {
            return cached;
        }

        BakedModel model = DISPATCHER.getBlockModel(glassState);
        ModelData modelData = model.getModelData(level, pos, glassState, ModelData.EMPTY);
        //System.out.println(glassState.toString() + " " + side + " " + rand + " " + renderType);

        List<BakedQuad> quads = new ArrayList<>();
        model.getQuads(glassState, side, rand, ModelData.EMPTY, renderType).forEach(bakedQuad -> {
            fightZfighting(bakedQuad);
            quads.add(bakedQuad);
        });
        List<BakedQuad> result = List.copyOf(quads);

        glassCache.putIfAbsent(key, result);
        return result;
    }

    //Disclosure: this method was partially made by Deepseek (but first half is mine).
    @Override
    @Nonnull
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand,
                                    @NotNull ModelData data, @Nullable RenderType renderType) {
        if(state == null) return super.getQuads(state, side, rand, data, renderType);
        BlockState barsState = state.getBlock() == BMBlocks.IRON_BARS0.get() ? Blocks.IRON_BARS.withPropertiesOf(state) : state;

        TemplateStainableBarsBlockEntity bars = data.get(STAINED_GLASS_BARS);
        if (bars == null) return super.getQuads(barsState, side, rand, data, renderType);

        BakedModel model = DISPATCHER.getBlockModel(barsState);

        List<BakedQuad> quads = new ArrayList<>();
       // String a = "";
        if (renderType == RenderType.cutoutMipped()) {
            List<BakedQuad> baseQuads = model.getQuads(barsState, side, rand, ModelData.EMPTY, renderType);
           // a = "cutoutMipped call, side=" + side + ", baseQuads=" + baseQuads.size();
           // System.out.println(a);
            quads.addAll(baseQuads);
        }

        if (!state.getValue(IS_STAINED)) return quads;

        BlockState pane = bars.getPane();
        RenderType paneType = pane.getBlock() instanceof StainedGlassPaneBlock ? RenderType.translucent() : RenderType.cutoutMipped();

        if (renderType == paneType) {
            BlockPos pos = bars.getBlockPos();
            Level level = bars.getLevel();
            if (level != null) {
               // System.out.println("glass: " + a);
                quads.addAll(getGlassQuads(pane, side, rand, renderType, pos, level));
            }
        }

        return quads;
    }

    private static void fightZfighting(BakedQuad q) {
        int[] data = q.getVertices();
        Vec3i vec = q.getDirection().getNormal();
        int dirX = vec.getX();
        int dirY = vec.getY();
        int dirZ = vec.getZ();
        for (int i = 0; i < 4; ++i) {
            int j = data.length / 4 * i;
            float x = Float.intBitsToFloat(data[j]);
            float y = Float.intBitsToFloat(data[j + 1]);
            float z = Float.intBitsToFloat(data[j + 2]);
            double offset = q.getDirection().getAxis().choose(x, y, z);

            if (offset < 1 / 1024d || offset > 1023 / 1024d) {
                data[j] = Float.floatToIntBits(x - 1 / 512f * dirX);
                data[j + 1] = Float.floatToIntBits(y - 1 / 512f * dirY);
                data[j + 2] = Float.floatToIntBits(z - 1 / 512f * dirZ);
            }
        }
    }

    @Override
    public ChunkRenderTypeSet getRenderTypes(@NotNull BlockState state, @NotNull RandomSource rand, @NotNull ModelData data) {
        ChunkRenderTypeSet base = ChunkRenderTypeSet.of(RenderType.cutoutMipped());

        if (state == null || !state.getValue(IS_STAINED)) return base;

        TemplateStainableBarsBlockEntity bars = data.get(STAINED_GLASS_BARS);
        if (bars == null) return base;

        //bars are supposed to be cutout_mipped but it can get annoying in the future so cutuout_mipped is present here too
        //Btw bigenergy guy i credited earlier has a rendering bug in his mod when paired with optimization mods. Its probably because of lack of this method i.e. everything was rendering in same way.
        BlockState pane = bars.getPane();
        if (pane.getBlock() instanceof StainedGlassPaneBlock) {
            return ChunkRenderTypeSet.union(base, ChunkRenderTypeSet.of(RenderType.translucent()));
        } else if(pane.getBlock() instanceof IronBarsBlock) {
            return ChunkRenderTypeSet.union(base, ChunkRenderTypeSet.of(RenderType.cutoutMipped()));
        }

        return base;
    }

}
