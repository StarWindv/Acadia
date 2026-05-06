package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.function.Consumer;

public class PackedMud implements RecipeTrait {
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        crafting(Items.PACKED_MUD, Items.MUD, Items.WHEAT);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, Items.PACKED_MUD, 8)
            .pattern("ddd")
            .pattern("dwd")
            .pattern("ddd")
            .define('d', Items.MUD)
            .define('w', Items.WHEAT)
            .unlockedBy("", RecipeProvider.has(Items.MUD))
            .save(exporter);
    }
}
