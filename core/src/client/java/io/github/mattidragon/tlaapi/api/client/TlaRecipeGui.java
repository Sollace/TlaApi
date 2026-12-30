package io.github.mattidragon.tlaapi.api.client;

import dev.mattidragon.tlaapi.api.recipe.TlaRecipe;
import dev.mattidragon.tlaapi.impl.PluginsExtend;
import io.github.mattidragon.tlaapi.api.client.gui.GuiBuilder;

/**
 * Builds a GUI for a recipe.
 */
@PluginsExtend
public interface TlaRecipeGui<R extends TlaRecipe> {
    /**
     * Builds the GUI for this recipe.
     * @see GuiBuilder
     */
    void buildGui(R recipe, GuiBuilder builder);
}
