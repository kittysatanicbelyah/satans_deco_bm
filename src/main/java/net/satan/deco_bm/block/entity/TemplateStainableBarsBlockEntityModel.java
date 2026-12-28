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
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.state.BlockState;

import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.client.model.data.ModelData;

import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static net.satan.deco_bm.block.TemplateStainableBarsBlock.IS_STAINED;
import static net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntity.STAINED_GLASS_BARS;

//credits to bigenergy for methods references and fightZFighting method in this class: https://github.com/bigenergy/windowlogging-renewed/tree/master
public class TemplateStainableBarsBlockEntityModel extends BakedModelWrapper<BakedModel> {
    private static final BlockRenderDispatcher DISPATCHER = Minecraft.getInstance().getBlockRenderer();

    //all that differ in cases of different quads, some rendering majucks i don't quite understand :d
    private record GlassKey(BlockState state, Direction side, RenderType renderType) {}

    private final Map<GlassKey, List<BakedQuad>> glassCache = new HashMap<>();

    public TemplateStainableBarsBlockEntityModel(BakedModel original) {
        super(original);
    }

    private List<BakedQuad> getGlassQuads(BlockState glassState, Direction side, RandomSource rand, RenderType renderType,
                                          BlockPos pos, Level level) {
        GlassKey key = new GlassKey(glassState, side, renderType);
        BakedModel model = DISPATCHER.getBlockModel(glassState);
        ModelData modelData = model.getModelData(level, pos, glassState, ModelData.EMPTY);
        return glassCache.computeIfAbsent(key, k -> {
            List<BakedQuad> quads = new ArrayList<>();
            model.getQuads(glassState, side, rand, modelData, renderType).forEach(bakedQuad -> {
               // fightZfighting(bakedQuad);
                quads.add(bakedQuad);
            });
            return List.copyOf(quads);
        });
    }

    @Override
    @Nonnull
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, @NotNull RandomSource rand,
                                    @NotNull ModelData data, @Nullable RenderType renderType) {
        List<BakedQuad> quads = new ArrayList<>();
        quads.addAll(originalModel.getQuads(state, side, rand, data, RenderType.cutoutMipped()));

        if(state == null || state.getValue(IS_STAINED)) return quads;

        TemplateStainableBarsBlockEntity bars = data.get(STAINED_GLASS_BARS);
        if (bars == null) return quads;

        BlockState windowState = bars.getPane();
        RenderType glassRenderType = windowState.getBlock() instanceof StainedGlassPaneBlock ? RenderType.translucent() : RenderType.cutoutMipped();

        BlockPos pos = bars.getBlockPos();
        Level level = bars.getLevel();
        if(level == null) return quads;

        quads.addAll(getGlassQuads(windowState, side, rand, glassRenderType, pos, level));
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
}
