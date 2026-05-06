package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class BlazeRod implements RecipeTrait {
    @Override
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.BLAZE_ROD, Items.BLAZE_POWDER);
        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.MISC, Items.BLAZE_ROD, 1)
            .requires(Items.BLAZE_POWDER)
            .requires(Items.BLAZE_POWDER)
            .unlockedBy("got:blaze_powder", RecipeProvider.has(Items.BLAZE_POWDER))
            .save(exporter);
    }
}
