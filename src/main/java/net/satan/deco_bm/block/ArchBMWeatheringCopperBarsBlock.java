package net.satan.deco_bm.block;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import net.satan.deco_bm.block.util.BMBarsShapes;
import net.satan.deco_bm.block.util.BMWeatheringCopper;

public class ArchBMWeatheringCopperBarsBlock extends BMWeatheringCopperBarsBlock {
    public final int archVar;
    private final Object2IntMap<BlockState> stateToIndex = new Object2IntOpenHashMap<>();
    protected final VoxelShape[] archCollisionShapeByIndex;


    public ArchBMWeatheringCopperBarsBlock(boolean waxed, BMWeatheringCopper.WeatherState weatherState, Properties properties, int archVariation) {
        super(waxed, weatherState, properties);
        this.archVar = archVariation;
        this.archCollisionShapeByIndex = archVar==0 ? BMBarsShapes.makeArch() : archVar==1 ? BMBarsShapes.makeArchAlt()
        : archVar==2 ? BMBarsShapes.makeReversedArch() : archVar==3 ? BMBarsShapes.makeReversedArchAlt()
        : archVar==4 ? BMBarsShapes.makeStraightHorizontalBars()
        : makeShapes(1,1, 16,16,16);
    }

    public ArchBMWeatheringCopperBarsBlock(BMWeatheringCopper.WeatherState weatherState, Properties properties, int archVariation) {
        super(weatherState, properties);
        this.archVar = archVariation;
        this.archCollisionShapeByIndex = archVar==0 ? BMBarsShapes.makeArch() : archVar==1 ? BMBarsShapes.makeArchAlt()
        : archVar==2 ? BMBarsShapes.makeReversedArch() : archVar==3 ? BMBarsShapes.makeReversedArchAlt()
        : archVar==4 ? BMBarsShapes.makeStraightHorizontalBars()
        : makeShapes(1,1, 16,16,16);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter p_52358_, BlockPos p_52359_, CollisionContext p_52360_) {
        return state.getValue(IS_STAINED) ? super.getCollisionShape(state,p_52358_, p_52359_, p_52360_) : this.archCollisionShapeByIndex[this.getArchIndex(state)];
    }

    public static int indexFor(Direction p_52344_) {
        return 1 << p_52344_.get2DDataValue();
    }

    public int getArchIndex(BlockState p_52364_) {
        return this.stateToIndex.computeIntIfAbsent(p_52364_, (p_52366_) -> {
            int i = 0;
            if (p_52366_.getValue(NORTH)) {
                i |= indexFor(Direction.NORTH);
            }
            if (p_52366_.getValue(EAST)) {
                i |= indexFor(Direction.EAST);
            }
            if (p_52366_.getValue(SOUTH)) {
                i |= indexFor(Direction.SOUTH);
            }
            if (p_52366_.getValue(WEST)) {
                i |= indexFor(Direction.WEST);
            }
            return i;
        });
    }

}
