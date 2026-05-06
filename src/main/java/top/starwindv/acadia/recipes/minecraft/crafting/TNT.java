package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class TNT implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.TNT, Items.PAPER, Items.GUNPOWDER, Items.SUGAR);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Items.TNT, 1)
            .pattern("ppp")
            .pattern("gsg")
            .pattern("ppp")
            .define('p', Items.PAPER)
            .define('g', Items.GUNPOWDER)
            .define('s', Items.SUGAR)
            .group("redstone")
            .unlockedBy("got:paper", RecipeProvider.has(Items.PAPER))
            .unlockedBy("got:gunpowder", RecipeProvider.has(Items.GUNPOWDER))
            .save(exporter);
    }
}
