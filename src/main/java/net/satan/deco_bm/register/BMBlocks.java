package net.satan.deco_bm.register;

import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import net.satan.deco_bm.block.*;
import net.satan.deco_bm.block.entity.TemplateStainableBarsBlockEntityModel;
import net.satan.deco_bm.block.util.BMWeatheringCopper;
import net.satan.deco_bm.satans_deco_bm;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.function.Supplier;

public class BMBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, satans_deco_bm.MODID);

    protected record Variant(String suffix, Integer type) {}

    //Blocks go here
    public static final RegistryObject<Block> IRON_BARS0 = registerBlock("iron_bars0", () ->
            new TemplateStainableBarsBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS)));
    //Blocks end here

    //bars
    // no 25, 29, 31, 32 (removed due to being crap)
    // Also note that the "" variation is to include vanilla iron_bars and make non-suffix (gold_bars for example)
    // and so some stuff concerning them was made manually.
    // Another note: iron_bars0 isn't included into it neither in BARS List of RegistryObject lists
    protected static final List<Variant> BARS_VARIANTS = List.of(
            new Variant("", null),   new Variant("1", null), //0, 1
            new Variant("2", null),  new Variant("3", 0), //2, 3
            new Variant("4", 1),     new Variant("5", null), //4, 5
            new Variant("6", null),  new Variant("7", 2), //6, 7
            new Variant("8", 3),     new Variant("9", null), //8, 9
            new Variant("10", null), new Variant("11", null), //10, 11
            new Variant("12", null), new Variant("13", null), //12, 13
            new Variant("14", null), new Variant("15", null), //14, 15
            new Variant("16", null), new Variant("17", null), //16, 17
            new Variant("18", null), new Variant("19", null), //18, 19
            new Variant("20", null), new Variant("21", 4), //20, 21
            new Variant("22", null), new Variant("23", null), //22, 23
            new Variant("24", null), new Variant("26", null), //24, 25
            new Variant("27", null), new Variant("28", null), //26, 27
            new Variant("30", null), new Variant("33", null), //28, 29
            new Variant("34", null) //30
    );

    public static final List<RegistryObject<Block>> IRON_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> GOLD_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> EMERALD_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> DARKMETAL_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> CLOUD_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> COPPER_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> EXPOSED_COPPER_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> WEATHERED_COPPER_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> OXIDIZED_COPPER_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> WAXED_COPPER_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> WAXED_EXPOSED_COPPER_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> WAXED_WEATHERED_COPPER_BARS = new ArrayList<>();
    public static final List<RegistryObject<Block>> WAXED_OXIDIZED_COPPER_BARS = new ArrayList<>();

    static {
        registerBarsFamily("iron_bars", IRON_BARS, BlockBehaviour.Properties.copy(Blocks.IRON_BARS));
        registerBarsFamily("gold_bars", GOLD_BARS, BlockBehaviour.Properties.copy(Blocks.IRON_BARS).strength(3.0F, 6.0F));
        registerBarsFamily("emerald_bars", EMERALD_BARS, BlockBehaviour.Properties.copy(Blocks.IRON_BARS));
        registerBarsFamily("darkmetal_bars", DARKMETAL_BARS, BlockBehaviour.Properties.copy(Blocks.IRON_BARS).strength(2.0F, 6.0F));
        registerBarsFamily("cloud_bars", CLOUD_BARS, BlockBehaviour.Properties.copy(Blocks.IRON_BARS).strength(3.0F, 3.0F));
        registerCopperBarsFamily("copper_bars", BMWeatheringCopper.WeatherState.UNAFFECTED, false, COPPER_BARS);
        registerCopperBarsFamily("exposed_copper_bars", BMWeatheringCopper.WeatherState.EXPOSED, false, EXPOSED_COPPER_BARS);
        registerCopperBarsFamily("weathered_copper_bars", BMWeatheringCopper.WeatherState.WEATHERED,false, WEATHERED_COPPER_BARS);
        registerCopperBarsFamily("oxidized_copper_bars", BMWeatheringCopper.WeatherState.OXIDIZED,false, OXIDIZED_COPPER_BARS);
        registerCopperBarsFamily("waxed_copper_bars", BMWeatheringCopper.WeatherState.UNAFFECTED,true, WAXED_COPPER_BARS);
        registerCopperBarsFamily("waxed_exposed_copper_bars", BMWeatheringCopper.WeatherState.EXPOSED,true, WAXED_EXPOSED_COPPER_BARS);
        registerCopperBarsFamily("waxed_weathered_copper_bars", BMWeatheringCopper.WeatherState.WEATHERED,true, WAXED_WEATHERED_COPPER_BARS);
        registerCopperBarsFamily("waxed_oxidized_copper_bars", BMWeatheringCopper.WeatherState.OXIDIZED,true, WAXED_OXIDIZED_COPPER_BARS);
    }

    //indexes to make it simpler to sort :v
    public static final List<List<RegistryObject<Block>>> BARS = new ArrayList<>();
    static {
        BARS.add(0, IRON_BARS);
        BARS.add(1, GOLD_BARS);
        BARS.add(2, EMERALD_BARS);
        BARS.add(3, DARKMETAL_BARS);
        BARS.add(4, CLOUD_BARS);
        BARS.add(5, COPPER_BARS);
        BARS.add(6, EXPOSED_COPPER_BARS);
        BARS.add(7, WEATHERED_COPPER_BARS);
        BARS.add(8, OXIDIZED_COPPER_BARS);
        BARS.add(9, WAXED_COPPER_BARS);
        BARS.add(10, WAXED_EXPOSED_COPPER_BARS);
        BARS.add(11, WAXED_WEATHERED_COPPER_BARS);
        BARS.add(12, WAXED_OXIDIZED_COPPER_BARS);
    }

    private static void registerBarsFamily(String base, List<RegistryObject<Block>> out, BlockBehaviour.Properties properties) {
        for (Variant variant : BARS_VARIANTS) {
            String name = base + variant.suffix();
            if (!name.equals("iron_bars")) {
                out.add(registerBlock(name, () -> variant.type() == null ? new IronBarsBlock(properties)
                        : new ArchIronBarsBlock(properties, variant.type())));
            } else {
                out.add(RegistryObject.create(ResourceLocation.withDefaultNamespace("iron_bars"),
                        ForgeRegistries.BLOCKS));
            }
        }
    }

    private static void registerCopperBarsFamily(String base, BMWeatheringCopper.WeatherState state, boolean waxed, List<RegistryObject<Block>> out) {
        for (Variant variant : BARS_VARIANTS) {
            String name = base + variant.suffix();
            BlockBehaviour.Properties properties = BlockBehaviour.Properties.copy(Blocks.IRON_BARS).sound(SoundType.COPPER)
                    .strength(3.0F, 6.0F);

            out.add(registerBlock(name, () -> {
                if (variant.type() == null) {
                    return new BMWeatheringCopperBarsBlock(waxed, state, properties);
                }
                return new ArchBMWeatheringCopperBarsBlock(waxed, state, properties, variant.type());
            }));
        }
    }

    //panels
    protected static final List<Variant> PANEL_VARIANTS = List.of(
        new Variant("1", 1), new Variant("2", null), new Variant("3", 1)
    );

    public static final List<RegistryObject<Block>> IRON_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> GOLD_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> EMERALD_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> DARKMETAL_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> CLOUD_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> COPPER_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> EXPOSED_COPPER_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> WEATHERED_COPPER_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> OXIDIZED_COPPER_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> WAXED_COPPER_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> WAXED_EXPOSED_COPPER_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> WAXED_WEATHERED_COPPER_PANELS = new ArrayList<>();
    public static final List<RegistryObject<Block>> WAXED_OXIDIZED_COPPER_PANELS = new ArrayList<>();

    static {
        registerPanelFamily("iron_panel",IRON_PANELS, BlockBehaviour.Properties.copy(Blocks.IRON_BARS));
        registerPanelFamily("gold_panel", GOLD_PANELS, BlockBehaviour.Properties.copy(Blocks.IRON_BARS).strength(3.0F, 6.0F));
        registerPanelFamily("emerald_panel", EMERALD_PANELS, BlockBehaviour.Properties.copy(Blocks.IRON_BARS));
        registerPanelFamily("darkmetal_panel", DARKMETAL_PANELS, BlockBehaviour.Properties.copy(Blocks.IRON_BARS).strength(2.0F, 6.0F));
        registerPanelFamily("cloud_panel", CLOUD_PANELS, BlockBehaviour.Properties.copy(Blocks.IRON_BARS).strength(3.0F, 3.0F));
        registerCopperPanelFamily("copper_panel", BMWeatheringCopper.WeatherState.UNAFFECTED,false, COPPER_PANELS);
        registerCopperPanelFamily("exposed_copper_panel", BMWeatheringCopper.WeatherState.EXPOSED,false, EXPOSED_COPPER_PANELS);
        registerCopperPanelFamily("weathered_copper_panel", BMWeatheringCopper.WeatherState.WEATHERED,false, WEATHERED_COPPER_PANELS);
        registerCopperPanelFamily("oxidized_copper_panel", BMWeatheringCopper.WeatherState.OXIDIZED,false, OXIDIZED_COPPER_PANELS);
        registerCopperPanelFamily("waxed_copper_panel", BMWeatheringCopper.WeatherState.UNAFFECTED, true, WAXED_COPPER_PANELS);
        registerCopperPanelFamily("waxed_exposed_copper_panel", BMWeatheringCopper.WeatherState.EXPOSED, true, WAXED_EXPOSED_COPPER_PANELS);
        registerCopperPanelFamily("waxed_weathered_copper_panel", BMWeatheringCopper.WeatherState.WEATHERED,true, WAXED_WEATHERED_COPPER_PANELS);
        registerCopperPanelFamily("waxed_oxidized_copper_panel", BMWeatheringCopper.WeatherState.OXIDIZED,true, WAXED_OXIDIZED_COPPER_PANELS);
    }

    public static final List<List<RegistryObject<Block>>> PANELS = new ArrayList<>();
    static {
        PANELS.add(0, IRON_PANELS);
        PANELS.add(1, GOLD_PANELS);
        PANELS.add(2, EMERALD_PANELS);
        PANELS.add(3, DARKMETAL_PANELS);
        PANELS.add(4, CLOUD_PANELS);
        PANELS.add(5, COPPER_PANELS);
        PANELS.add(6, EXPOSED_COPPER_PANELS);
        PANELS.add(7, WEATHERED_COPPER_PANELS);
        PANELS.add(8, OXIDIZED_COPPER_PANELS);
        PANELS.add(9, WAXED_COPPER_PANELS);
        PANELS.add(10, WAXED_EXPOSED_COPPER_PANELS);
        PANELS.add(11, WAXED_WEATHERED_COPPER_PANELS);
        PANELS.add(12, WAXED_OXIDIZED_COPPER_PANELS);
    }

    private static void registerPanelFamily(String base, List<RegistryObject<Block>> out, BlockBehaviour.Properties properties) {
        for (Variant variant : PANEL_VARIANTS) {
            String name = base + variant.suffix();
                out.add(registerBlock(name, () -> variant.type() == null ? new TemplatePanelBlock(properties)
                        : new TemplatePanelBlock((byte)((int) variant.type()), properties)));
        }
    }

    private static void registerCopperPanelFamily(String base, BMWeatheringCopper.WeatherState state, boolean waxed, List<RegistryObject<Block>> out) {
        for (Variant variant : PANEL_VARIANTS) {
            String name = base + variant.suffix();
            BlockBehaviour.Properties properties = BlockBehaviour.Properties.copy(Blocks.IRON_BARS).sound(SoundType.COPPER)
                    .strength(3.0F, 6.0F);

            out.add(registerBlock(name, () -> variant.type() == null ? new BMWeatheringCopperPanelBlock(waxed, state, properties)
                        : new BMWeatheringCopperPanelBlock((byte)((int)variant.type()), waxed, state, properties)));
        }
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block>RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return BMItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    private static final Map<String, RegistryObject<Block>> BLOCK_MAP = new HashMap<>();
    static {
        BLOCKS.getEntries().forEach(entry -> {
                    if (entry.getId() != null) BLOCK_MAP.put(entry.getId().getPath(), entry);
                }
        );
    }

    public static RegistryObject<Block> getByName(String name) {
        return BLOCK_MAP.get(name);

    }
    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

    @OnlyIn(Dist.CLIENT)
    @SubscribeEvent
    public static void onModelBake(ModelEvent.ModifyBakingResult event) {
        Map<ResourceLocation, BakedModel> modelRegistry = event.getModels();
        IRON_BARS0.get().getStateDefinition()
                .getPossibleStates()
                .stream()
                .map(state -> Optional.ofNullable( IRON_BARS0.getId())
                        .map(rl -> new ModelResourceLocation(rl, BlockModelShaper.statePropertiesToString(state.getValues()))))
                .flatMap(Optional::stream)
                .forEach(location -> modelRegistry.put(location, new TemplateStainableBarsBlockEntityModel(modelRegistry.get(location))));
    }

    // supply methods

    public static @NotNull List<Block> formBarsBlockList() {
        List<Block> blocks = new ArrayList<>();
        for (List<RegistryObject<Block>> list : BMBlocks.BARS) for (RegistryObject<Block> block : list)
            if (!block.getId().getPath().equals("iron_bars")) blocks.add(block.get());
            else blocks.add(IRON_BARS0.get());
        return blocks;
    }

    public static @NotNull List<Block> formPanelBlockList() {
        List<Block> blocks = new ArrayList<>();
        for (List<RegistryObject<Block>> list : BMBlocks.PANELS) for (RegistryObject<Block> block : list) blocks.add(block.get());
        return blocks;
    }

}
