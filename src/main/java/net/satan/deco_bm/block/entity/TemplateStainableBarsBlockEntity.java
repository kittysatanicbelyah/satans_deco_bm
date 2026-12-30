package net.satan.deco_bm.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;

import net.satan.deco_bm.block.TemplatePanelBlock;
import net.satan.deco_bm.block.TemplateStainableBarsBlock;
import net.satan.deco_bm.register.BMBlockEntities;
import net.satan.deco_bm.satans_deco_bm;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;

public class TemplateStainableBarsBlockEntity extends BlockEntity {
    public static final ModelProperty<TemplateStainableBarsBlockEntity> STAINED_GLASS_BARS = new ModelProperty<>();
    private final ModelData modelData = ModelData.builder().with(STAINED_GLASS_BARS, this).build();

    private static final BlockState DEFAULT_PANE = Blocks.GLASS_PANE.defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, false);
    private BlockState pane;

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
        this.requestModelDataUpdate();
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        var BMData = new CompoundTag();
        BMData.put("paneState", NbtUtils.writeBlockState(getPane()));
        nbt.put(satans_deco_bm.MODID, BMData);
        super.saveAdditional(nbt);
    }


    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = super.getUpdateTag();
        saveAdditional(tag);
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag) {
        load(tag);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    //supply methods
    @Override
    @NonNull
    public ModelData getModelData(){
        return modelData;
    }

    public void setPane(BlockState block){
        if(block != null) {
            if(block.getBlock() instanceof CrossCollisionBlock) block = block.setValue(BlockStateProperties.WATERLOGGED, false);
            if(block.getBlock() instanceof TemplateStainableBarsBlock || block.getBlock() instanceof TemplatePanelBlock) block = block.setValue(TemplateStainableBarsBlock.IS_STAINED, false);

            this.pane = block;
        }
        else this.pane = DEFAULT_PANE;
        this.requestModelDataUpdate();
        this.setChanged();
    }

    public BlockState getPane(){
        if(this.pane != null) return this.pane;
        setPane(DEFAULT_PANE);
        return DEFAULT_PANE;
    }

}
