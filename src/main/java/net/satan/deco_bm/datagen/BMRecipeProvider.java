package net.satan.deco_bm.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.registries.RegistryObject;

import net.satan.deco_bm.datagen.util.BMSupGen;
import net.satan.deco_bm.register.BMBlocks;
import net.satan.deco_bm.register.BMTags;
import net.satan.deco_bm.satans_deco_bm;

import java.util.List;
import java.util.function.Consumer;

public class BMRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public BMRecipeProvider(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> recipe) {
      //bars
        for(List<RegistryObject<Block>> list : BMBlocks.BARS) for (int i=0; i<list.size(); i++) {
            assert list.get(i).getId() != null;
            TagKey<Item> tag = BMTags.BARS_TO_TAG.get(list.get(i).getId().getPath().replace("bars", "")
                    .replaceAll("[\\d_]", ""));

            if(i==0){
                stonecutterTag(recipe, RecipeCategory.DECORATIONS, list.get(i).get(), tag, 1, list.get(i).get());
            } else {
                barsMaking(recipe, RecipeCategory.DECORATIONS, list.get(i).get(), list.get(i-1).get(), 1, list.get(0).get(), tag);
            }
            if(list.get(i).getId().getPath().contains("waxed_")){
                waxedMaking(recipe, RecipeCategory.DECORATIONS, list.get(i).get(), BMSupGen.getBMNonWaxed(list.get(i)).get(), list.get(0).get());
            }
        }

        //panels
        for(List<RegistryObject<Block>> list : BMBlocks.PANELS) for (int i=0; i<list.size(); i++) {
            assert list.get(i).getId() != null;
            TagKey<Item> tag = BMTags.PANEL_TO_TAG.get(list.get(i).getId().getPath().replace("panel", "")
                    .replaceAll("[\\d_]", ""));
            if(i!=0) {
                barsMaking(recipe, RecipeCategory.DECORATIONS, list.get(i).get(), list.get(i - 1).get(), 1, list.get(0).get(), tag);
            } else {
                stonecutterTag(recipe, RecipeCategory.DECORATIONS, list.get(i).get(), tag, 1, list.get(i).get());
            }
            if(list.get(i).getId().getPath().contains("waxed_")){
                waxedMaking(recipe, RecipeCategory.DECORATIONS, list.get(i).get(), BMSupGen.getBMNonWaxed(list.get(i)).get(), list.get(0).get());
            }
        }
    }

    protected static void barsMaking (Consumer<FinishedRecipe> recipe, RecipeCategory category, ItemLike result,
                                     ItemLike ingredient, int amount, ItemLike unlock, TagKey<Item> ingredient1) {
        ShapelessRecipeBuilder.shapeless(category, result, amount).requires(ingredient)
                .unlockedBy(getHasName(unlock), has(unlock))
                .save(recipe);
        stonecutterTag(recipe, category, result, ingredient1, amount, unlock);
    }

    protected static void waxedMaking(Consumer<FinishedRecipe> recipe, RecipeCategory category, ItemLike result,
                                      ItemLike ingredient, ItemLike unlock) {
        ShapelessRecipeBuilder.shapeless(category, result, 1).requires(ingredient).requires(Items.HONEYCOMB)
                .unlockedBy(getHasName(unlock), has(unlock))
                .save(recipe, satans_deco_bm.MODID+":" + getItemName(result) + "_waxing");
    }

    protected static void stonecutterTag(Consumer<FinishedRecipe> recipe, RecipeCategory category, ItemLike result,
                                         TagKey<Item> ingredient, int amount, ItemLike unlock) {
        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ingredient), category, result, amount)
                .unlockedBy(getHasName(unlock), has(unlock))
                .save(recipe,  satans_deco_bm.MODID+":" + getItemName(result) + "_stonecutting_from_"
                        + ingredient.toString().replaceAll("[^a-z0-9._-]", "").replace("ageyminecraftitem",""));
    }
}