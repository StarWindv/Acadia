package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class Saddle implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.SADDLE, Items.LEATHER, Items.STRING);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.SADDLE, 1)
            .pattern("l l")
            .pattern("lll")
            .pattern("s s")
            .define('l', Items.LEATHER)
            .define('s', Items.STRING)
            .group("misc")
            .unlockedBy("", RecipeProvider.has(Items.LEATHER))
            .save(exporter);
    }
}
