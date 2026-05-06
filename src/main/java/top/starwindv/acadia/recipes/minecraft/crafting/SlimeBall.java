package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class SlimeBall implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.SLIME_BALL, Items.EGG, Items.SUGAR);
        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.MISC, Items.SLIME_BALL, 2)
            .requires(Items.EGG)
            .requires(Items.SUGAR)
            .unlockedBy("got:egg", RecipeProvider.has(Items.EGG))
            .unlockedBy("got:sugar", RecipeProvider.has(Items.SUGAR))
            .save(exporter);
    }
}
