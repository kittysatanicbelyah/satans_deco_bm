package net.satan.deco_bm.block;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;

import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;

import net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntity;
import net.satan.deco_bm.block.util.BMWeatheringCopper;

public class BMWeatheringCopperPanelBlock extends TemplatePanelBlock implements BMWeatheringCopper {
    private final WeatherState weatherState;

    public final boolean WAXED;

    public BMWeatheringCopperPanelBlock(boolean waxed, WeatherState state, Properties properties) {
        super(properties);
        this.weatherState = state;
        this.WAXED = waxed;
    }

    public BMWeatheringCopperPanelBlock(byte type, boolean waxed, WeatherState state, Properties properties) {
        super(type, properties);
        this.weatherState = state;
        this.WAXED = waxed;
    }

    public BMWeatheringCopperPanelBlock(byte type, WeatherState state, Properties properties) {
        super(type, properties);
        this.weatherState = state;
        this.WAXED = false;
    }

    public BMWeatheringCopperPanelBlock(WeatherState state, Properties properties) {
        super(properties);
        this.weatherState = state;
        this.WAXED = false;
    }

    public void randomTick(BlockState p_222675_, ServerLevel p_222676_, BlockPos p_222677_, RandomSource p_222678_) {
        this.onRandomTick(p_222675_, p_222676_, p_222677_, p_222678_);
    }

    public boolean isRandomlyTicking(BlockState p_154961_) {
        return BMWeatheringCopper.getNext(p_154961_.getBlock()).isPresent();
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
        if(!this.WAXED) {
            ItemStack itemStack = entity.getMainHandItem();
            if (itemStack.is(Items.HONEYCOMB)) {
                BMWeatheringCopper.getWaxed(state).map((blockState) -> {
                    BlockState barsState = Blocks.GLASS_PANE.withPropertiesOf(blockState);
                    if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
                        barsState = bars.getPane();
                    }
                    if (entity instanceof ServerPlayer) {
                        CriteriaTriggers.ITEM_USED_ON_BLOCK.trigger((ServerPlayer) entity, pos, itemStack);
                    }
                    if (!entity.isCreative()) {
                        itemStack.shrink(1);
                    }
                    level.setBlock(pos, blockState, 11);
                    level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(entity, blockState));
                    level.playSound(entity, pos, SoundEvents.HONEYCOMB_WAX_ON, SoundSource.BLOCKS, 1.0F, 1.0F);
                    level.levelEvent(entity, 3003, pos, 0);

                    if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity bars) {
                        bars.setPane(barsState);
                    }
                    return InteractionResult.sidedSuccess(level.isClientSide);
                });
            }
        }
        return super.use(state, level, pos, entity, hand, hit);
    }

    @Override
    public BlockState getToolModifiedState(BlockState blockstate, UseOnContext context, ToolAction itemAbility, boolean simulate) {
        if(!this.WAXED) {
            if (ToolActions.AXE_SCRAPE == itemAbility && context.getItemInHand().canPerformAction(itemAbility)) {
                return BMWeatheringCopper.getPrevious(blockstate.getBlock()).map((state) ->
                        state.withPropertiesOf(blockstate)).orElse(null);
            }
        } else {
            if (ToolActions.AXE_WAX_OFF == itemAbility && context.getItemInHand().canPerformAction(itemAbility)) {
                return BMWeatheringCopper.getNonWaxed(blockstate.getBlock()).map((state) ->
                        state.withPropertiesOf(blockstate)).orElse(null);
            }
        }
        return super.getToolModifiedState(blockstate, context, itemAbility, simulate);
    }

    public WeatherState getAge() {
        return this.weatherState;
    }
}