package com.golem.stackableelytratrims;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.ArmorTrim;

import java.util.List;
//? if >=1.20.5 {
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
//?} else {
/*import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;

import java.util.ArrayList;
*///?}

/**
 * Reads the trims Stackable Trims stored on an item. It goes through the stored data rather than Stackable Trims'
 * classes, so this addon builds without a particular Stackable Trims release on its classpath.
 */
public final class StackedTrims {

    private StackedTrims() {}

    //? if >=1.20.5 {
    private static DataComponentType<List<ArmorTrim>> component;

    @SuppressWarnings("unchecked")
    public static List<ArmorTrim> of(ItemStack stack) {
        if (component == null) {
            //? if >=1.21.2 {
            component = (DataComponentType<List<ArmorTrim>>) BuiltInRegistries.DATA_COMPONENT_TYPE.getValue(Identifier.fromNamespaceAndPath("stackabletrims", "stackabletrims"));
            //?} else {
            /*component = (DataComponentType<List<ArmorTrim>>) BuiltInRegistries.DATA_COMPONENT_TYPE.get(Identifier.fromNamespaceAndPath("stackabletrims", "stackabletrims"));
            *///?}
            if (component == null) return List.of();
        }
        List<ArmorTrim> trims = stack.get(component);
        return trims == null ? List.of() : trims;
    }
    //?} else {
    /*private static final String STACKED_TAG = "StackableTrims";

    public static List<ArmorTrim> of(RegistryAccess registries, ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(STACKED_TAG, Tag.TAG_LIST)) return List.of();
        List<ArmorTrim> trims = new ArrayList<>();
        RegistryOps<Tag> ops = RegistryOps.create(NbtOps.INSTANCE, registries);
        for (Tag element : tag.getList(STACKED_TAG, Tag.TAG_COMPOUND)) {
            ArmorTrim.CODEC.parse(ops, element).result().ifPresent(trims::add);
        }
        return trims;
    }
    *///?}
}
