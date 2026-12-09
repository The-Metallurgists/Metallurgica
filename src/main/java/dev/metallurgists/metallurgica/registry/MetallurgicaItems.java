package dev.metallurgists.metallurgica.registry;

import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import dev.metallurgists.metallurgica.Metallurgica;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.Tags;

public class MetallurgicaItems {

    public static final ItemEntry<Item>
            HEMATITE = mineral("hematite", MetMaterial.HEMATITE);

    private static ItemEntry<SequencedAssemblyItem> registerSequencedItem(String path) {
        return Metallurgica.REGISTRATE.item(path, SequencedAssemblyItem::new)
                .tag(Tags.Items.HIDDEN_FROM_RECIPE_VIEWERS)
                .register();
    }

    private static <T extends Item> ItemEntry<T> registerSimpleItem(String path, NonNullFunction<Item.Properties, T> item) {
        return Metallurgica.REGISTRATE.item(path, item).register();
    }

    public static ItemEntry<Item> mineral(String name, MetMaterial material) {
        return Metallurgica.REGISTRATE.item(name, Item::new)
                .tag(MetallurgicaTags.Items.MINERALS.tag)
                .tag(material.minerals)
                .register();
    }

    public static void init() {}
}
