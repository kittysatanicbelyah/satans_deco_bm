package net.satan.deco_bm.block;

import com.google.common.collect.ImmutableMap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntity;
import net.satan.deco_bm.block.util.StainableCommon;
import net.satan.deco_bm.register.BMSounds;

import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public class TemplatePanelBlock extends Block implements SimpleWaterloggedBlock, EntityBlock {
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final EnumProperty<Direction.Axis> HORIZONTAL_AXIS = BlockStateProperties.HORIZONTAL_AXIS;
    public static final IntegerProperty ROTATION = IntegerProperty.create("rotation", 0, 3);
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final BooleanProperty IS_STAINED = TemplateStainableBarsBlock.IS_STAINED;

    private final ImmutableMap<BlockState, VoxelShape> shapes;
    private final ImmutableMap<BlockState, VoxelShape> collisionShapes;

    public TemplatePanelBlock (byte type, Properties properties) {
        super(properties);
        this.collisionShapes = this.makeShapes(type);
        this.shapes = this.makeShapes((byte) 0);
        this.registerDefaultState(this.defaultBlockState().setValue(HORIZONTAL_AXIS, Direction.Axis.X).setValue(ROTATION,
                0).setValue(WATERLOGGED, false).setValue(POWERED, false).setValue(IS_STAINED, false));
    }

    public TemplatePanelBlock (Properties properties) {
        super(properties);
        this.shapes = this.makeShapes((byte)0);
        this.collisionShapes = this.makeShapes((byte) 0);
        this.registerDefaultState(this.defaultBlockState().setValue(HORIZONTAL_AXIS, Direction.Axis.X).setValue(ROTATION,
                0).setValue(WATERLOGGED, false).setValue(POWERED, false).setValue(IS_STAINED, false));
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
    public @Nullable BlockEntity newBlockEntity(BlockPos p_153215_, BlockState p_153216_) {
        return new TemplateStainableBarsBlockEntity(p_153215_, p_153216_);
    }

    @Override
    public VoxelShape getBlockSupportShape(BlockState state, BlockGetter level, BlockPos pos) {
        VoxelShape base = super.getBlockSupportShape(state, level, pos);
        return switch (state.getValue(HORIZONTAL_AXIS)) {
            case Z -> Shapes.or(base,
                    Shapes.or(
                            box(0, 0, 15, 16, 16, 16),
                            box(0, 0, 0, 16, 16, 1))
                    );
            default -> Shapes.or(base,
                    Shapes.or(
                            box(15, 0, 0, 16, 16, 16),
                            box(0, 0, 0, 1, 16, 16))
            );
        };
    }

    public ImmutableMap<BlockState, VoxelShape> makeShapes(byte type) {
        return this.getShapeForEachState(state -> {
            if(type == 1) {
                if (state.getValue(ROTATION) == 0) {
                    return switch (state.getValue(HORIZONTAL_AXIS)) {
                        case Z -> Shapes.or(
                                box(7, 11, 0, 9, 16, 16),
                                box(7, 0, 11, 9, 11, 16));
                        default -> Shapes.or(
                                box(0, 11, 7, 16, 16, 9),
                                box(0, 0, 7, 5, 11, 9));
                    };
                } else if (state.getValue(ROTATION) == 1) {
                    return switch (state.getValue(HORIZONTAL_AXIS)) {
                        case Z -> Shapes.or(
                                box(7, 11, 0, 9, 16, 16),
                                box(7, 0, 0, 9, 11, 5));
                        default -> Shapes.or(
                                box(0, 11, 7, 16, 16, 9),
                                box(11, 0, 7, 16, 11, 9));
                    };
                } else if (state.getValue(ROTATION) == 2) {
                    return switch (state.getValue(HORIZONTAL_AXIS)) {
                        case Z -> Shapes.or(
                                box(7, 0, 0, 9, 5, 16),
                                box(7, 5, 0, 9, 16, 5));
                        default -> Shapes.or(
                                box(0, 0, 7, 16, 5, 9),
                                box(11, 5, 7, 16, 16, 9));
                    };
                } else if (state.getValue(ROTATION) == 3) {
                    return switch (state.getValue(HORIZONTAL_AXIS)) {
                        case Z -> Shapes.or(
                                box(7, 0, 11, 9, 16, 16),
                                box(7, 0, 0, 9, 5, 11));
                        default -> Shapes.or(
                                box(0, 0, 7, 5, 16, 9),
                                box(5, 0, 7, 16, 5, 9));
                    };
                }
                return switch (state.getValue(HORIZONTAL_AXIS)) {
                    case Z -> Shapes.or(
                            box(0, 11, 7, 16, 16, 9),
                            box(0, 0, 7, 11, 11, 9));
                    default -> Shapes.or(
                            box(7, 11, 0, 9, 16, 16),
                            box(7, 0, 0, 9, 11, 11));
                };
            }

            return switch (state.getValue(HORIZONTAL_AXIS)) {
                case Z -> box(7, 0, 0, 9, 16, 16);
                default -> box(0, 0, 7, 16, 16, 9);
            };
        });
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return shapes.get(state);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return state.getValue(IS_STAINED) ? shapes.get(state) : collisionShapes.get(state);
    }

    @Override
    public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(HORIZONTAL_AXIS, ROTATION, WATERLOGGED, POWERED, IS_STAINED);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        boolean flag = context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER;
        return Objects.requireNonNull(super.getStateForPlacement(context)).setValue(HORIZONTAL_AXIS, context.getHorizontalDirection().getClockWise().getAxis())
                .setValue(WATERLOGGED, flag);

    }

    @Override
    public boolean shouldDisplayFluidOverlay(BlockState state, BlockAndTintGetter world, BlockPos pos, FluidState fluidstate) {
        return true;
    }

    @Override
    public boolean skipRendering(BlockState state, BlockState adjacentBlockState, Direction side) {
        return adjacentBlockState.getBlock() == this || super.skipRendering(state, adjacentBlockState, side);
    }

    @Override
    public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
        return 0;
    }

    public BlockState rotate(BlockState state, Rotation rot) {
        switch (rot) {
            case COUNTERCLOCKWISE_90:
            case CLOCKWISE_90:
                switch (state.getValue(HORIZONTAL_AXIS)) {
                    case Z:
                        return state.setValue(HORIZONTAL_AXIS, Direction.Axis.X);
                    case X:
                        return state.setValue(HORIZONTAL_AXIS, Direction.Axis.Z);
                    default:
                        return state;
                }
            default:
                return state;
        }
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        if(level.getBlockEntity(currentPos) instanceof TemplateStainableBarsBlockEntity bars){
            BlockState state1 = super.updateShape(state, facing, facingState, level, currentPos, facingPos);
            StainableCommon.updatePaneFromWithPropertiesOf(bars, state1);
        }

        return super.updateShape(state, facing, facingState, level, currentPos, facingPos);
    }

        @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
        if ((!entity.isShiftKeyDown() && entity.getMainHandItem().isEmpty()) && !state.getValue(POWERED))  {
            level.playSound(entity, pos, BMSounds.PANEL_ROTATES.get(), SoundSource.BLOCKS, 0.75F, 0.75F);
            level.setBlock(pos, state.setValue(ROTATION, defineNextRotation(state.getValue(ROTATION))), 4);
            return InteractionResult.SUCCESS;
        }

        InteractionResult result = StainableCommon.use(state, level, pos, entity, hand, hit);
        if(result != null) return result;
        return InteractionResult.PASS;
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos fromPos, boolean moving) {
        super.neighborChanged(state, level, pos, neighborBlock, fromPos, moving);
        if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
            StainableCommon.updatePaneFromWithPropertiesOf(bars, state);
        }
        if (!level.isClientSide) {
            boolean isPowered = level.hasNeighborSignal(pos);
            boolean wasPowered = state.getValue(POWERED);
            boolean isNeighbourSource = level.getBlockState(fromPos).hasAnalogOutputSignal();
            if (isPowered && !wasPowered) {
                level.setBlock(pos, state.setValue(ROTATION, defineNextRotation(state.getValue(ROTATION))).setValue(POWERED, true), 2);
                level.playSound((Entity) null, pos, BMSounds.PANEL_ROTATES.get(), SoundSource.BLOCKS, 0.75F, 0.75F);
                if(isNeighbourSource){
                    StainableCommon.neighborChanged(state, level, pos, neighborBlock, fromPos, moving);
                }
            }
            else if (!isPowered && wasPowered) {
                level.setBlock(pos, state.setValue(POWERED, false), 3);
            }
        }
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

    @Nullable
    @Override
    public float[] getBeaconColorMultiplier(BlockState state, LevelReader level, BlockPos pos, BlockPos beaconPos) {
        float[] result = StainableCommon.getBeaconColorMultiplier(state, level, pos, beaconPos);
        if(result != null) return result;
        return super.getBeaconColorMultiplier(state, level, pos, beaconPos);
    }

    // supply methods
    public int defineNextRotation (int currentRotation) {
        return currentRotation < 3 ? currentRotation + 1 : 0;
    }
}