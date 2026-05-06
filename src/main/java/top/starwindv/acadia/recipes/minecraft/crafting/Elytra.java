package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class Elytra implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.ELYTRA, Items.PHANTOM_MEMBRANE, Items.STICK, Items.ENDER_EYE, Items.STRING);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.ELYTRA, 1)
            .pattern("ppp")
            .pattern("ses")
            .pattern("t t")
            .define('p', Items.PHANTOM_MEMBRANE)
            .define('s', Items.STICK)
            .define('e', Items.ENDER_EYE)
            .define('t', Items.STRING)
            .unlockedBy("got:ender_eye", RecipeProvider.has(Items.ENDER_EYE))
            .save(exporter);
    }
}
