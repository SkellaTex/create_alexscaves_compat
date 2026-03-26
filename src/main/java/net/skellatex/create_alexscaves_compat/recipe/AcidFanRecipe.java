package net.skellatex.create_alexscaves_compat.recipe;

import com.simibubi.create.content.processing.recipe.ProcessingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import net.minecraft.world.level.Level;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.RecipeWrapper;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class AcidFanRecipe extends ProcessingRecipe<AcidFanRecipe.AcidWrapper> {

    public AcidFanRecipe(ProcessingRecipeBuilder.ProcessingRecipeParams params) {
        super(CACRecipeTypes.CORRODING, params);
    }

    @Override
    public boolean matches(AcidWrapper inv, Level worldIn) {
        if (inv.isEmpty())
            return false;
        return ingredients.get(0)
                .test(inv.getItem(0));
    }

    @Override
    protected int getMaxInputCount() {
        return 1;
    }

    @Override
    protected int getMaxOutputCount() {
        return 12;
    }

    public static class AcidWrapper extends RecipeWrapper {
        public AcidWrapper() {
            super(new ItemStackHandler(1));
        }
    }
}
