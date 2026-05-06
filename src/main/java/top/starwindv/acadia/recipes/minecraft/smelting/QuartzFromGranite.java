package top.starwindv.acadia.recipes.minecraft.smelting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class QuartzFromGranite implements RecipeTrait {
    @Override
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        smelting(Items.GRANITE, Items.QUARTZ);
        SimpleCookingRecipeBuilder.blasting(
            Ingredient.of(Items.GRANITE),
            RecipeCategory.MISC,
            Items.QUARTZ,
            0.3F,
            200
        ).unlockedBy("got:granite", RecipeProvider.has(Items.GRANITE))
            .save(exporter);
    }
}
