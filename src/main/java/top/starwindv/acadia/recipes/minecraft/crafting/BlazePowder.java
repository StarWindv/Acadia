package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class BlazePowder implements RecipeTrait {
    @Override
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.BLAZE_POWDER, Items.REDSTONE, Items.GUNPOWDER);
        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.MISC, Items.BLAZE_POWDER, 1)
            .requires(Items.REDSTONE)
            .requires(Items.GUNPOWDER)
            .unlockedBy("got:redstone", RecipeProvider.has(Items.REDSTONE))
            .unlockedBy("got:gunpowder", RecipeProvider.has(Items.GUNPOWDER))
            .save(exporter);
    }
}
