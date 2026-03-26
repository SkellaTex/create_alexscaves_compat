package net.skellatex.create_alexscaves_compat.jei;

import com.github.alexmodguy.alexscaves.server.block.fluid.ACFluidRegistry;
import com.simibubi.create.compat.jei.category.ProcessingViaFanCategory;
import com.simibubi.create.compat.jei.category.animations.AnimatedKinetics;
import com.simibubi.create.content.kinetics.fan.processing.SplashingRecipe;
import net.createmod.catnip.gui.element.GuiGameElement;
import net.minecraft.client.gui.GuiGraphics;
import net.skellatex.create_alexscaves_compat.recipe.AcidFanRecipe;
import org.jetbrains.annotations.NotNull;

public class AcidFanCategory extends ProcessingViaFanCategory.MultiOutput<AcidFanRecipe> {

    public AcidFanCategory(Info<AcidFanRecipe> info) {
        super(info);
    }

    @Override
    protected void renderAttachedBlock(@NotNull GuiGraphics graphics) {
        GuiGameElement.of(ACFluidRegistry.ACID_FLUID_SOURCE.get())
                .scale(SCALE)
                .atLocal(0, 0, 2)
                .lighting(AnimatedKinetics.DEFAULT_LIGHTING)
                .render(graphics);
    }

}