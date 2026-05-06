package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class EnchantedGolderApple implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.ENCHANTED_GOLDEN_APPLE, Items.GOLD_BLOCK, Items.APPLE);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.ENCHANTED_GOLDEN_APPLE, 1)
            .pattern("ggg")
            .pattern("gag")
            .pattern("ggg")
            .define('g', Items.GOLD_BLOCK)
            .define('a', Items.APPLE)
            .group("food")
            .unlockedBy("got:gold_block", RecipeProvider.has(Items.GOLD_BLOCK))
            .save(exporter);
    }
}
