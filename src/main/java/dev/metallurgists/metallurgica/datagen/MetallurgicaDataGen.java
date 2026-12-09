package dev.metallurgists.metallurgica.datagen;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.simibubi.create.foundation.utility.FilesHelper;
import com.tterrag.registrate.providers.ProviderType;
import dev.metallurgists.metallurgica.Metallurgica;
import dev.metallurgists.metallurgica.datagen.loot.MetallurgicaGLMProvider;
import dev.metallurgists.metallurgica.datagen.tag.MetallurgicaBiomeTagProvider;
import dev.metallurgists.metallurgica.datagen.tag.MetallurgicaRegistrateTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

@EventBusSubscriber(modid = Metallurgica.MOD_ID)
public class MetallurgicaDataGen {

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void gatherDataHighPriority(GatherDataEvent event) {
        if (event.getMods().contains(Metallurgica.MOD_ID))
            addExtraRegistrateData();
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        PackOutput output = event.getGenerator().getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        DataGenerator gen = event.getGenerator();

        event.addProvider(new MetallurgicaGLMProvider(output, lookupProvider));
        event.addProvider(new MetallurgicaBiomeTagProvider(output, lookupProvider, existingFileHelper));
    }

    private static void addExtraRegistrateData() {
        MetallurgicaRegistrateTags.addGenerators();

        Metallurgica.REGISTRATE.addDataGenerator(ProviderType.LANG, provider -> {
            BiConsumer<String, String> langConsumer = provider::add;
            provideDefaultLang("interface", langConsumer);
            provideDefaultLang("tooltips", langConsumer);
            providePonderLang(langConsumer);
        });
    }

    private static void providePonderLang(BiConsumer<String, String> consumer) {
        //PonderIndex.addPlugin(new MetallurgicaPonderPlugin());
        //PonderIndex.getLangAccess().provideLang(Metallurgica.MOD_ID, consumer);
    }

    private static void provideDefaultLang(String fileName, BiConsumer<String, String> consumer) {
        String path = "assets/metallurgica/lang/default/" + fileName + ".json";
        JsonElement jsonElement = FilesHelper.loadJsonResource(path);
        if (jsonElement == null) {
            throw new IllegalStateException(String.format("Could not find default lang file: %s", path));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue().getAsString();
            consumer.accept(key, value);
        }
    }
}
