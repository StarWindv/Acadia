package top.starwindv.acadia.recipes.minecraft.smelting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class LeatherFromRottenFlesh implements RecipeTrait {
    @Override
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        smelting(Items.ROTTEN_FLESH, Items.LEATHER);
        SimpleCookingRecipeBuilder.blasting(
            Ingredient.of(Items.ROTTEN_FLESH),
            RecipeCategory.MISC,
            Items.LEATHER,
            0F,
            200
        ).unlockedBy("got:rotten_flesh", RecipeProvider.has(Items.ROTTEN_FLESH))
            .save(exporter);
    }
}
