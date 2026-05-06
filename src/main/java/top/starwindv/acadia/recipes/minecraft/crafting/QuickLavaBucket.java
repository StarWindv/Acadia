package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class QuickLavaBucket implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.LAVA_BUCKET, Items.OBSIDIAN, Items.BUCKET);
        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.MISC, Items.LAVA_BUCKET, 1)
            .requires(Items.OBSIDIAN)
            .requires(Items.BUCKET)
            .unlockedBy("got:obsidian", RecipeProvider.has(Items.OBSIDIAN))
            .save(exporter);
    }
}
