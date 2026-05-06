package top.starwindv.acadia.recipes.minecraft.blasting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class QuartzFromSandstone implements RecipeTrait {
    @Override
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        blasting(Items.SANDSTONE, Items.QUARTZ);
        SimpleCookingRecipeBuilder.blasting(
            Ingredient.of(Items.SANDSTONE),
            RecipeCategory.MISC,
            Items.QUARTZ,
            0.3F,
            200
        ).unlockedBy("got:sandstone", RecipeProvider.has(Items.SANDSTONE))
            .save(exporter, "quartz_from_sandstone");

        blasting(Items.RED_SANDSTONE, Items.QUARTZ);
        SimpleCookingRecipeBuilder.blasting(
            Ingredient.of(Items.RED_SANDSTONE),
            RecipeCategory.MISC,
            Items.QUARTZ,
            0.3F,
            200
        ).unlockedBy("got:red_sandstone", RecipeProvider.has(Items.RED_SANDSTONE))
            .save(exporter, "quartz_from_red_sandstone");
    }
}
