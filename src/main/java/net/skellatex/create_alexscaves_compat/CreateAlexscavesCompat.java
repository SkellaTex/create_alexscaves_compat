package net.skellatex.create_alexscaves_compat;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.forgespi.language.IModFileInfo;
import net.minecraftforge.forgespi.locating.IModFile;
import net.minecraftforge.registries.RegisterEvent;
import net.skellatex.create_alexscaves_compat.recipe.CACFanProcessing;
import net.skellatex.create_alexscaves_compat.recipe.CACRecipeTypes;
import net.skellatex.create_alexscaves_compat.registry.CACItems;
import net.skellatex.create_alexscaves_compat.tags.CACTags;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


// The value here should match an entry in the META-INF/mods.toml file
@Mod("create_alexscaves_compat")
public class CreateAlexscavesCompat {
    public static final String ID = "create_alexscaves_compat";
    public static final String NAME = "Create: Alex's Caves Compat";
    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);


    public static ResourceLocation asResource(String path) {
        return new ResourceLocation(ID, path);
    }

    public CreateAlexscavesCompat() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        CACRecipeTypes.register(modEventBus);
        CACTags.setRegister();
        CACItems.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(CreateAlexscavesCompat::onRegister);
    }
    public static void onRegister(final RegisterEvent event) {
        CACFanProcessing.register();
    }


    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @Mod.EventBusSubscriber(modid = ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }

        @SubscribeEvent
        public static void addPackFinders(AddPackFindersEvent event) {
            if (event.getPackType() == PackType.CLIENT_RESOURCES) {
                IModFileInfo modFileInfo = ModList.get().getModFileById(CreateAlexscavesCompat.ID);
                if (modFileInfo == null) {
                    CreateAlexscavesCompat.LOGGER.error("Could not find Create: Alex's Caves Compat mod file info; built-in resource packs will be missing!");
                    return;
                }
                IModFile modFile = modFileInfo.getFile();
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(CreateAlexscavesCompat.asResource("cac_textures").toString(), Components.literal("CAC Textures"), false, id -> new ModFilePackResources(id, modFile, "resourcepacks/cac_textures"), PackType.CLIENT_RESOURCES, Pack.Position.TOP, PackSource.BUILT_IN);
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }
    }
}
