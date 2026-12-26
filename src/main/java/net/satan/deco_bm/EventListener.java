package net.satan.deco_bm;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.state.BlockState;

import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.common.Mod;

import net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntity;
import net.satan.deco_bm.register.BMBlocks;
import net.satan.deco_bm.register.BMTags;

import static net.satan.deco_bm.block.TemplateStainableBarsBlock.IS_STAINED;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE, modid = satans_deco_bm.MODID)
public class EventListener {
    public static void rightClickOnIronBars(PlayerInteractEvent.RightClickBlock event) {
        event.setCanceled(stainIronBars(event.getUseItem(), event.getEntity(), event.getItemStack(), event.getLevel(), event.getPos(), event.getHand()));
    }

    public static boolean stainIronBars(Event.Result useItem, Player player, ItemStack stack, LevelAccessor level, BlockPos pos, InteractionHand hand) {
        BlockState state = level.getBlockState(pos);
        if(!state.is(Blocks.IRON_BARS) || useItem == Event.Result.DENY || !player.mayBuild() || stack.isEmpty()) return true;

        if(stack.is(BMTags.BMItems.PANES_TO_STAIN_BARS) && !player.isShiftKeyDown()){
            BlockState glassState = Block.byItem(stack.getItem()).withPropertiesOf(state);
            if(glassState.getBlock() instanceof IronBarsBlock) {
                level.setBlock(pos, BMBlocks.IRON_BARS0.get().withPropertiesOf(state).setValue(IS_STAINED, true), 3);

                if (!player.isCreative())
                    stack.shrink(1);
                player.swing(hand);

                if (level.getBlockEntity(pos) instanceof TemplateStainableBarsBlockEntity barsEntity) {
                    barsEntity.setPane(glassState);
                    return false;
                }
            }
        }
        return true;
    }

}
