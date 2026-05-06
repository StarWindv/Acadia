package top.starwindv.acadia.traits;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.starwindv.acadia.Acadia;

import java.util.function.Consumer;

@SuppressWarnings({"unused", "LoggingSimilarMessage"})
public interface RecipeTrait {
    Logger LOGGER = LoggerFactory.getLogger(Acadia.MOD_ID);
    default void crafting(Item to, Item... from) {
        LOGGER.info("[Acadia DataGen | Crafting] {} -> {}", from, to);
    }
    default void smelting(Item from, Item to) {
        LOGGER.info("[Acadia DataGen | Smelting] {} -> {}", from, to);
    }
    default void blasting(Item from, Item to) {
        LOGGER.info("[Acadia DataGen | Blasting] {} -> {}", from, to);
    }
    default void smoking(Item from, Item to) {
        LOGGER.info("[Acadia DataGen | Smoking] {} -> {}", from, to);
    }
    void generateRecipe(Consumer<FinishedRecipe> exporter);
}
