package dev.metallurgists.metallurgica.foundation.item;

import com.simibubi.create.AllTags;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.SharedProperties;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import dev.metallurgists.metallurgica.Metallurgica;
import dev.metallurgists.metallurgica.lang.MetallurgicaLang;
import dev.metallurgists.metallurgica.registry.MetMaterial;
import dev.metallurgists.metallurgica.registry.MetallurgicaCreativeTabs;
import lombok.Getter;
import lombok.experimental.Accessors;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;

import java.util.ArrayList;
import java.util.List;

import static com.simibubi.create.foundation.data.TagGen.pickaxeOnly;

@Accessors(fluent = true)
public class MetalSet {
    private static final List<MetalSet> ALL_SETS = new ArrayList<>();

    @Getter
    private final MetMaterial material;
    @Getter
    private final BlockEntry<Block> block;
    @Getter
    private final ItemEntry<Item> ingot;
    @Getter
    private final ItemEntry<Item> nugget;
    @Getter
    private final ItemEntry<Item> sheet;
    @Getter
    private final ItemEntry<Item> dust;

    public MetalSet(MetMaterial material) {
        ALL_SETS.add(this);
        this.material = material;

        this.block = block(material.name + "_block", Block::new)
                .initialProperties(SharedProperties::copperMetal)
                .properties(p -> p.mapColor(material.mapColor).requiresCorrectToolForDrops())
                .tag(Tags.Blocks.STORAGE_BLOCKS)
                .tag(material.storageBlocks.blocks())
                .lang("Block of " + MetallurgicaLang.transform(material.name))
                .blockstate((ctx, prov) -> prov.simpleBlock(ctx.get(), prov.models().cubeAll(ctx.getName(), prov.modLoc("block/material/" + material.name + "/storage_block"))))
                .transform(pickaxeOnly())
                .item()
                .tag(Tags.Items.STORAGE_BLOCKS, material.storageBlocks.items())
                .build()
                .register();

        this.ingot = item(material.name + "_ingot", Item::new)
                .tag(Tags.Items.INGOTS, AllTags.AllItemTags.CREATE_INGOTS.tag)
                .tag(material.ingots)
                .model((ctx, prov) -> prov.generated(ctx::getEntry, prov.modLoc("item/material/" + material.name + "/ingot")))
                .register();
        this.nugget = item(material.name + "_nugget", Item::new)
                .tag(Tags.Items.NUGGETS)
                .tag(material.nuggets)
                .model((ctx, prov) -> prov.generated(ctx::getEntry, prov.modLoc("item/material/" + material.name + "/nugget")))
                .register();
        this.sheet = item(material.name + "_sheet", Item::new)
                .tag(AllTags.AllItemTags.PLATES.tag)
                .tag(material.plates)
                .model((ctx, prov) -> prov.generated(ctx::getEntry, prov.modLoc("item/material/" + material.name + "/sheet")))
                .register();
        this.dust = item(material.name + "_dust", Item::new)
                .tag(Tags.Items.DUSTS)
                .tag(material.dusts)
                .model((ctx, prov) -> prov.generated(ctx::getEntry, prov.modLoc("item/material/" + material.name + "/dust")))
                .register();
    }

    public List<ItemLike> tabList() {
        List<ItemLike> list = new ArrayList<>();
        list.add(block());list.add(ingot());list.add(nugget());list.add(sheet());list.add(dust());
        return list;
    }


    public static <T extends Item> ItemBuilder<T, CreateRegistrate> item(String name, NonNullFunction<Item.Properties, T> supplier) {
        return Metallurgica.REGISTRATE.item(name, supplier);
    }
    public static <T extends Block> BlockBuilder<T, CreateRegistrate> block(String name, NonNullFunction<Block.Properties, T> supplier) {
        return Metallurgica.REGISTRATE.block(name, supplier);
    }

    public static MetallurgicaCreativeTabs.Section makeSection() {
        List<List<ItemLike>> list = new ArrayList<>();
        for (MetalSet set : ALL_SETS) {
            list.add(set.tabList());
        }
        return new MetallurgicaCreativeTabs.Section("metals", list);
    }
}
