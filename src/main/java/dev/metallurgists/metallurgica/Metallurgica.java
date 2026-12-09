package dev.metallurgists.metallurgica;

import com.mojang.logging.LogUtils;
import dev.metallurgists.metallurgica.foundation.registrate.MetallurgicaRegistrate;
import dev.metallurgists.metallurgica.lang.MetallurgicaLang;
import dev.metallurgists.metallurgica.registry.MetallurgicaCreativeTabs;
import dev.metallurgists.metallurgica.registry.MetallurgicaItems;
import dev.metallurgists.metallurgica.registry.MetallurgicaLootModifiers;
import net.createmod.catnip.lang.FontHelper;
import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import org.jetbrains.annotations.Contract;
import org.slf4j.Logger;

import static com.simibubi.create.foundation.item.TooltipHelper.styleFromColor;

@Mod(Metallurgica.MOD_ID)
@EventBusSubscriber(modid = Metallurgica.MOD_ID)
public class Metallurgica {
    public static final String MOD_ID = "metallurgica";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final FontHelper.Palette PALETTE = new FontHelper.Palette(styleFromColor(0x859cb5), styleFromColor(0xcbe9f5));

    public static final MetallurgicaRegistrate REGISTRATE = MetallurgicaRegistrate.create(MOD_ID);

    
    public Metallurgica(IEventBus modEventBus, ModContainer modContainer) {
        REGISTRATE.registerEventListeners(modEventBus);
        MetallurgicaLootModifiers.init(modEventBus);

        MetallurgicaItems.init();
        MetallurgicaCreativeTabs.CREATIVE_TABS.register(modEventBus);
    }
    
    @SubscribeEvent
    public static void onServerStart(ServerAboutToStartEvent event) {
        LOGGER.info("Thanks for using Metallurgica! Expect a severe lack of ores in your world :3");
    }

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        var message = MetallurgicaLang.builder()
                .add(Component.literal("Metallurgica is currently in ").setStyle(PALETTE.primary()))
                .add(Component.literal("alpha").withStyle(PALETTE.highlight()))
                .add(Component.literal(". Expect bugs and changes every update.").setStyle(PALETTE.primary()));
        player.sendSystemMessage(message.component());
    }

    @Contract("_ -> new")
    public static ResourceLocation location(String path) {
        if (path.contains(":")) {
            return ResourceLocation.tryParse(path);
        }
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    @Contract("_ -> new")
    public static ResourceLocation common(String path) {
        return path.contains(":")
                ? ResourceLocation.tryParse(path)
                : ResourceLocation.fromNamespaceAndPath("c", path);
    }

    public static String makeDescriptionId(String base, String name) {
        return Util.makeDescriptionId(base, location(name));
    }

    public static Component makeTranslation(String base, String name) {
        return Component.translatable(makeDescriptionId(base, name));
    }
}
