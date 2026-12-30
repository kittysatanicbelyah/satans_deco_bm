package net.satan.deco_bm.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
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
import net.satan.deco_bm.register.BMBlocks;
import net.satan.deco_bm.register.BMSounds;
import net.satan.deco_bm.register.BMTags;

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
        if (state.getBlock().equals(BMBlocks.IRON_BARS0.get()) && !state.getValue(IS_STAINED)) {
            level.setBlock(pos, Blocks.IRON_BARS.withPropertiesOf(state), 3);
        }
        level.scheduleTick(pos, this, 20);
        if(state.getValue(IS_STAINED)){
            if(level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
                    bars.setPane(bars.getPane().getBlock().withPropertiesOf(state));
                    level.sendBlockUpdated(pos, state, state, 2);
            }
        }
        super.tick(state, level, pos, rand);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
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
                        level.sendBlockUpdated(pos, state, state, 2);

                        if (!entity.isCreative())
                            item.shrink(1);
                        level.playSound((Entity) null, pos, BMSounds.VITRAGE_IMPORT.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
                        return InteractionResult.SUCCESS;
                    }

                } else if (entity.getMainHandItem().isEmpty() && entity.isShiftKeyDown()) {
                    if(state.getValue(IS_STAINED)) {
                        level.addFreshEntity(paneToDrop(level, pos, bars.getPane().getBlock()));
                        level.setBlock(pos, state.setValue(IS_STAINED, false), 3);

                        level.sendBlockUpdated(pos, state, state, 2);
                        level.playSound((Entity) null, pos, BMSounds.VITRAGE_EXPORT.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
                        return InteractionResult.SUCCESS;
                    }
                }
            }
        }
        return super.use(state, level, pos, entity, hand, hit);
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
        super.neighborChanged(state, level, pos, neighborBlock, fromPos, moving);
        boolean isPowered = level.hasNeighborSignal(pos);
        if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
            bars.setPane(bars.getPane().getBlock().withPropertiesOf(state));

            if (!level.isClientSide() && isPowered && state.getValue(IS_STAINED)) {
                level.addFreshEntity(paneToDrop(level, pos, bars.getPane().getBlock()));
                level.setBlock(pos, state.setValue(IS_STAINED, false), 3);

                level.sendBlockUpdated(pos, state, state, 2);
                level.playSound((Entity) null, pos, BMSounds.VITRAGE_EXPORT.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
            }
        }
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

    //NOTE: NEVER FUCKING FORGET TO SYNC SERVER AND CLINET AS THEY ARE IDIOTICALLY ILL DICKHEADS
    @Nullable
    @Override
    public float[] getBeaconColorMultiplier(BlockState state, LevelReader level, BlockPos pos, BlockPos beaconPos) {
        if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
            if (bars.getPane().getBlock() instanceof BeaconBeamBlock beamBlock) {
                return beamBlock.getColor().getTextureDiffuseColors();
            }
        }
        return super.getBeaconColorMultiplier(state, level, pos, beaconPos);
    }

    //supply methods

    public static ItemEntity paneToDrop(Level level, BlockPos pos, Block block) {
        Item item = block.asItem();
        ItemStack itemDrop = new ItemStack(item, 1);
        ItemEntity dropEntity = new ItemEntity(
                level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, itemDrop);
        dropEntity.setDefaultPickUpDelay();
        return dropEntity;
    }

}
