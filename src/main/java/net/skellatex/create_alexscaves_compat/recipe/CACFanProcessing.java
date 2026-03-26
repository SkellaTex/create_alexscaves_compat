package net.skellatex.create_alexscaves_compat.recipe;

import com.github.alexmodguy.alexscaves.client.particle.ACParticleRegistry;
import com.github.alexmodguy.alexscaves.server.misc.ACDamageTypes;
import com.simibubi.create.api.registry.CreateBuiltInRegistries;
import com.simibubi.create.content.kinetics.fan.processing.FanProcessingType;
import com.simibubi.create.foundation.recipe.RecipeApplier;
import it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap;
import net.createmod.catnip.theme.Color;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.skellatex.create_alexscaves_compat.CreateAlexscavesCompat;
import net.skellatex.create_alexscaves_compat.tags.CACTags;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;
import java.util.Optional;

public class CACFanProcessing {
    public static final CorrodingType CORRODING = register("corroding", new CorrodingType());

    static {
        Object2ReferenceOpenHashMap<String, FanProcessingType> map = new Object2ReferenceOpenHashMap<>();
        map.put("CORRODING", CORRODING);
        map.trim();
    }

    private static <T extends FanProcessingType> T register(String id, T type) {
        return Registry.register(CreateBuiltInRegistries.FAN_PROCESSING_TYPE, CreateAlexscavesCompat.asResource(id), type);
    }

    public static class CorrodingType implements FanProcessingType {
        private static final AcidFanRecipe.AcidWrapper ACID_WRAPPER = new AcidFanRecipe.AcidWrapper();

        @Override
        public boolean isValidAt(Level level, BlockPos pos) {
            FluidState fluidState = level.getFluidState(pos);
            if (fluidState.is(CACTags.FAN_ACID_PROCESSING_FLUID_TAG)) {
                return true;
            }
            BlockState blockState = level.getBlockState(pos);
            return blockState.is(CACTags.FAN_ACID_PROCESSING_TAG);
        }

        @Override
        public int getPriority() {
            return 2000;
        }

        @Override
        public boolean canProcess(ItemStack stack, Level level) {
            ACID_WRAPPER.setItem(0, stack);
            Optional<AcidFanRecipe> recipe = CACRecipeTypes.CORRODING.find(ACID_WRAPPER, level);
            return recipe.isPresent();
        }

        @Override
        @Nullable
        public List<ItemStack> process(ItemStack stack, Level level) {
            ACID_WRAPPER.setItem(0, stack);
            Optional<AcidFanRecipe> recipe = CACRecipeTypes.CORRODING.find(ACID_WRAPPER, level);
            return recipe.map(corrodingFanRecipe -> RecipeApplier.applyRecipeOn(level, stack, corrodingFanRecipe, false)).orElse(null);
        }

        @Override
        public void spawnProcessingParticles(Level level, Vec3 pos) {
            if (level.random.nextInt(8) != 0)
                return;
            Vector3f color = new Color(0x1EC60F).asVectorF();
            level.addParticle(new DustParticleOptions(color, 1), pos.x + (level.random.nextFloat() - .5f) * .5f,
                    pos.y + .5f, pos.z + (level.random.nextFloat() - .5f) * .5f, 0, 1 / 8f, 0);
            level.addParticle(ACParticleRegistry.ACID_DROP.get(), pos.x + (level.random.nextFloat() - .5f) * .5f, pos.y + .5f,
                    pos.z + (level.random.nextFloat() - .5f) * .5f, 0, 1 / 8f, 0);
        }

        @Override
        public void morphAirFlow(AirFlowParticleAccess particleAccess, RandomSource random) {
            particleAccess.setColor(Color.mixColors(0x1EC60F, 0x60EE00, random.nextFloat()));
            particleAccess.setAlpha(1f);
            if (random.nextFloat() < 1 / 128f)
                particleAccess.spawnExtraParticle(ACParticleRegistry.ACID_DROP.get(), .125f);
        }

        @Override
        public void affectEntity(Entity entity, Level level) {
            if (level.isClientSide) {
                return;
            }

            if (entity.isAlive()) {
                entity.hurt(entity.damageSources().source(ACDamageTypes.ACID), 2.0F);
            }
        }
    }
    public static void register() {}
}