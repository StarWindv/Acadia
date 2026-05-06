package top.starwindv.acadia.recipes;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipes.FinishedRecipe;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

import top.starwindv.acadia.recipes.minecraft.blasting.*;
import top.starwindv.acadia.recipes.minecraft.crafting.*;
import top.starwindv.acadia.recipes.minecraft.smelting.*;
import top.starwindv.acadia.traits.RecipeTrait;


public class RecipeBuilder extends FabricRecipeProvider {
    public RecipeBuilder(FabricDataOutput output) {
        super(output);
    }

    private static final List<Supplier<RecipeTrait>> class_funcs = List.of(
        QuickLavaBucket::new,
        DecomposeWool::new,
        EnchantedGolderApple::new,
        Saddle::new,
        BlazePowder::new,
        BlazeRod::new,
        PackedMud::new,
        QuartzFromGranite::new,
        LeatherFromRottenFlesh::new,
        PhantomMembrane::new,
        Elytra::new,
        NameTag::new,
        GunPowder::new,
        Lead::new,
        TNT::new,
        SlimeBall::new,
        QuartzFromSandstone::new
    );

    @Override
    public void buildRecipes(Consumer<FinishedRecipe> exporter) {
        for (Supplier<RecipeTrait> cls : class_funcs) {
            cls.get().generateRecipe(exporter);
        }
    }
}

