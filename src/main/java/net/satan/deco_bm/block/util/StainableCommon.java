package net.satan.deco_bm.block.util;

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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;

import net.satan.deco_bm.block.BMWeatheringCopperBarsBlock;
import net.satan.deco_bm.block.TemplatePanelBlock;
import net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntity;
import net.satan.deco_bm.register.BMBlocks;
import net.satan.deco_bm.register.BMSounds;
import net.satan.deco_bm.register.BMTags;

import net.satan.deco_bm.satans_deco_bm;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;

import static net.satan.deco_bm.block.TemplateStainableBarsBlock.IS_STAINED;

public interface StainableCommon {

    @Nullable
    static InteractionResult use(BlockState state, Level level, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide) {
            boolean isPanel = state.getBlock() instanceof TemplatePanelBlock;
            boolean flag = isPanel ? state.getValue(BlockStateProperties.POWERED) : true;
            boolean needsBruteForceUpdate = isPanel || state.getBlock() instanceof BMWeatheringCopperBarsBlock;

            if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
                updatePaneFromWithPropertiesOf(bars, state);
                if (entity.getMainHandItem().is(BMTags.BMItems.PANES_TO_STAIN_BARS)) {
                    ItemStack item = entity.getMainHandItem();

                    if (Block.byItem(item.getItem()) instanceof IronBarsBlock) {
                        if(state.getValue(IS_STAINED)) {
                            level.addFreshEntity(paneToDrop(level, pos, bars.getPane().getBlock()));

                        } else level.setBlock(pos, state.setValue(IS_STAINED, true), 3);
                        bars.setPane(Block.byItem(item.getItem()).withPropertiesOf(state));
                        updatePaneFromWithPropertiesOf(bars, bars.getPane());
                        level.sendBlockUpdated(pos, state, state, 2);
                        if(needsBruteForceUpdate) noobServerClientBruteForce(level, pos);

                        if (!entity.isCreative())
                            item.shrink(1);
                        level.playSound((Entity) null, pos, BMSounds.VITRAGE_IMPORT.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
                        return InteractionResult.SUCCESS;
                    }

                } else if (entity.getMainHandItem().isEmpty() && !entity.isShiftKeyDown() && flag) {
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
        return null;
    }

    @Nullable
    static float[] getBeaconColorMultiplier(BlockState state, LevelReader level, BlockPos pos, BlockPos beaconPos) {
        if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
            if (bars.getPane().getBlock() instanceof BeaconBeamBlock beamBlock) {
                return beamBlock.getColor().getTextureDiffuseColors();
            }
        }
        return null;
    }

    static void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
        boolean isPowered = level.hasNeighborSignal(pos);
        if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
            updatePaneFromWithPropertiesOf(bars, state);

            if (!level.isClientSide() && isPowered && state.getValue(IS_STAINED)) {
                level.addFreshEntity(paneToDrop(level, pos, bars.getPane().getBlock()));
                level.setBlock(pos, state.setValue(IS_STAINED, false), 3);

                level.sendBlockUpdated(pos, state, state, 2);
                level.playSound((Entity) null, pos, BMSounds.VITRAGE_EXPORT.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
            }
        }
    }

    static void onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, boolean willHarvest, FluidState fluid) {
        if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
            if (state.getValue(IS_STAINED)) {
                level.addFreshEntity(paneToDrop(level, pos, bars.getPane().getBlock()));
            }
        }
    }

    static void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource rand) {
        if (state.getBlock().equals(BMBlocks.IRON_BARS0.get()) && !state.getValue(IS_STAINED)) {
            level.setBlock(pos, Blocks.IRON_BARS.withPropertiesOf(state), 3);
        }
        if (state.getValue(IS_STAINED)) {
            if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
                updatePaneFromWithPropertiesOf(bars, state);
                level.sendBlockUpdated(pos, state, state, 2);
            }
        }
    }

    //supply methods

    static ItemEntity paneToDrop(Level level, BlockPos pos, Block block) {
        Item item = block.asItem();
        ItemStack itemDrop = new ItemStack(item, 1);
        ItemEntity dropEntity = new ItemEntity(
                level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, itemDrop);
        dropEntity.setDefaultPickUpDelay();
        return dropEntity;
    }

    static void updatePaneFromWithPropertiesOf(TemplateStainableBarsBlockEntity bars, BlockState state) {
        BlockState paneState = bars.getPane().getBlock().withPropertiesOf(state);
        if (state.getBlock() instanceof TemplatePanelBlock) {
            Direction[] axisDirs = getDirectionFromAxis(state.getValue(BlockStateProperties.HORIZONTAL_AXIS));
            for(Direction dir : Direction.values()) {
                if (dir.getAxis().isHorizontal()) {
                    if (dir == axisDirs[0] || dir == axisDirs[1]) {
                        paneState = paneState.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(dir), true);
                        continue;
                    }
                    paneState = paneState.setValue(PipeBlock.PROPERTY_BY_DIRECTION.get(dir), false);
                }
            }
        }
        bars.setPane(paneState);
        bars.setChanged();
    }

    static Direction[] getDirectionFromAxis(Direction.Axis axis){
        return Arrays.stream(Direction.values())
                .filter(dir -> dir.getAxis() == axis).toArray(Direction[]::new);
    }

    //last resort method to force server-client sync. If you referencing it for your mod use this only when you're out of methods of sync.
    static void noobServerClientBruteForce(Level level, BlockPos pos){
        Direction d = null;
        for (Direction dir : Direction.values()) {
            if(level.getBlockState(pos.relative(dir)).getBlock() == Blocks.AIR){
                level.setBlockAndUpdate(pos.relative(dir), Blocks.STRUCTURE_VOID.defaultBlockState());
                d = dir;
                break;
            }
        }
        if(d!=null) {
            BlockPos pos1 = pos.relative(d);
            satans_deco_bm.queueServerWork(1, () -> {
                level.setBlockAndUpdate(pos1, Blocks.AIR.defaultBlockState());
            });
        }
    }

    static void noobServerClientBruteForce(LevelAccessor level, BlockPos pos){
        Direction d = null;
        for (Direction dir : Direction.values()) {
            if(level.getBlockState(pos.relative(dir)).getBlock() == Blocks.AIR){
                level.setBlock(pos.relative(dir), Blocks.STRUCTURE_VOID.defaultBlockState(), 3);
                d = dir;
                break;
            }
        }
        if(d!=null) {
            BlockPos pos1 = pos.relative(d);
            satans_deco_bm.queueServerWork(1, () -> {
                level.setBlock(pos1, Blocks.AIR.defaultBlockState(), 3);
            });
        }

    }

}
