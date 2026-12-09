package dev.metallurgists.metallurgica.registry;

import com.simibubi.create.AllCreativeModeTabs;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import com.tterrag.registrate.util.entry.RegistryEntry;
import dev.metallurgists.metallurgica.Metallurgica;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static dev.metallurgists.metallurgica.Metallurgica.makeDescriptionId;

@EventBusSubscriber(modid = Metallurgica.MOD_ID)
public class MetallurgicaCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Metallurgica.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = CREATIVE_TABS.register("main", () -> CreativeModeTab.builder()
            .withTabsBefore(AllCreativeModeTabs.BASE_CREATIVE_TAB.getId())
            .title(Component.translatable(makeDescriptionId("creative_mode_tab", "main")))
            .icon(MetallurgicaItems.HEMATITE::asStack)
            .build());

    public record Section(String id, List<List<ItemLike>> items) {}

    public static List<Section> sections() {
        return List.of(
                new Section("minerals", List.of(
                        List.of(MetallurgicaItems.HEMATITE)
                )),
                new Section("metals", List.of(
                        List.of(MetallurgicaItems.COBALT_INGOT, MetallurgicaItems.COBALT_NUGGET, MetallurgicaItems.COBALT_SHEET, MetallurgicaItems.COBALT_DUST)
                ))
        );
    }

    @SubscribeEvent
    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTab() == MAIN.get()) {
            Set<Item> sorted = new HashSet<>();
            for (Section section : sections()) {
                for (List<ItemLike> like : section.items()) {
                    for (ItemLike item : like) {
                        event.accept(item, CreativeModeTab.TabVisibility.PARENT_TAB_ONLY);
                        sorted.add(item.asItem());
                    }
                }
            }

            for (RegistryEntry<Item, ?> item : Metallurgica.REGISTRATE.getAll(Registries.ITEM)) {
                if (item.get() instanceof SequencedAssemblyItem || sorted.contains(item.get())) {
                    continue;
                }
                event.accept(item.get(), CreativeModeTab.TabVisibility.PARENT_TAB_ONLY);
            }
        }
    }
}
