package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class NameTag implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.NAME_TAG, Items.IRON_NUGGET, Items.PAPER);
        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.TOOLS, Items.NAME_TAG, 1)
            .requires(Items.PAPER)
            .requires(Items.IRON_NUGGET)
            .unlockedBy("got:iron_nugget", RecipeProvider.has(Items.IRON_NUGGET))
            .save(exporter, "nametag_from_iron_nugget");

        crafting(Items.NAME_TAG, Items.GOLD_NUGGET, Items.PAPER);
        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.TOOLS, Items.NAME_TAG, 1)
            .requires(Items.PAPER)
            .requires(Items.GOLD_NUGGET)
            .unlockedBy("got:gold_nugget", RecipeProvider.has(Items.GOLD_NUGGET))
            .save(exporter, "nametag_from_gold_nugget");
    }
}
