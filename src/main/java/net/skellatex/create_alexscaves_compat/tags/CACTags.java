package net.skellatex.create_alexscaves_compat.tags;

import com.simibubi.create.Create;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.skellatex.create_alexscaves_compat.CreateAlexscavesCompat;

public class CACTags {

    public static final TagKey<Block> FAN_ACID_PROCESSING_TAG = cacTag("fan_processing_catalysts/corroding", Registries.BLOCK);
    public static final TagKey<Fluid> FAN_ACID_PROCESSING_FLUID_TAG = cacTag("fan_processing_catalysts/corroding", Registries.FLUID);


    private static <F> TagKey<F> cacTag(String name, ResourceKey<Registry<F>> key) {
        return TagKey.create(key, new ResourceLocation(CreateAlexscavesCompat.ID, name));
    }

    private static <F> TagKey<F> forgeTag(String name, ResourceKey<Registry<F>> key) {
        return TagKey.create(key, new ResourceLocation("forge", name));
    }

    private static <F> TagKey<F> createTag(String name, ResourceKey<Registry<F>> key) {
        return TagKey.create(key, new ResourceLocation(Create.ID, name));
    }

    public static void setRegister() {}

}