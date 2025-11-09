package net.megalogaminguk.megalosaio.item;

import net.megalogaminguk.megalosaio.MegalosAIO;
import net.megalogaminguk.megalosaio.util.ModTags;
import net.minecraft.Util;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

import java.util.EnumMap;

public class ModArmorMaterials {
    public static final ArmorMaterial ALUMINIUM_ARMOR_MATERIAL = new ArmorMaterial( 1200,
            Util.make(new EnumMap<>(ArmorType.class),attribute -> {
                attribute.put(ArmorType.BOOTS, 5);
                attribute.put(ArmorType.LEGGINGS, 7);
                attribute.put(ArmorType.CHESTPLATE, 9);
                attribute.put(ArmorType.HELMET, 5);
                attribute.put(ArmorType.BODY, 11);
            }), 9, SoundEvents.ARMOR_EQUIP_IRON,
            2f, 0.1f, ModTags.Items.ALUMINIUM_REPAIRABLE, ResourceLocation.fromNamespaceAndPath(MegalosAIO.MOD_ID, "aluminium"));

    public static final ArmorMaterial SILVER_ARMOR_MATERIAL = new ArmorMaterial( 1200,
            Util.make(new EnumMap<>(ArmorType.class),
            attribute -> {
                attribute.put(ArmorType.BOOTS, 5);
                attribute.put(ArmorType.LEGGINGS, 7);
                attribute.put(ArmorType.CHESTPLATE, 9);
                attribute.put(ArmorType.HELMET, 5);
                attribute.put(ArmorType.BODY, 11);
            }), 15, SoundEvents.ARMOR_EQUIP_IRON,
            3f, 0.1f, ModTags.Items.ALUMINIUM_REPAIRABLE, ResourceLocation.fromNamespaceAndPath(MegalosAIO.MOD_ID, "silver"));

    public static final ArmorMaterial TECHNETIUM_ARMOR_MATERIAL = new ArmorMaterial( 1200,
            Util.make(new EnumMap<>(ArmorType.class),
            attribute -> {
                attribute.put(ArmorType.BOOTS, 5);
                attribute.put(ArmorType.LEGGINGS, 7);
                attribute.put(ArmorType.CHESTPLATE, 9);
                attribute.put(ArmorType.HELMET, 5);
                attribute.put(ArmorType.BODY, 11);
            }), 15, SoundEvents.ARMOR_EQUIP_IRON,
            3f, 0.1f, ModTags.Items.ALUMINIUM_REPAIRABLE, ResourceLocation.fromNamespaceAndPath(MegalosAIO.MOD_ID, "technetium"));

    public static final ArmorMaterial TITANIUM_ARMOR_MATERIAL = new ArmorMaterial( 1200,
            Util.make(new EnumMap<>(ArmorType.class),
            attribute -> {
                attribute.put(ArmorType.BOOTS, 5);
                attribute.put(ArmorType.LEGGINGS, 7);
                attribute.put(ArmorType.CHESTPLATE, 9);
                attribute.put(ArmorType.HELMET, 5);
                attribute.put(ArmorType.BODY, 11);
            }), 20, SoundEvents.ARMOR_EQUIP_IRON,
            4f, 0.1f, ModTags.Items.ALUMINIUM_REPAIRABLE, ResourceLocation.fromNamespaceAndPath(MegalosAIO.MOD_ID, "titanium"));
    
}