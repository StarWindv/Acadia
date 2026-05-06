package top.starwindv.acadia.recipes.minecraft.crafting;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import top.starwindv.acadia.traits.RecipeTrait;

import java.util.List;
import java.util.function.Consumer;

public class DecomposeWool implements RecipeTrait {
    private static final List<Item> wools = List.of(
        Items.WHITE_WOOL,
        Items.ORANGE_WOOL,
        Items.MAGENTA_WOOL,
        Items.LIGHT_BLUE_WOOL,
        Items.YELLOW_WOOL,
        Items.LIME_WOOL,
        Items.PINK_WOOL,
        Items.GRAY_WOOL,
        Items.LIGHT_GRAY_WOOL,
        Items.CYAN_WOOL,
        Items.PURPLE_WOOL,
        Items.BLUE_WOOL,
        Items.BROWN_WOOL,
        Items.GREEN_WOOL,
        Items.RED_WOOL,
        Items.BLACK_WOOL
    );
    public void generateRecipe(Consumer<FinishedRecipe> exporter) {
        for (Item wool : DecomposeWool.wools) {
            this.template(wool, exporter);
        }
    }

    private void template(Item input, Consumer<FinishedRecipe> exporter) {
        String name = input.toString();
        crafting(Items.STRING, input);
        ShapelessRecipeBuilder
            .shapeless(RecipeCategory.MISC, Items.STRING, 4)
            .requires(input)
            .unlockedBy(String.format("got: %s", name), RecipeProvider.has(input))
            .save(exporter, name + "_to_minecraft_string"); // byd id 不能重, 简直诡异
    }
}

