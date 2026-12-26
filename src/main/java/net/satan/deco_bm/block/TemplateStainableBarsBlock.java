package net.satan.deco_bm.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;

import net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntity;
import net.satan.deco_bm.register.BMBlocks;
import net.satan.deco_bm.register.BMTags;

import org.jetbrains.annotations.Nullable;

public class TemplateStainableBarsBlock extends IronBarsBlock implements EntityBlock, BeaconBeamBlock {
    public static final BooleanProperty IS_STAINED = BooleanProperty.create("is_stained");

    private DyeColor color = DyeColor.WHITE;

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
    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        if (state.getBlock().equals(BMBlocks.IRON_BARS0.get()) && !state.getValue(IS_STAINED)) {
        level.setBlock(currentPos, Blocks.IRON_BARS.withPropertiesOf(state), 3);
        }
        if(state.getValue(IS_STAINED)){
            if(level.getBlockEntity(currentPos) instanceof TemplateStainableBarsBlockEntity bars){
                BlockState state1 = super.updateShape(state, facing, facingState, level, currentPos, facingPos).setValue(WATERLOGGED, false);
                bars.setPane(bars.getPane().getBlock().withPropertiesOf(state1));
            }
        }
        return super.updateShape(state, facing, facingState, level, currentPos, facingPos);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide) {
            if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
                bars.setPane(bars.getPane().getBlock().withPropertiesOf(state));

                if (entity.getMainHandItem().is(BMTags.BMItems.PANES_TO_STAIN_BARS)) {
                    ItemStack item = entity.getMainHandItem();
                    if (Block.byItem(item.getItem()) instanceof IronBarsBlock) {
                        if(state.getValue(IS_STAINED)) {
                          level.addFreshEntity(paneToDrop(level, pos, bars.getPane().getBlock()));
                        } else level.setBlock(pos, state.setValue(IS_STAINED, true), 3);

                        bars.setPane(Block.byItem(item.getItem()).withPropertiesOf(state));
                        return InteractionResult.SUCCESS;
                    }

                } else if (entity.getMainHandItem().isEmpty() && entity.isShiftKeyDown()) {
                    if(state.getValue(IS_STAINED)) {
                        level.addFreshEntity(paneToDrop(level, pos, bars.getPane().getBlock()));
                        level.setBlock(pos, state.setValue(IS_STAINED, false), 3);
                        return InteractionResult.SUCCESS;
                    }
                }
            }
        }
        return super.use(state, level, pos, entity, hand, hit);
    }

    @Override
    public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, boolean willHarvest, FluidState fluid) {
        if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
            if(state.getValue(IS_STAINED)) {
                level.addFreshEntity(paneToDrop(level, pos, bars.getPane().getBlock()));
            }
        }
        return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
    }

    @Override
    public RenderShape getRenderShape(BlockState p_60550_) {
        return RenderShape.MODEL;
    }

    @Override
    public DyeColor getColor() {
        return this.color;
    }

    //supply methods

    public void setColor(DyeColor color){
        this.color = color;
    }

    public static ItemEntity paneToDrop(Level level, BlockPos pos, Block block) {
        Item item = block.asItem();
        ItemStack itemDrop = new ItemStack(item, 1);
        ItemEntity dropEntity = new ItemEntity(
                level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, itemDrop);
        dropEntity.setDefaultPickUpDelay();
        return dropEntity;
    }

}
