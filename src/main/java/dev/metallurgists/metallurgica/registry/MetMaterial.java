package dev.metallurgists.metallurgica.registry;

import dev.metallurgists.metallurgica.Metallurgica;
import net.createmod.catnip.lang.Lang;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;

public enum MetMaterial {
    HEMATITE(MapColor.TERRACOTTA_GRAY),

    COBALT(MapColor.ICE),
    CADMIUM_COPPER(MapColor.COLOR_ORANGE),
    URANIUM(MapColor.DIRT),
    MAGNESIUM(MapColor.TERRACOTTA_PURPLE),
    MAGNESIUM_OXIDE(MapColor.SNOW),
    THORIUM(MapColor.COLOR_GRAY),
    TITANIUM(MapColor.GLOW_LICHEN),
    TITANIUM_ALUMINIDE(MapColor.COLOR_LIGHT_GRAY),
    TUNGSTEN(MapColor.SAND)
    ;

    public final MapColor mapColor;

    public final String name;
    public final boolean isNatural;

    public final ItemLikeTag ores;
    public final TagKey<Item> rawOres;
    public final ItemLikeTag rawStorageBlocks;
    public final TagKey<Item> ingots;
    public final ItemLikeTag storageBlocks;
    public final TagKey<Item> nuggets;
    public final TagKey<Item> plates;
    public final TagKey<Item> dusts;

    public final TagKey<Item> minerals;

    MetMaterial(MapColor mapColor) {
        this(mapColor, true);
    }

    MetMaterial(MapColor mapColor, boolean natural) {
        this.mapColor = mapColor;
        this.name = Lang.asId(name());
        this.isNatural = natural;

        this.ores = new ItemLikeTag("ores/" + this.name);
        this.rawOres = itemTag("raw_materials/" + this.name);
        this.rawStorageBlocks = new ItemLikeTag("storage_blocks/raw_" + this.name);
        this.ingots = itemTag("ingots/" + this.name);
        this.storageBlocks = new ItemLikeTag("storage_blocks/" + this.name);
        this.nuggets = itemTag("nuggets/" + this.name);
        this.plates = itemTag("plates/" + this.name);
        this.dusts = itemTag("dusts/" + this.name);

        this.minerals = itemTag("minerals/" + this.name);
    }

    @Override
    public String toString() {
        return this.name;
    }

    private static TagKey<Item> itemTag(String path) {
        return TagKey.create(Registries.ITEM, Metallurgica.common(path));
    }

    private static TagKey<Block> blockTag(String path) {
        return TagKey.create(Registries.BLOCK, Metallurgica.common(path));
    }

    public record ItemLikeTag(TagKey<Item> items, TagKey<Block> blocks) {
        private ItemLikeTag(String path) {
            this(itemTag(path), blockTag(path));
        }
    }
}
