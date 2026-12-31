package dev.mattidragon.tlaapi.impl.emi;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.recipe.EmiRecipeSorting;
import dev.mattidragon.tlaapi.api.recipe.TlaCategory;
import net.minecraft.text.Text;

import java.util.Comparator;

class TlaEmiRecipeCategory extends EmiRecipeCategory {
    final TlaCategory category;

    public TlaEmiRecipeCategory(TlaCategory category) {
        super(category.id(),
                EmiUtils.iconToRenderable(category.icon()),
                EmiUtils.iconToRenderable(category.simpleIcon()),
                getComparator(category));
        this.category = category;
    }

    private static Comparator<EmiRecipe> getComparator(TlaCategory category) {
        if (category.recipeComparator() == null) return EmiRecipeSorting.none();
        return Comparator.comparing(recipe -> {
            if (recipe instanceof TlaEmiRecipe tlaRecipe) {
                return tlaRecipe.getUnderlying();
            }
            return null;
        }, Comparator.nullsLast(category.recipeComparator()));
    }

    @Override
    public Text getName() {
        return category.name();
    }
}
