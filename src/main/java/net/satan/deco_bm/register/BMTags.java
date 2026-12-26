package net.satan.deco_bm.register;

import com.google.common.collect.ImmutableBiMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import net.satan.deco_bm.satans_deco_bm;

public class BMTags {
    public static class CItems {
        public static final TagKey<Item> BARS = tag("bars");
        public static final TagKey<Item> IRON_BARS = tag("bars/iron");
        public static final TagKey<Item> GOLD_BARS = tag("bars/gold");
        public static final TagKey<Item> EMERALD_BARS = tag("bars/emerald");
        public static final TagKey<Item> COPPER_BARS = tag("bars/copper");
        public static final TagKey<Item> EXPOSED_COPPER_BARS = tag("bars/exposed_copper");
        public static final TagKey<Item> WEATHERED_COPPER_BARS = tag("bars/weathered_copper");
        public static final TagKey<Item> OXIDIZED_COPPER_BARS = tag("bars/oxidized_copper");
        public static final TagKey<Item> WAXED_COPPER_BARS = tag("bars/waxed_copper");
        public static final TagKey<Item> WAXED_EXPOSED_COPPER_BARS = tag("bars/waxed_exposed_copper");
        public static final TagKey<Item> WAXED_WEATHERED_COPPER_BARS = tag("bars/waxed_weathered_copper");
        public static final TagKey<Item> WAXED_OXIDIZED_COPPER_BARS = tag("bars/waxed_oxidized_copper");

        public static final TagKey<Item> COPPER_INGOTS = tag("ingots/copper");
        public static final TagKey<Item> GOLD_INGOTS = tag("ingots/gold");
        public static final TagKey<Item> IRON_INGOTS = tag("ingots/iron");
        public static final TagKey<Item> WOODEN_RODS = tag("rods/wooden");

        private static TagKey<Item> tag(String name) {return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", name));}
    }

    public static class BMItems {
        public static final TagKey<Item> DARKMETAL_BARS = tag("bars/darkmetal");
        public static final TagKey<Item> CLOUD_BARS = tag("bars/cloud");

        public static final TagKey<Item> PANELS = tag("panels");
        public static final TagKey<Item> IRON_PANELS = tag("panels/iron");
        public static final TagKey<Item> GOLD_PANELS = tag("panels/gold");
        public static final TagKey<Item> EMERALD_PANELS = tag("panels/emerald");
        public static final TagKey<Item> DARKMETAL_PANELS = tag("panels/darkmetal");
        public static final TagKey<Item> CLOUD_PANELS= tag("panels/cloud");
        public static final TagKey<Item> COPPER_PANELS = tag("panels/copper");
        public static final TagKey<Item> EXPOSED_COPPER_PANELS = tag("panels/exposed_copper");
        public static final TagKey<Item> WEATHERED_COPPER_PANELS = tag("panels/weathered_copper");
        public static final TagKey<Item> OXIDIZED_COPPER_PANELS = tag("panels/oxidized_copper");
        public static final TagKey<Item> WAXED_COPPER_PANELS = tag("panels/waxed_copper");
        public static final TagKey<Item> WAXED_EXPOSED_COPPER_PANELS = tag("panels/waxed_exposed_copper");
        public static final TagKey<Item> WAXED_WEATHERED_COPPER_PANELS = tag("panels/waxed_weathered_copper");
        public static final TagKey<Item> WAXED_OXIDIZED_COPPER_PANELS = tag("panels/waxed_oxidized_copper");

        //as of now it mean to represent vanilla panes only as anything else wasn't tested.
        public static final TagKey<Item> PANES_TO_STAIN_BARS = tag("panes_to_stain_bars");

        private static TagKey<Item> tag(String name) {return ItemTags.create(ResourceLocation.fromNamespaceAndPath(satans_deco_bm.MODID, name));}


    }

    public static ImmutableBiMap<String, TagKey<Item>> BARS_TO_TAG = ImmutableBiMap.<String, TagKey<Item>>builder()
            .put("bars", CItems.BARS)
            .put("iron", CItems.IRON_BARS)
            .put("gold", CItems.GOLD_BARS)
            .put("emerald", CItems.EMERALD_BARS)
            .put("copper", CItems.COPPER_BARS)
            .put("exposedcopper", CItems.EXPOSED_COPPER_BARS)
            .put("weatheredcopper", CItems.WEATHERED_COPPER_BARS)
            .put("oxidizedcopper", CItems.OXIDIZED_COPPER_BARS)
            .put("waxedcopper", CItems.WAXED_COPPER_BARS)
            .put("waxedexposedcopper", CItems.WAXED_EXPOSED_COPPER_BARS)
            .put("waxedweatheredcopper", CItems.WAXED_WEATHERED_COPPER_BARS)
            .put("waxedoxidizedcopper", CItems.WAXED_OXIDIZED_COPPER_BARS)
            .put("darkmetal", BMItems.DARKMETAL_BARS)
            .put("cloud", BMItems.CLOUD_BARS)
            .build();

    public static ImmutableBiMap<String, TagKey<Item>> PANEL_TO_TAG = ImmutableBiMap.<String, TagKey<Item>>builder()
            .put("panels", BMItems.PANELS)
            .put("iron", BMItems.IRON_PANELS)
            .put("gold", BMItems.GOLD_PANELS)
            .put("emerald", BMItems.EMERALD_PANELS)
            .put("copper", BMItems.COPPER_PANELS)
            .put("exposedcopper", BMItems.EXPOSED_COPPER_PANELS)
            .put("weatheredcopper", BMItems.WEATHERED_COPPER_PANELS)
            .put("oxidizedcopper", BMItems.OXIDIZED_COPPER_PANELS)
            .put("waxedcopper", BMItems.WAXED_COPPER_PANELS)
            .put("waxedexposedcopper", BMItems.WAXED_EXPOSED_COPPER_PANELS)
            .put("waxedweatheredcopper", BMItems.WAXED_WEATHERED_COPPER_PANELS)
            .put("waxedoxidizedcopper", BMItems.WAXED_OXIDIZED_COPPER_PANELS)
            .put("darkmetal", BMItems.DARKMETAL_PANELS)
            .put("cloud", BMItems.CLOUD_PANELS)
            .build();

}
