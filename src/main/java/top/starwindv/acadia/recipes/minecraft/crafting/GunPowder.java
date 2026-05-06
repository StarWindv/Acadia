package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class GunPowder implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.GUNPOWDER, Items.SUGAR, Items.COAL);
        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.MISC, Items.GUNPOWDER, 2)
            .requires(Items.SUGAR)
            .requires(Items.COAL)
            .unlockedBy("got:COAL", RecipeProvider.has(Items.COAL))
            .save(exporter, "gunpowder_from_coal_and_sugar");

		crafting(Items.GUNPOWDER, Items.SUGAR, Items.CHARCOAL);
        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.MISC, Items.GUNPOWDER, 2)
            .requires(Items.SUGAR)
            .requires(Items.CHARCOAL)
            .unlockedBy("got:COAL", RecipeProvider.has(Items.CHARCOAL))
            .save(exporter, "gunpowder_from_charcoal_and_sugar");

    }
}

