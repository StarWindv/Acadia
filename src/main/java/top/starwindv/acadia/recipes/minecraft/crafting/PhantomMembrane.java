package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class PhantomMembrane implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.PHANTOM_MEMBRANE, Items.LEATHER);
        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.MISC, Items.PHANTOM_MEMBRANE, 2)
            .requires(Items.LEATHER)
            .unlockedBy("got:leather", RecipeProvider.has(Items.LEATHER))
            .save(exporter);
    }
}
