package net.satan.deco_bm.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BeaconBeamBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;

import net.satan.deco_bm.block.TemplateStainableBarsBlock;
import net.satan.deco_bm.register.BMBlockEntities;
import net.satan.deco_bm.satans_deco_bm;

import org.checkerframework.checker.nullness.qual.NonNull;

public class TemplateStainableBarsBlockEntity extends BlockEntity {
    public static final ModelProperty<TemplateStainableBarsBlockEntity> STAINED_GLASS_BARS = new ModelProperty<>();
    private final ModelData modelData = ModelData.builder().with(STAINED_GLASS_BARS, this).build();

    private static final BlockState DEFAULT_PANE = Blocks.GLASS_PANE.defaultBlockState();
    private BlockState pane = DEFAULT_PANE;

    //in case I or you would want to make this one a superclass
    protected TemplateStainableBarsBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public TemplateStainableBarsBlockEntity(BlockPos pos, BlockState state) {
        this(BMBlockEntities.TEMPLATE_STAINABLE_BARS_BLOCK_ENTITY.get(), pos, state);
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        CompoundTag BMData = nbt.getCompound(satans_deco_bm.MODID);
        if(!BMData.getCompound("paneState").isEmpty()) this.pane = NbtUtils.readBlockState(BuiltInRegistries.BLOCK.asLookup(),
                BMData.getCompound("paneState"));
        else this.pane = DEFAULT_PANE;
        updateColor();
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        var BMData = new CompoundTag();
        BMData.put("paneState", NbtUtils.writeBlockState(getPane()));

        super.saveAdditional(nbt);
    }

    //supply methods
    @Override
    @NonNull
    public ModelData getModelData(){
        return modelData;
    }

    public void updatePane() {
        if (level == null)
            return;
        for (Direction side : Direction.values()) {
            BlockPos offsetPos = worldPosition.relative(side);
            this.pane = getPane().updateShape(side, level.getBlockState(offsetPos), level, worldPosition,
                    offsetPos);
        }
        level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 2 | 16);
        setChanged();
    }

    public void updateColor(){
        if (level == null)
            return;
        if(this.level.getBlockState(this.worldPosition).getBlock() instanceof TemplateStainableBarsBlock bars){
            if(this.pane.getBlock() instanceof BeaconBeamBlock beacon){
                bars.setColor(beacon.getColor());
            } else bars.setColor(DyeColor.WHITE);
        }
    }

    public void setPane(BlockState block){
        if(block != null) this.pane = block;
        else this.pane = DEFAULT_PANE;
        updateColor();
        this.setChanged();
    }

    public BlockState getPane(){
        if(this.pane != null) return this.pane;
        setPane(DEFAULT_PANE);
        updateColor();
        return DEFAULT_PANE;
    }

}
