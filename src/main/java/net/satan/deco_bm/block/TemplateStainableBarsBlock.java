package net.satan.deco_bm.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;

import net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntity;
import net.satan.deco_bm.block.util.StainableCommon;

import org.jetbrains.annotations.Nullable;

public class TemplateStainableBarsBlock extends IronBarsBlock implements EntityBlock {
    public static final BooleanProperty IS_STAINED = BooleanProperty.create("is_stained");

    public TemplateStainableBarsBlock (Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(IS_STAINED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(IS_STAINED);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos p_153215_, BlockState p_153216_) {
        return new TemplateStainableBarsBlockEntity(p_153215_, p_153216_);
    }

    @Override
    public void onPlace(BlockState p_60566_, Level level, BlockPos pos, BlockState p_60569_, boolean p_60570_) {
        level.scheduleTick(pos, this, 1);
        super.onPlace(p_60566_, level, pos, p_60569_, p_60570_);
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource rand) {
        StainableCommon.tick(state, level, pos, rand);
        level.scheduleTick(pos, this, 20);
        super.tick(state, level, pos, rand);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        if(state.getValue(IS_STAINED)){
            if(level.getBlockEntity(currentPos) instanceof TemplateStainableBarsBlockEntity bars){
                BlockState state1 = super.updateShape(state, facing, facingState, level, currentPos, facingPos);
                bars.setPane(bars.getPane().getBlock().withPropertiesOf(state1));
            }
        }
        return super.updateShape(state, facing, facingState, level, currentPos, facingPos);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
        InteractionResult result = StainableCommon.use(state, level, pos, entity, hand, hit);
        if(result != null) return result;
        return super.use(state, level, pos, entity, hand, hit);
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
        super.neighborChanged(state, level, pos, neighborBlock, fromPos, moving);
        StainableCommon.neighborChanged(state, level, pos, neighborBlock, fromPos, moving);
    }

    @Override
    public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, boolean willHarvest, FluidState fluid) {
        StainableCommon.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
        return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
    }

    @Override
    public RenderShape getRenderShape(BlockState p_60550_) {
        return RenderShape.MODEL;
    }

    //NOTE: NEVER FUCKING FORGET TO SYNC SERVER AND CLINET AS THEY ARE IDIOTICALLY ILL DICKHEADS
    @Nullable
    @Override
    public float[] getBeaconColorMultiplier(BlockState state, LevelReader level, BlockPos pos, BlockPos beaconPos) {
        float[] result = StainableCommon.getBeaconColorMultiplier(state, level, pos, beaconPos);
        if(result != null) return result;
        return super.getBeaconColorMultiplier(state, level, pos, beaconPos);
    }

}