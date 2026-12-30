package net.satan.deco_bm;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntity;
import net.satan.deco_bm.block.util.StainableCommon;
import net.satan.deco_bm.register.BMBlocks;
import net.satan.deco_bm.register.BMTags;

import static net.satan.deco_bm.block.TemplateStainableBarsBlock.IS_STAINED;

//credits to bigenergy for method reference in this class: https://github.com/bigenergy/windowlogging-renewed/tree/master
@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE, modid = satans_deco_bm.MODID)
public class EventListener {
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (!event.getLevel().isClientSide) {
            event.setCanceled(stainIronBars(event.getUseItem(), event.getEntity(), event.getItemStack(), event.getLevel(), event.getPos(), event.getHand()));
        }
    }

    public static boolean stainIronBars(Event.Result useItem, Player player, ItemStack stack, LevelAccessor level, BlockPos pos, InteractionHand hand) {
        BlockState state = level.getBlockState(pos);
        if(!state.is(Blocks.IRON_BARS) || useItem == Event.Result.DENY || !player.mayBuild() || stack.isEmpty()) return false;

        if(stack.is(BMTags.BMItems.PANES_TO_STAIN_BARS) && !player.isShiftKeyDown()){
            BlockState glassState = Block.byItem(stack.getItem()).withPropertiesOf(state);
            if(glassState.getBlock() instanceof IronBarsBlock) {
                level.setBlock(pos, BMBlocks.IRON_BARS0.get().withPropertiesOf(state).setValue(IS_STAINED, true), 3);

                if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity barsEntity) {
                    if (!player.isCreative())
                        stack.shrink(1);
                    player.swing(hand);

                    barsEntity.setPane(glassState);
                    StainableCommon.noobServerClientBruteForce(level, pos);
                    return true;
                }
            }
        }
        return false;
    }

    //for waxing, scraping and stuff like that
    @SubscribeEvent
    public static void onToolModification(BlockEvent.BlockToolModificationEvent event) {
        UseOnContext context = event.getContext();
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();

        BlockEntity old = level.getBlockEntity(pos);
        if (!(old instanceof TemplateStainableBarsBlockEntity oldBars)) return;
        BlockState pane = oldBars.getPane();
        if (pane == null) return;

        if(level instanceof ServerLevel serverLevel) {
            serverLevel.getServer().execute(() -> {
                BlockEntity newb = level.getBlockEntity(pos);
                if (newb instanceof TemplateStainableBarsBlockEntity newBars) {
                    newBars.setPane(pane);
                    BlockState state = level.getBlockState(pos);
                    level.sendBlockUpdated(pos, state, state, 3);
                    StainableCommon.noobServerClientBruteForce(level, pos);
                }
            });
        }
    }

}
