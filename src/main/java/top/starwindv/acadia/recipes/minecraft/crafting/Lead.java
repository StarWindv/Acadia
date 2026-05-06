package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class Lead implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.LEAD, Items.STRING);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.LEAD, 1)
            .pattern("ll ")
            .pattern("ll ")
            .pattern("  l")
            .define('l', Items.STRING)
            .group("tool")
            .unlockedBy("got:gold_string", RecipeProvider.has(Items.STRING))
            .save(exporter);
    }
}

