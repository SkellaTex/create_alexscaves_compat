package net.skellatex.create_alexscaves_compat.registry;

import net.minecraft.world.item.*;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.skellatex.create_alexscaves_compat.CreateAlexscavesCompat;

import java.util.function.Function;
import java.util.function.Supplier;

public class CACItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CreateAlexscavesCompat.ID);


    public static final RegistryObject<Item> INCOMPLETE_NOTOR_GIZMO = ITEMS.register("incomplete_notor_gizmo",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> INCOMPLETE_CHARRED_REMNANT = ITEMS.register("incomplete_charred_remnant",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> INCOMPLETE_DEPTH_CHARGE = ITEMS.register("incomplete_depth_charge",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> INCOMPLETE_OCCULT_GEM = ITEMS.register("incomplete_occult_gem",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> INCOMPLETE_POLYMER_PLATE = ITEMS.register("incomplete_polymer_plate",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> INCOMPLETE_TELECORE = ITEMS.register("incomplete_telecore",
            () -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    public static Supplier<? extends Item> compat(String modid, Function<Item.Properties, ? extends Item> supplier, Item.Properties properties) {
        if (ModList.get().isLoaded(modid)) return () -> supplier.apply(properties);
        return () -> new Item(properties);
    }
}
