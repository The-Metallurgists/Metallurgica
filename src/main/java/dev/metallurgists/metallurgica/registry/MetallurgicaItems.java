package dev.metallurgists.metallurgica.registry;

import com.simibubi.create.AllTags;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import dev.metallurgists.metallurgica.Metallurgica;
import dev.metallurgists.metallurgica.foundation.item.MetalSet;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.Tags;

import java.util.ArrayList;
import java.util.List;

public class MetallurgicaItems {

    public static final ItemEntry<Item>
            HEMATITE = mineral("hematite", MetMaterial.HEMATITE);

    //Metals
    public static final MetalSet
            COBALT = metal(MetMaterial.COBALT),
            CADMIUM_COPPER = metal(MetMaterial.CADMIUM_COPPER),
            URANIUM = metal(MetMaterial.URANIUM),
            MAGNESIUM = metal(MetMaterial.MAGNESIUM),
            MAGNESIUM_OXIDE = metal(MetMaterial.MAGNESIUM_OXIDE)
            ;


    public static ItemEntry<Item> mineral(String name, MetMaterial material) {
        return item(name, Item::new)
                .tag(MetallurgicaTags.Items.MINERALS.tag)
                .tag(material.minerals)
                .model((ctx, prov) -> prov.generated(ctx::getEntry, prov.modLoc("item/material/" + name + "/mineral")))
                .register();
    }

    public static MetalSet metal(MetMaterial material) {
        return new MetalSet(material);
    }

    public static ItemEntry<Item> nugget(String name, MetMaterial material) {
        return item(name + "_nugget", Item::new)
                .tag(Tags.Items.NUGGETS)
                .tag(material.nuggets)
                .model((ctx, prov) -> prov.generated(ctx::getEntry, prov.modLoc("item/material/" + name + "/nugget")))
                .register();
    }

    public static ItemEntry<Item> sheet(String name, MetMaterial material) {
        return item(name + "_sheet", Item::new)
                .tag(AllTags.AllItemTags.PLATES.tag)
                .tag(material.plates)
                .model((ctx, prov) -> prov.generated(ctx::getEntry, prov.modLoc("item/material/" + name + "/sheet")))
                .register();
    }

    public static ItemEntry<Item> dust(String name, MetMaterial material) {
        return item(name + "_dust", Item::new)
                .tag(Tags.Items.DUSTS)
                .tag(material.dusts)
                .model((ctx, prov) -> prov.generated(ctx::getEntry, prov.modLoc("item/material/" + name + "/dust")))
                .register();
    }

    public static <T extends Item> ItemBuilder<T, CreateRegistrate> item(String name, NonNullFunction<Item.Properties, T> supplier) {
        return Metallurgica.REGISTRATE.item(name, supplier);
    }

    public static void init() {}
}
