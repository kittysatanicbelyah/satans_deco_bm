package net.satan.deco_bm.block.util;

import com.google.common.base.Suppliers;
import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;

import net.satan.deco_bm.register.BMBlocks;

import java.util.Optional;
import java.util.function.Supplier;

public interface BMWeatheringCopper extends ChangeOverTimeBlock<BMWeatheringCopper.WeatherState> {
    Supplier<BiMap<Block, Block>> NEXT_BY_BLOCK = Suppliers.memoize(() -> {
        ImmutableBiMap.Builder<Block, Block> builder = ImmutableBiMap.builder();
        for (int i = 0; i < BMBlocks.COPPER_BARS.size(); i++) {
            builder.put(BMBlocks.COPPER_BARS.get(i).get(), BMBlocks.EXPOSED_COPPER_BARS.get(i).get())
                    .put(BMBlocks.EXPOSED_COPPER_BARS.get(i).get(), BMBlocks.WEATHERED_COPPER_BARS.get(i).get())
                    .put(BMBlocks.WEATHERED_COPPER_BARS.get(i).get(), BMBlocks.OXIDIZED_COPPER_BARS.get(i).get());
        }
        for (int i=0; i<BMBlocks.COPPER_PANELS.size(); i++){
            builder.put(BMBlocks.COPPER_PANELS.get(i).get(), BMBlocks.EXPOSED_COPPER_PANELS.get(i).get())
                    .put(BMBlocks.EXPOSED_COPPER_PANELS.get(i).get(), BMBlocks.WEATHERED_COPPER_PANELS.get(i).get())
                    .put(BMBlocks.WEATHERED_COPPER_PANELS.get(i).get(), BMBlocks.OXIDIZED_COPPER_PANELS.get(i).get());
        }
        return builder.build();
    });

    Supplier<BiMap<Block, Block>> PREVIOUS_BY_BLOCK = Suppliers.memoize(() -> {
        return NEXT_BY_BLOCK.get().inverse();
    });

    Supplier<BiMap<Block, Block>> WAX_ON_BY_BLOCK = Suppliers.memoize(() -> {
        ImmutableBiMap.Builder<Block, Block> builder = ImmutableBiMap.builder();
        for (int i = 0; i < BMBlocks.COPPER_BARS.size(); i++) {
            builder.put(BMBlocks.COPPER_BARS.get(i).get(), BMBlocks.WAXED_COPPER_BARS.get(i).get())
                    .put(BMBlocks.EXPOSED_COPPER_BARS.get(i).get(), BMBlocks.WAXED_EXPOSED_COPPER_BARS.get(i).get())
                    .put(BMBlocks.WEATHERED_COPPER_BARS.get(i).get(), BMBlocks.WAXED_WEATHERED_COPPER_BARS.get(i).get())
                    .put(BMBlocks.OXIDIZED_COPPER_BARS.get(i).get(), BMBlocks.WAXED_OXIDIZED_COPPER_BARS.get(i).get());
        }
        for (int i=0; i<BMBlocks.COPPER_PANELS.size(); i++) {
            builder.put(BMBlocks.COPPER_PANELS.get(i).get(), BMBlocks.WAXED_COPPER_PANELS.get(i).get())
                    .put(BMBlocks.EXPOSED_COPPER_PANELS.get(i).get(), BMBlocks.WAXED_EXPOSED_COPPER_PANELS.get(i).get())
                    .put(BMBlocks.WEATHERED_COPPER_PANELS.get(i).get(), BMBlocks.WAXED_WEATHERED_COPPER_PANELS.get(i).get())
                    .put(BMBlocks.OXIDIZED_COPPER_PANELS.get(i).get(), BMBlocks.WAXED_OXIDIZED_COPPER_PANELS.get(i).get());
        }
        return builder.build();
    });
    Supplier<BiMap<Block, Block>> WAX_OFF_BY_BLOCK = Suppliers.memoize(() -> {
        return WAX_ON_BY_BLOCK.get().inverse();
    });

    static Optional<BlockState> getWaxed(BlockState state) {
        return getWaxed(state.getBlock()).map((block) -> {
            return block.withPropertiesOf(state);
        });
    }
    static Optional<Block> getWaxed(Block state) {
        return Optional.ofNullable(WAX_ON_BY_BLOCK.get().get(state));
    }

    static Optional<BlockState> getNonWaxed(BlockState state) {
        return getNonWaxed(state.getBlock()).map((block) -> {
            return block.withPropertiesOf(state);
        });
    }
    static Optional<Block> getNonWaxed(Block block) {
        return Optional.ofNullable(WAX_OFF_BY_BLOCK.get().get(block));
    }

    static BlockState getFirst(BlockState state) {
        return getFirst(state.getBlock()).withPropertiesOf(state);
    }
    static Block getFirst(Block block) {
        for(Block block1 = PREVIOUS_BY_BLOCK.get().get(block); block1 != null; block1 = PREVIOUS_BY_BLOCK.get().get(block1)) {
            block = block1;
        }
        return block;
    }

    static Optional<BlockState> getPrevious(BlockState state) {
        return getPrevious(state.getBlock()).map((block) -> {
            return block.withPropertiesOf(state);
        });
    }
    static Optional<Block> getPrevious(Block block) {
        return Optional.ofNullable(PREVIOUS_BY_BLOCK.get().get(block));
    }

    default Optional<BlockState> getNext(BlockState state) {
        return getNext(state.getBlock()).map((block) -> {
            return block.withPropertiesOf(state);
        });
    }
    static Optional<Block> getNext(Block state) {
        return Optional.ofNullable(NEXT_BY_BLOCK.get().get(state));
    }

    default float getChanceModifier() {
        return this.getAge() == BMWeatheringCopper.WeatherState.UNAFFECTED ? 0.75F : 1.0F;
    }

    public static enum WeatherState {
        UNAFFECTED,
        EXPOSED,
        WEATHERED,
        OXIDIZED
    }
}