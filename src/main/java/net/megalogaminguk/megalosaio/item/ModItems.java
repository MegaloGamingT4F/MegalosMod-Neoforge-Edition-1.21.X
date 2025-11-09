package net.megalogaminguk.megalosaio.item;

import net.megalogaminguk.megalosaio.MegalosAIO;
import net.megalogaminguk.megalosaio.block.ModBlocks;
import net.minecraft.world.item.*;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MegalosAIO.MOD_ID);

    //Metallurgy - Ingots
    public static final DeferredItem<Item> ALUMINIUM_INGOT = ITEMS.registerItem("aluminium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ANTIMONY_INGOT = ITEMS.registerItem("antimony_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ARSENIC_INGOT = ITEMS.registerItem("arsenic_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> BARIUM_INGOT = ITEMS.registerItem("barium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> BERYLLIUM_INGOT = ITEMS.registerItem("beryllium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> BISMUTH_INGOT = ITEMS.registerItem("bismuth_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CADMIUM_INGOT = ITEMS.registerItem("cadmium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CALCIUM_INGOT = ITEMS.registerItem("calcium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CAESIUM_INGOT = ITEMS.registerItem("caesium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHROMIUM_INGOT = ITEMS.registerItem("chromium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CINNABAR_INGOT = ITEMS.registerItem("cinnabar_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COBALT_INGOT = ITEMS.registerItem("cobalt_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> GERMANIUM_INGOT = ITEMS.registerItem("germanium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> GALLIUM_INGOT = ITEMS.registerItem("gallium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> HAFNIUM_INGOT = ITEMS.registerItem("hafnium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> INDIUM_INGOT = ITEMS.registerItem("indium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> IRIDIUM_INGOT = ITEMS.registerItem("iridium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> LEAD_INGOT = ITEMS.registerItem("lead_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> LITHIUM_INGOT = ITEMS.registerItem("lithium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> MAGNESIUM_INGOT = ITEMS.registerItem("magnesium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> MANGANESE_INGOT = ITEMS.registerItem("manganese_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> MOLYBDENUM_INGOT = ITEMS.registerItem("molybdenum_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_INGOT = ITEMS.registerItem("nickel_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> NIOBIUM_INGOT = ITEMS.registerItem("niobium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> OSMIUM_INGOT = ITEMS.registerItem("osmium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> PALLADIUM_INGOT = ITEMS.registerItem("palladium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> PHOSPHORUS_INGOT = ITEMS.registerItem("phosphorus_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> PLATINUM_INGOT = ITEMS.registerItem("platinum_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> POTASSIUM_INGOT = ITEMS.registerItem("potassium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RHENIUM_INGOT = ITEMS.registerItem("rhenium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RHODIUM_INGOT = ITEMS.registerItem("rhodium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RUBIDIUM_INGOT = ITEMS.registerItem("rubidium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RUTHENIUM_INGOT = ITEMS.registerItem("ruthenium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SCANDIUM_INGOT = ITEMS.registerItem("scandium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SELENIUM_INGOT = ITEMS.registerItem("selenium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILICON_INGOT = ITEMS.registerItem("silicon_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_INGOT = ITEMS.registerItem("silver_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SODIUM_INGOT = ITEMS.registerItem("sodium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> STRONTIUM_INGOT = ITEMS.registerItem("strontium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TANTALUM_INGOT = ITEMS.registerItem("tantalum_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TECHNETIUM_INGOT = ITEMS.registerItem("technetium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TELLURIUM_INGOT = ITEMS.registerItem("tellurium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> THALLIUM_INGOT = ITEMS.registerItem("thallium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TIN_INGOT = ITEMS.registerItem("tin_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_INGOT = ITEMS.registerItem("titanium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TUNGSTEN_INGOT = ITEMS.registerItem("tungsten_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> VANADIUM_INGOT = ITEMS.registerItem("vanadium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> YTTRIUM_INGOT = ITEMS.registerItem("yttrium_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ZINC_INGOT = ITEMS.registerItem("zinc_ingot", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ZIRCONIUM_INGOT = ITEMS.registerItem("zirconium_ingot", Item::new, new Item.Properties());

    //Metallurgy - Nuggets
    public static final DeferredItem<Item> ALUMINIUM_NUGGET = ITEMS.registerItem("aluminium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ANTIMONY_NUGGET = ITEMS.registerItem("antimony_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ARSENIC_NUGGET = ITEMS.registerItem("arsenic_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> BARIUM_NUGGET = ITEMS.registerItem("barium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> BERYLLIUM_NUGGET = ITEMS.registerItem("beryllium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> BISMUTH_NUGGET = ITEMS.registerItem("bismuth_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CADMIUM_NUGGET = ITEMS.registerItem("cadmium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CALCIUM_NUGGET = ITEMS.registerItem("calcium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CAESIUM_NUGGET = ITEMS.registerItem("caesium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHROMIUM_NUGGET = ITEMS.registerItem("chromium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CINNABAR_NUGGET = ITEMS.registerItem("cinnabar_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COBALT_NUGGET = ITEMS.registerItem("cobalt_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> GERMANIUM_NUGGET = ITEMS.registerItem("germanium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> GALLIUM_NUGGET = ITEMS.registerItem("gallium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> HAFNIUM_NUGGET = ITEMS.registerItem("hafnium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> INDIUM_NUGGET = ITEMS.registerItem("indium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> IRIDIUM_NUGGET = ITEMS.registerItem("iridium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> LEAD_NUGGET = ITEMS.registerItem("lead_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> LITHIUM_NUGGET = ITEMS.registerItem("lithium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> MAGNESIUM_NUGGET = ITEMS.registerItem("magnesium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> MANGANESE_NUGGET = ITEMS.registerItem("manganese_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> MOLYBDENUM_NUGGET = ITEMS.registerItem("molybdenum_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_NUGGET = ITEMS.registerItem("nickel_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> NIOBIUM_NUGGET = ITEMS.registerItem("niobium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> OSMIUM_NUGGET = ITEMS.registerItem("osmium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> PALLADIUM_NUGGET = ITEMS.registerItem("palladium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> PHOSPHORUS_NUGGET = ITEMS.registerItem("phosphorus_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> PLATINUM_NUGGET = ITEMS.registerItem("platinum_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> POTASSIUM_NUGGET = ITEMS.registerItem("potassium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RHENIUM_NUGGET = ITEMS.registerItem("rhenium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RHODIUM_NUGGET = ITEMS.registerItem("rhodium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RUBIDIUM_NUGGET = ITEMS.registerItem("rubidium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RUTHENIUM_NUGGET = ITEMS.registerItem("ruthenium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SCANDIUM_NUGGET = ITEMS.registerItem("scandium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SELENIUM_NUGGET = ITEMS.registerItem("selenium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILICON_NUGGET = ITEMS.registerItem("silicon_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_NUGGET = ITEMS.registerItem("silver_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SODIUM_NUGGET = ITEMS.registerItem("sodium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> STRONTIUM_NUGGET = ITEMS.registerItem("strontium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TANTALUM_NUGGET = ITEMS.registerItem("tantalum_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TECHNETIUM_NUGGET = ITEMS.registerItem("technetium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TELLURIUM_NUGGET = ITEMS.registerItem("tellurium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> THALLIUM_NUGGET = ITEMS.registerItem("thallium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TIN_NUGGET = ITEMS.registerItem("tin_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_NUGGET = ITEMS.registerItem("titanium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TUNGSTEN_NUGGET = ITEMS.registerItem("tungsten_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> VANADIUM_NUGGET = ITEMS.registerItem("vanadium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> YTTRIUM_NUGGET = ITEMS.registerItem("yttrium_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ZINC_NUGGET = ITEMS.registerItem("zinc_nugget", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ZIRCONIUM_NUGGET = ITEMS.registerItem("zirconium_nugget", Item::new, new Item.Properties());

    //Metallurgy - Dust
    public static final DeferredItem<Item> ALUMINIUM_DUST = ITEMS.registerItem("aluminium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ANTIMONY_DUST = ITEMS.registerItem("antimony_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ARSENIC_DUST = ITEMS.registerItem("arsenic_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> BARIUM_DUST = ITEMS.registerItem("barium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> BERYLLIUM_DUST = ITEMS.registerItem("beryllium_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> BISMUTH_DUST = ITEMS.registerItem("bismuth_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CADMIUM_DUST = ITEMS.registerItem("cadmium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CALCIUM_DUST = ITEMS.registerItem("calcium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CAESIUM_DUST = ITEMS.registerItem("caesium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHROMIUM_DUST = ITEMS.registerItem("chromium_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> CINNABAR_DUST = ITEMS.registerItem("cinnabar_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COBALT_DUST = ITEMS.registerItem("cobalt_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COPPER_DUST = ITEMS.registerItem("copper_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> GERMANIUM_DUST = ITEMS.registerItem("germanium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> GALLIUM_DUST = ITEMS.registerItem("gallium_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> GOLD_DUST = ITEMS.registerItem("gold_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> HAFNIUM_DUST = ITEMS.registerItem("hafnium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> INDIUM_DUST = ITEMS.registerItem("indium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> IRIDIUM_DUST = ITEMS.registerItem("iridium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> IRON_DUST = ITEMS.registerItem("iron_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> LEAD_DUST = ITEMS.registerItem("lead_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> LITHIUM_DUST = ITEMS.registerItem("lithium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> MAGNESIUM_DUST = ITEMS.registerItem("magnesium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> MANGANESE_DUST = ITEMS.registerItem("manganese_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> MOLYBDENUM_DUST = ITEMS.registerItem("molybdenum_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> NICKEL_DUST = ITEMS.registerItem("nickel_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> NIOBIUM_DUST = ITEMS.registerItem("niobium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> OSMIUM_DUST = ITEMS.registerItem("osmium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> PALLADIUM_DUST = ITEMS.registerItem("palladium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> PHOSPHORUS_DUST = ITEMS.registerItem("phosphorus_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> PLATINUM_DUST = ITEMS.registerItem("platinum_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> POTASSIUM_DUST = ITEMS.registerItem("potassium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RHENIUM_DUST = ITEMS.registerItem("rhenium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RHODIUM_DUST = ITEMS.registerItem("rhodium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RUBIDIUM_DUST = ITEMS.registerItem("rubidium_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> RUTHENIUM_DUST = ITEMS.registerItem("ruthenium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SCANDIUM_DUST = ITEMS.registerItem("scandium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SELENIUM_DUST = ITEMS.registerItem("selenium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILICON_DUST = ITEMS.registerItem("silicon_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_DUST = ITEMS.registerItem("silver_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> SODIUM_DUST = ITEMS.registerItem("sodium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> STRONTIUM_DUST = ITEMS.registerItem("strontium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TANTALUM_DUST = ITEMS.registerItem("tantalum_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TECHNETIUM_DUST = ITEMS.registerItem("technetium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TELLURIUM_DUST = ITEMS.registerItem("tellurium_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> THALLIUM_DUST = ITEMS.registerItem("thallium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TIN_DUST = ITEMS.registerItem("tin_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_DUST = ITEMS.registerItem("titanium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> TUNGSTEN_DUST = ITEMS.registerItem("tungsten_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> VANADIUM_DUST = ITEMS.registerItem("vanadium_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> YTTRIUM_DUST = ITEMS.registerItem("yttrium_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ZINC_DUST = ITEMS.registerItem("zinc_dust", Item::new, new Item.Properties());
    public static final DeferredItem<Item> ZIRCONIUM_DUST = ITEMS.registerItem("zirconium_dust", Item::new, new Item.Properties());

    public static final DeferredItem<Item> COAL_DUST = ITEMS.registerItem("coal_dust", Item::new, new Item.Properties());

    //Gastronomy - Meat - Carcass
    public static final DeferredItem<Item> RAW_BEEF_CARCASS = ITEMS.registerItem("raw_beef_carcass", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_MUTTON_CARCASS = ITEMS.registerItem("raw_mutton_carcass", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_PORK_CARCASS = ITEMS.registerItem("raw_pork_carcass", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_HORSE_CARCASS = ITEMS.registerItem("raw_horse_carcass", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_FROG_CARCASS = ITEMS.registerItem("raw_frog_carcass", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_GOAT_CARCASS = ITEMS.registerItem("raw_goat_carcass", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_SQUID_CARCASS = ITEMS.registerItem("raw_squid_carcass", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_TURTLE_CARCASS = ITEMS.registerItem("raw_turtle_carcass", Item::new, new Item.Properties());

    //Cuts of Beef
    public static final DeferredItem<Item> RAW_BEEF_CHUCK = ITEMS.registerItem("raw_beef_chuck", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_BEEF_RIB = ITEMS.registerItem("raw_beef_rib", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_BEEF_LOIN = ITEMS.registerItem("raw_beef_loin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_BEEF_ROUND = ITEMS.registerItem("raw_beef_round", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_BEEF_FLANK = ITEMS.registerItem("raw_beef_flank", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_BEEF_PLATE = ITEMS.registerItem("raw_beef_plate", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_BEEF_BRISKET = ITEMS.registerItem("raw_beef_brisket", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_BEEF_SHANK = ITEMS.registerItem("raw_beef_shank", Item::new, new Item.Properties());

    //Cuts of Mutton
    public static final DeferredItem<Item> RAW_MUTTON_NECK = ITEMS.registerItem("raw_mutton_neck", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_MUTTON_SHOULDER = ITEMS.registerItem("raw_mutton_shoulder", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_MUTTON_LOIN = ITEMS.registerItem("raw_mutton_loin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_MUTTON_LEG = ITEMS.registerItem("raw_mutton_leg", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_MUTTON_BREAST = ITEMS.registerItem("raw_mutton_breast", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_MUTTON_SHANK = ITEMS.registerItem("raw_mutton_shank", Item::new, new Item.Properties());

    //Cuts of Pork
    public static final DeferredItem<Item> RAW_PORK_SHOULDER = ITEMS.registerItem("raw_pork_shoulder", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_PORK_LOIN = ITEMS.registerItem("raw_pork_loin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_PORK_BELLY = ITEMS.registerItem("raw_pork_belly", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_PORK_LEG = ITEMS.registerItem("raw_pork_leg", Item::new, new Item.Properties());

    //Cuts of Chicken
    public static final DeferredItem<Item> RAW_CHICKEN_LEG = ITEMS.registerItem("raw_chicken_leg", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_CHICKEN_BREAST = ITEMS.registerItem("raw_chicken_breast", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_CHICKEN_WING = ITEMS.registerItem("raw_chicken_wing", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_CHICKEN_THIGH = ITEMS.registerItem("raw_chicken_thigh", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_CHICKEN_DRUMSTICK = ITEMS.registerItem("raw_chicken_drumstick", Item::new, new Item.Properties());

    //Cuts of Horse
    public static final DeferredItem<Item> RAW_HORSE_SHOULDER = ITEMS.registerItem("raw_horse_shoulder", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_HORSE_BREAST = ITEMS.registerItem("raw_horse_breast", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_HORSE_RIB = ITEMS.registerItem("raw_horse_rib", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_HORSE_PLATE = ITEMS.registerItem("raw_horse_plate", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_HORSE_LOIN = ITEMS.registerItem("raw_horse_loin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_HORSE_FLANK = ITEMS.registerItem("raw_horse_flank", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_HORSE_RUMP = ITEMS.registerItem("raw_horse_rump", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_HORSE_ROUND = ITEMS.registerItem("raw_horse_round", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_HORSE_LEG = ITEMS.registerItem("raw_horse_leg", Item::new, new Item.Properties());

    //Cuts of Frog
    public static final DeferredItem<Item> RAW_FROG_LEGS = ITEMS.registerItem("raw_frog_legs", Item::new, new Item.Properties());

    //Cuts of Goat
    public static final DeferredItem<Item> RAW_GOAT_NECK = ITEMS.registerItem("raw_goat_neck", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_GOAT_SHOULDER = ITEMS.registerItem("raw_goat_shoulder", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_GOAT_BREAST = ITEMS.registerItem("raw_goat_breast", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_GOAT_RACK = ITEMS.registerItem("raw_goat_rack", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_GOAT_SHANK = ITEMS.registerItem("raw_goat_shank", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_GOAT_LOIN = ITEMS.registerItem("raw_goat_loin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_GOAT_FLANK = ITEMS.registerItem("raw_goat_flank", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_GOAT_LEG = ITEMS.registerItem("raw_goat_leg", Item::new, new Item.Properties());

    //Cuts of Squid
    public static final DeferredItem<Item> RAW_SQUID_MANTLE = ITEMS.registerItem("raw_squid_mantle", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_SQUID_TENTACLES = ITEMS.registerItem("raw_squid_tentacles", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_SQUID_INK = ITEMS.registerItem("raw_squid_ink", Item::new, new Item.Properties());

    //Cuts of Turtle
    public static final DeferredItem<Item> RAW_TURTLE_NECK = ITEMS.registerItem("raw_turtle_neck", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_TURTLE_BACK = ITEMS.registerItem("raw_turtle_back", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_TURTLE_LEG = ITEMS.registerItem("raw_turtle_leg", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_TURTLE_TAIL = ITEMS.registerItem("raw_turtle_tail", Item::new, new Item.Properties());

    //Cooked Cuts of Beef
    public static final DeferredItem<Item> COOKED_BEEF_CHUCK = ITEMS.registerItem("cooked_beef_chuck", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_BEEF_RIB = ITEMS.registerItem("cooked_beef_rib", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_BEEF_LOIN = ITEMS.registerItem("cooked_beef_loin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_BEEF_ROUND = ITEMS.registerItem("cooked_beef_round", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_BEEF_FLANK = ITEMS.registerItem("cooked_beef_flank", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_BEEF_PLATE = ITEMS.registerItem("cooked_beef_plate", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_BEEF_BRISKET = ITEMS.registerItem("cooked_beef_brisket", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_BEEF_SHANK = ITEMS.registerItem("cooked_beef_shank", Item::new, new Item.Properties());

    //Cooked Cuts of Mutton
    public static final DeferredItem<Item> COOKED_MUTTON_NECK = ITEMS.registerItem("cooked_mutton_neck", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_MUTTON_SHOULDER = ITEMS.registerItem("cooked_mutton_shoulder", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_MUTTON_LOIN = ITEMS.registerItem("cooked_mutton_loin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_MUTTON_LEG = ITEMS.registerItem("cooked_mutton_leg", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_MUTTON_BREAST = ITEMS.registerItem("cooked_mutton_breast", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_MUTTON_SHANK = ITEMS.registerItem("cooked_mutton_shank", Item::new, new Item.Properties());

    //Cooked Cuts of Pork
    public static final DeferredItem<Item> COOKED_PORK_SHOULDER = ITEMS.registerItem("cooked_pork_shoulder", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_PORK_LOIN = ITEMS.registerItem("cooked_pork_loin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_PORK_BELLY = ITEMS.registerItem("cooked_pork_belly", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_PORK_LEG = ITEMS.registerItem("cooked_pork_leg", Item::new, new Item.Properties());

    //Cooked Cuts of Chicken
    public static final DeferredItem<Item> COOKED_CHICKEN_LEG = ITEMS.registerItem("cooked_chicken_leg", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_CHICKEN_BREAST = ITEMS.registerItem("cooked_chicken_breast", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_CHICKEN_WING = ITEMS.registerItem("cooked_chicken_wing", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_CHICKEN_THIGH = ITEMS.registerItem("cooked_chicken_thigh", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_CHICKEN_DRUMSTICK = ITEMS.registerItem("cooked_chicken_drumstick", Item::new, new Item.Properties());

    //Cooked Cuts of Horse
    public static final DeferredItem<Item> COOKED_HORSE_SHOULDER = ITEMS.registerItem("cooked_horse_shoulder", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_HORSE_BREAST = ITEMS.registerItem("cooked_horse_breast", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_HORSE_RIB = ITEMS.registerItem("cooked_horse_rib", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_HORSE_PLATE = ITEMS.registerItem("cooked_horse_plate", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_HORSE_LOIN = ITEMS.registerItem("cooked_horse_loin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_HORSE_FLANK = ITEMS.registerItem("cooked_horse_flank", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_HORSE_RUMP = ITEMS.registerItem("cooked_horse_rump", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_HORSE_ROUND = ITEMS.registerItem("cooked_horse_round", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_HORSE_LEG = ITEMS.registerItem("cooked_horse_leg", Item::new, new Item.Properties());

    //Cooked Cuts of Frog
    public static final DeferredItem<Item> COOKED_FROG_LEGS = ITEMS.registerItem("cooked_frog_legs", Item::new, new Item.Properties());

    //Cooked Cuts of Goat
    public static final DeferredItem<Item> COOKED_GOAT_NECK = ITEMS.registerItem("cooked_goat_neck", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_GOAT_SHOULDER = ITEMS.registerItem("cooked_goat_shoulder", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_GOAT_BREAST = ITEMS.registerItem("cooked_goat_breast", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_GOAT_RACK = ITEMS.registerItem("cooked_goat_rack", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_GOAT_SHANK = ITEMS.registerItem("cooked_goat_shank", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_GOAT_LOIN = ITEMS.registerItem("cooked_goat_loin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_GOAT_FLANK = ITEMS.registerItem("cooked_goat_flank", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_GOAT_LEG = ITEMS.registerItem("cooked_goat_leg", Item::new, new Item.Properties());

    //Cooked Cuts of Squid
    public static final DeferredItem<Item> COOKED_SQUID_MANTLE = ITEMS.registerItem("cooked_squid_mantle", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_SQUID_TENTACLES = ITEMS.registerItem("cooked_squid_tentacles", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_SQUID_INK = ITEMS.registerItem("cooked_squid_ink", Item::new, new Item.Properties());

    //Cooked Cuts of Turtle
    public static final DeferredItem<Item> COOKED_TURTLE_NECK = ITEMS.registerItem("cooked_turtle_neck", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_TURTLE_BACK = ITEMS.registerItem("cooked_turtle_back", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_TURTLE_LEG = ITEMS.registerItem("cooked_turtle_leg", Item::new, new Item.Properties());
    public static final DeferredItem<Item> COOKED_TURTLE_TAIL = ITEMS.registerItem("cooked_turtle_tail", Item::new, new Item.Properties());


    //Metallurgy - Raw Blocks
    public static final DeferredItem<Item> RAW_ALUMINIUM = ITEMS.registerItem("raw_aluminium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_ANTIMONY = ITEMS.registerItem("raw_antimony", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_ARSENIC = ITEMS.registerItem("raw_arsenic", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_BARIUM = ITEMS.registerItem("raw_barium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_BERYLLIUM = ITEMS.registerItem("raw_beryllium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_BISMUTH = ITEMS.registerItem("raw_bismuth", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_CADMIUM = ITEMS.registerItem("raw_cadmium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_CALCIUM = ITEMS.registerItem("raw_calcium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_CAESIUM = ITEMS.registerItem("raw_caesium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_CHROMIUM = ITEMS.registerItem("raw_chromium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_CINNABAR = ITEMS.registerItem("raw_cinnabar", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_COBALT = ITEMS.registerItem("raw_cobalt", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_GERMANIUM = ITEMS.registerItem("raw_germanium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_GALLIUM = ITEMS.registerItem("raw_gallium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_HAFNIUM = ITEMS.registerItem("raw_hafnium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_INDIUM = ITEMS.registerItem("raw_indium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_IRIDIUM = ITEMS.registerItem("raw_iridium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_LEAD = ITEMS.registerItem("raw_lead", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_LITHIUM = ITEMS.registerItem("raw_lithium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_MAGNESIUM = ITEMS.registerItem("raw_magnesium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_MANGANESE = ITEMS.registerItem("raw_manganese", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_MOLYBDENUM = ITEMS.registerItem("raw_molybdenum", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_NICKEL = ITEMS.registerItem("raw_nickel", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_NIOBIUM = ITEMS.registerItem("raw_niobium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_OSMIUM = ITEMS.registerItem("raw_osmium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_PALLADIUM = ITEMS.registerItem("raw_palladium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_PHOSPHORUS = ITEMS.registerItem("raw_phosphorus", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_PLATINUM = ITEMS.registerItem("raw_platinum", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_POTASSIUM = ITEMS.registerItem("raw_potassium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_RHENIUM = ITEMS.registerItem("raw_rhenium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_RHODIUM = ITEMS.registerItem("raw_rhodium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_RUBIDIUM = ITEMS.registerItem("raw_rubidium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_RUTHENIUM = ITEMS.registerItem("raw_ruthenium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_SCANDIUM = ITEMS.registerItem("raw_scandium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_SELENIUM = ITEMS.registerItem("raw_selenium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_SILICON = ITEMS.registerItem("raw_silicon", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_SILVER = ITEMS.registerItem("raw_silver", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_SODIUM = ITEMS.registerItem("raw_sodium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_STRONTIUM = ITEMS.registerItem("raw_strontium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_TANTALUM = ITEMS.registerItem("raw_tantalum", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_TECHNETIUM = ITEMS.registerItem("raw_technetium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_TELLURIUM = ITEMS.registerItem("raw_tellurium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_THALLIUM = ITEMS.registerItem("raw_thallium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_TIN = ITEMS.registerItem("raw_tin", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_TITANIUM = ITEMS.registerItem("raw_titanium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_TUNGSTEN = ITEMS.registerItem("raw_tungsten", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_VANADIUM = ITEMS.registerItem("raw_vanadium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_YTTRIUM = ITEMS.registerItem("raw_yttrium", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_ZINC = ITEMS.registerItem("raw_zinc", Item::new, new Item.Properties());
    public static final DeferredItem<Item> RAW_ZIRCONIUM = ITEMS.registerItem("raw_zirconium", Item::new, new Item.Properties());

    //Alloys - Ingots

    //Aluminium Alloys
    public static final DeferredItem<Item> AA_INGOT = ITEMS.registerItem("al_aa_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> AL_LI_INGOT = ITEMS.registerItem("al_alli_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALNICO_INGOT = ITEMS.registerItem("al_alnico_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALUMINIUM_SCANDIUM_INGOT = ITEMS.registerItem("al_aluminium_scandium_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BIRMABRIGHT_INGOT = ITEMS.registerItem("al_birmabright_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DEVARDA_INGOT = ITEMS.registerItem("al_devarda_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DURALUMIN_INGOT = ITEMS.registerItem("al_duralumin_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HIDUMINIUM_INGOT = ITEMS.registerItem("al_hiduminium_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HYDRONALIUM_INGOT = ITEMS.registerItem("al_hydronalium_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ITALMA_INGOT = ITEMS.registerItem("al_italma_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MAGNALIUM_INGOT = ITEMS.registerItem("al_magnalium_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MAGNOX_INGOT = ITEMS.registerItem("al_magnox_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NAMBE_INGOT = ITEMS.registerItem("al_nambe_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NITIAL_INGOT = ITEMS.registerItem("al_nitial_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILUMIN_INGOT = ITEMS.registerItem("al_silumin_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> Y_ALLOY_INGOT = ITEMS.registerItem("al_yalloy_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ZAMAK_INGOT = ITEMS.registerItem("al_zamak_ingot",
            Item::new, new Item.Properties());

    //Beryllium Alloys
    public static final DeferredItem<Item> LOCKALLOY_INGOT = ITEMS.registerItem("be_lockalloy_ingot",
            Item::new, new Item.Properties());

    //Bismuth Alloys
    public static final DeferredItem<Item> BISMANOL_INGOT = ITEMS.registerItem("bi_bismanol_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CERROBEND_INGOT = ITEMS.registerItem("bi_cerrobend_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CERROSAFE_INGOT = ITEMS.registerItem("bi_cerrosafe_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FIELDS_METAL_INGOT = ITEMS.registerItem("bi_fields_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ROSE_METAL_INGOT = ITEMS.registerItem("bi_rose_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WOODS_METAL_INGOT = ITEMS.registerItem("bi_woods_metal_ingot",
            Item::new, new Item.Properties());

    //Chromium Alloys
    public static final DeferredItem<Item> CHROMIUM_HYDRIDE_INGOT = ITEMS.registerItem("cr_chromium_hydride_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CRNISZWTI_INGOT = ITEMS.registerItem("cr_crniszwti_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICHROME_INGOT = ITEMS.registerItem("cr_nichrome_ingot",
            Item::new, new Item.Properties());

    //Cobalt Alloys
    public static final DeferredItem<Item> ELGILOY_INGOT = ITEMS.registerItem("co_elgiloy_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MEGALLIUM_INGOT = ITEMS.registerItem("co_megallium_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STELLITE_INGOT = ITEMS.registerItem("co_stellite_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TALONITE_INGOT = ITEMS.registerItem("co_talonite_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ULTIMET_INGOT = ITEMS.registerItem("co_ultimet_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> VITALLIUM_INGOT = ITEMS.registerItem("co_vitallium_ingot",
            Item::new, new Item.Properties());

    //Copper Alloys
    public static final DeferredItem<Item> ALUMINIUM_BRONZE_INGOT = ITEMS.registerItem("cu_aluminium_bronze_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ARSENICAL_BRONZE_INGOT = ITEMS.registerItem("cu_arsenical_bronze_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ARSENICAL_COPPER_INGOT = ITEMS.registerItem("cu_arsenical_copper_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BELL_METAL_INGOT = ITEMS.registerItem("cu_bell_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BERYLLIUM_COPPER_INGOT = ITEMS.registerItem("cu_beryllium_copper_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BILLON_INGOT = ITEMS.registerItem("cu_billon_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRASS_INGOT = ITEMS.registerItem("cu_brass_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRONZE_INGOT = ITEMS.registerItem("cu_bronze_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CALAMINE_BRASS_INGOT = ITEMS.registerItem("cu_calamine_brass_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHINESE_SILVER_INGOT = ITEMS.registerItem("cu_chinese_silver_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CONSTANTAN_INGOT = ITEMS.registerItem("cu_constantan_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COPPER_HYDRIDE_INGOT = ITEMS.registerItem("cu_copper_hydride_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COPPER_TUNGSTEN_INGOT = ITEMS.registerItem("cu_copper_tungsten_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CORINTHIAN_BRONZE_INGOT = ITEMS.registerItem("cu_corinthian_bronze_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CUNIFE_INGOT = ITEMS.registerItem("cu_cunife_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CUAG_INGOT = ITEMS.registerItem("cu_cuag_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CYMBAL_ALLOY_INGOT = ITEMS.registerItem("cu_cymbal_alloy_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DUTCH_METAL_INGOT = ITEMS.registerItem("cu_dutch_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FLORENTINE_BRONZE_INGOT = ITEMS.registerItem("cu_florentine_bronze_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GILDING_METAL_INGOT = ITEMS.registerItem("cu_gilding_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GLUCYDUR_INGOT = ITEMS.registerItem("cu_glucydur_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GUANIN_INGOT = ITEMS.registerItem("cu_guanin_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GUN_METAL_INGOT = ITEMS.registerItem("cu_gun_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HEPATIZON_INGOT = ITEMS.registerItem("cu_hepatizon_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MANGANIN_INGOT = ITEMS.registerItem("cu_manganin_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MELCHIOR_INGOT = ITEMS.registerItem("cu_melchior_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MUNTZ_METAL_INGOT = ITEMS.registerItem("cu_muntz_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_SILVER_INGOT = ITEMS.registerItem("cu_nickel_silver_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NORDIC_GOLD_INGOT = ITEMS.registerItem("cu_nordic_gold_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ORMOLU_INGOT = ITEMS.registerItem("cu_ormolu_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PHOSPHOR_BRONZE_INGOT = ITEMS.registerItem("cu_phosphor_bronze_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PINCHBECK_INGOT = ITEMS.registerItem("cu_pinchbeck_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PRINCES_METAL_INGOT = ITEMS.registerItem("cu_princes_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SHAKUDO_INGOT = ITEMS.registerItem("cu_shakudo_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILICON_BRONZE_INGOT = ITEMS.registerItem("cu_silicon_bronze_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SPECULUM_METAL_INGOT = ITEMS.registerItem("cu_speculum_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TOMBAC_INGOT = ITEMS.registerItem("cu_tombac_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TUMBAGA_INGOT = ITEMS.registerItem("cu_tumbaga_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WHITE_BRONZE_INGOT = ITEMS.registerItem("cu_white_bronze_ingot",
            Item::new, new Item.Properties());

    //Gallium
    public static final DeferredItem<Item> AL_GA_INGOT = ITEMS.registerItem("ga_alga_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GALFENOL_INGOT = ITEMS.registerItem("ga_galfenol_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GALINSTAN_INGOT = ITEMS.registerItem("ga_galinstan_ingot",
            Item::new, new Item.Properties());

    //Gold
    public static final DeferredItem<Item> COLORED_GOLD_INGOT = ITEMS.registerItem("au_colored_gold_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CROWN_GOLD_INGOT = ITEMS.registerItem("au_crown_gold_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ELECTRUM_INGOT = ITEMS.registerItem("au_electrum_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> RHODITE_INGOT = ITEMS.registerItem("au_rhodite_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ROSE_GOLD_INGOT = ITEMS.registerItem("au_rose_gold_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WHITE_GOLD_INGOT = ITEMS.registerItem("au_white_gold_ingot",
            Item::new, new Item.Properties());

    //Iron
    public static final DeferredItem<Item> ANTHRACITE_IRON_INGOT = ITEMS.registerItem("fe_anthracite_iron_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BULAT_STEEL_INGOT = ITEMS.registerItem("fe_bulat_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CAST_IRON_INGOT = ITEMS.registerItem("fe_cast_iron_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHROMOLY_INGOT = ITEMS.registerItem("fe_chromoly_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CRUCIBLE_STEEL_INGOT = ITEMS.registerItem("fe_crucible_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DAMASCUS_STEEL_INGOT = ITEMS.registerItem("fe_damascus_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DUCOL_INGOT = ITEMS.registerItem("fe_ducol_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ELINVAR_INGOT = ITEMS.registerItem("fe_elinvar_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERNICO_INGOT = ITEMS.registerItem("fe_fernico_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROCHROMIUM_INGOT = ITEMS.registerItem("fe_ferrochromium_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROMAGNESIUM_INGOT = ITEMS.registerItem("fe_ferromagnesium_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROMANGANESE_INGOT = ITEMS.registerItem("fe_ferromanganese_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROMOLYBDENUM_INGOT = ITEMS.registerItem("fe_ferromolybdenum_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERRONICKEL_INGOT = ITEMS.registerItem("fe_ferronickel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROPHOSPHORUS_INGOT = ITEMS.registerItem("fe_ferrophosphorus_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROSILICON_INGOT = ITEMS.registerItem("fe_ferrosilicon_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROTITANIUM_INGOT = ITEMS.registerItem("fe_ferrotitanium_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROVANADIUM_INGOT = ITEMS.registerItem("fe_ferrovanadium_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HIGHSPEED_STEEL_INGOT = ITEMS.registerItem("fe_highspeed_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HSLA_STEEL_INGOT = ITEMS.registerItem("fe_hsla_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> INVAR_INGOT = ITEMS.registerItem("fe_invar_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> IRON_HYDRIDE_INGOT = ITEMS.registerItem("fe_iron_hydride_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> KANTHAL_INGOT = ITEMS.registerItem("fe_kanthal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> KOVAR_INGOT = ITEMS.registerItem("fe_kovar_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MARAGING_STEEL_INGOT = ITEMS.registerItem("fe_maraging_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MUSHET_STEEL_INGOT = ITEMS.registerItem("fe_mushet_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PIG_IRON_INGOT = ITEMS.registerItem("fe_pig_iron_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> REYNOLDS_FTO_INGOT = ITEMS.registerItem("fe_reynolds_fto_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILICON_STEEL_INGOT = ITEMS.registerItem("fe_silicon_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_STEEL_INGOT = ITEMS.registerItem("fe_silver_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SPIEGELEISEN_INGOT = ITEMS.registerItem("fe_spiegeleisen_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SPRING_STEEL_INGOT = ITEMS.registerItem("fe_spring_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STAINLESS_STEEL_INGOT = ITEMS.registerItem("fe_stainless_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STABALLOY_INGOT = ITEMS.registerItem("fe_staballoy_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STEEL_INGOT = ITEMS.registerItem("fe_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TOOL_STEEL_INGOT = ITEMS.registerItem("fe_tool_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WEATHERING_STEEL_INGOT = ITEMS.registerItem("fe_weathering_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WOOTZ_STEEL_INGOT = ITEMS.registerItem("fe_wootz_steel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WROUGHT_IRON_INGOT = ITEMS.registerItem("fe_wrought_iron_ingot",
            Item::new, new Item.Properties());

    //Lead
    public static final DeferredItem<Item> MOLYBDOCHALKOS_INGOT = ITEMS.registerItem("pb_molybdochalkos_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SOLDER_INGOT = ITEMS.registerItem("pb_solder_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TERNE_INGOT = ITEMS.registerItem("pb_terne_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TYPE_METAL_INGOT = ITEMS.registerItem("pb_type_metal_ingot",
            Item::new, new Item.Properties());

    //Magnesium
    public static final DeferredItem<Item> ELEKTRON_INGOT = ITEMS.registerItem("mg_elektron_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TMGALZN_INGOT = ITEMS.registerItem("mg_tmgalzn_ingot",
            Item::new, new Item.Properties());

    //Manganese
    public static final DeferredItem<Item> MNFZ_INGOT = ITEMS.registerItem("mn_mnfz_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MNSZ_INGOT = ITEMS.registerItem("mn_mnsz_ingot",
            Item::new, new Item.Properties());

    //Mercury (Cinnabar)
    public static final DeferredItem<Item> ZINC_AMALGAM_INGOT = ITEMS.registerItem("hg_zinc_amalgam_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ASHTADHATU_INGOT = ITEMS.registerItem("hg_ashtadhatu_ingot",
            Item::new, new Item.Properties());

    //Nickel
    public static final DeferredItem<Item> ALUMEL_INGOT = ITEMS.registerItem("ni_alumel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRIGHTRAY_INGOT = ITEMS.registerItem("ni_brightray_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHROMEL_INGOT = ITEMS.registerItem("ni_chromel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COIN_SILVER_INGOT = ITEMS.registerItem("ni_coin_silver_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COPPER_NICKEL_INGOT = ITEMS.registerItem("ni_copper_nickel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CUPRONICKEL_INGOT = ITEMS.registerItem("ni_cupronickel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GERMAN_SILVER_INGOT = ITEMS.registerItem("ni_german_silver_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HASTELLOY_INGOT = ITEMS.registerItem("ni_hastelloy_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HAUSLER_INGOT = ITEMS.registerItem("ni_hausler_alloy_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> INCONEL_INGOT = ITEMS.registerItem("ni_inconel_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> INCONEL_SES_INGOT = ITEMS.registerItem("ni_inconel_ses_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MONEL_METAL_INGOT = ITEMS.registerItem("ni_monel_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_CARBON_INGOT = ITEMS.registerItem("ni_nickel_carbon_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_HYDRIDE_INGOT = ITEMS.registerItem("ni_nickel_hydride_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICROSIL_INGOT = ITEMS.registerItem("ni_nicrosil_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NIMONIC_INGOT = ITEMS.registerItem("ni_nimonic_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NISIL_INGOT = ITEMS.registerItem("ni_nisil_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NITINOL_INGOT = ITEMS.registerItem("ni_nitinol_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MU_METAL_INGOT = ITEMS.registerItem("ni_mu_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PERMALLOY_INGOT = ITEMS.registerItem("ni_permalloy_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SUPERMALLOY_INGOT = ITEMS.registerItem("ni_supermalloy_ingot",
            Item::new, new Item.Properties());

    //Potassium
    public static final DeferredItem<Item> NAK_INGOT = ITEMS.registerItem("k_nak_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> KLI_INGOT = ITEMS.registerItem("k_kli_ingot",
            Item::new, new Item.Properties());

    //Rhodium
    public static final DeferredItem<Item> PSEUDO_PALLADIUM_INGOT = ITEMS.registerItem("rh_pseudo_palladium_ingot",
            Item::new, new Item.Properties());

    //Scandium
    public static final DeferredItem<Item> SCANDIUM_HYDRIDE_INGOT = ITEMS.registerItem("sc_scandium_hydride_ingot",
            Item::new, new Item.Properties());

    //Silver
    public static final DeferredItem<Item> ARGENTIUM_STERLING_SILVER_INGOT = ITEMS.registerItem("ag_argentium_sterling_silver_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRITANNIA_SILVER_INGOT = ITEMS.registerItem("ag_britannia_silver_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DORE_INGOT = ITEMS.registerItem("ag_dore_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DYMALLOY_INGOT = ITEMS.registerItem("ag_dymalloy_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GOLOID_INGOT = ITEMS.registerItem("ag_goloid_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PLATINUM_SILVER_INGOT = ITEMS.registerItem("ag_platinum_silver_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SHIBUICHI_INGOT = ITEMS.registerItem("ag_shibuichi_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STERLING_SILVER_INGOT = ITEMS.registerItem("ag_sterling_silver_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TIBETAN_SILVER_INGOT = ITEMS.registerItem("ag_tibetan_silver_ingot",
            Item::new, new Item.Properties());

    //Tin
    public static final DeferredItem<Item> BABBITT_INGOT = ITEMS.registerItem("sn_babbitt_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRITANNIUM_INGOT = ITEMS.registerItem("sn_britannium_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PEWTER_INGOT = ITEMS.registerItem("sn_pewter_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> QUEENS_METAL_INGOT = ITEMS.registerItem("sn_queens_metal_ingot",
            Item::new, new Item.Properties());

    //Titanium
    public static final DeferredItem<Item> SAL_FV_INGOT = ITEMS.registerItem("ti_salfv_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BETA_C_INGOT = ITEMS.registerItem("ti_betac_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GUM_METAL_INGOT = ITEMS.registerItem("ti_gum_metal_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_GOLD_INGOT = ITEMS.registerItem("ti_titanium_gold_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_HYDRIDE_INGOT = ITEMS.registerItem("ti_titanium_hydride_ingot",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_NITRIDE_INGOT = ITEMS.registerItem("ti_titanium_nitride_ingot",
            Item::new, new Item.Properties());

    //Zirconium
    public static final DeferredItem<Item> ZIRCALOY_INGOT = ITEMS.registerItem("zr_zircaloy_ingot",
            Item::new, new Item.Properties());

    //Alloys - Nuggets
    public static final DeferredItem<Item> AA_NUGGET = ITEMS.registerItem("al_aa_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> AL_LI_NUGGET = ITEMS.registerItem("al_alli_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALNICO_NUGGET = ITEMS.registerItem("al_alnico_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALUMINIUM_SCANDIUM_NUGGET = ITEMS.registerItem("al_aluminium_scandium_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BIRMABRIGHT_NUGGET = ITEMS.registerItem("al_birmabright_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DEVARDA_NUGGET = ITEMS.registerItem("al_devarda_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DURALUMIN_NUGGET = ITEMS.registerItem("al_duralumin_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HIDUMINIUM_NUGGET = ITEMS.registerItem("al_hiduminium_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HYDRONALIUM_NUGGET = ITEMS.registerItem("al_hydronalium_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ITALMA_NUGGET = ITEMS.registerItem("al_italma_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MAGNALIUM_NUGGET = ITEMS.registerItem("al_magnalium_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MAGNOX_NUGGET = ITEMS.registerItem("al_magnox_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NAMBE_NUGGET = ITEMS.registerItem("al_nambe_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NITIAL_NUGGET = ITEMS.registerItem("al_nitial_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILUMIN_NUGGET = ITEMS.registerItem("al_silumin_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> Y_ALLOY_NUGGET = ITEMS.registerItem("al_yalloy_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ZAMAK_NUGGET = ITEMS.registerItem("al_zamak_nugget",
            Item::new, new Item.Properties());

    //Beryllium Alloys
    public static final DeferredItem<Item> LOCKALLOY_NUGGET = ITEMS.registerItem("be_lockalloy_nugget",
            Item::new, new Item.Properties());

    //Bismuth Alloys
    public static final DeferredItem<Item> BISMANOL_NUGGET = ITEMS.registerItem("bi_bismanol_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CERROBEND_NUGGET = ITEMS.registerItem("bi_cerrobend_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CERROSAFE_NUGGET = ITEMS.registerItem("bi_cerrosafe_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FIELDS_METAL_NUGGET = ITEMS.registerItem("bi_fields_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ROSE_METAL_NUGGET = ITEMS.registerItem("bi_rose_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WOODS_METAL_NUGGET = ITEMS.registerItem("bi_woods_metal_nugget",
            Item::new, new Item.Properties());

    //Chromium Alloys
    public static final DeferredItem<Item> CHROMIUM_HYDRIDE_NUGGET = ITEMS.registerItem("cr_chromium_hydride_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CRNISZWTI_NUGGET = ITEMS.registerItem("cr_crniszwti_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICHROME_NUGGET = ITEMS.registerItem("cr_nichrome_nugget",
            Item::new, new Item.Properties());

    //Cobalt Alloys
    public static final DeferredItem<Item> ELGILOY_NUGGET = ITEMS.registerItem("co_elgiloy_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MEGALLIUM_NUGGET = ITEMS.registerItem("co_megallium_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STELLITE_NUGGET = ITEMS.registerItem("co_stellite_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TALONITE_NUGGET = ITEMS.registerItem("co_talonite_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ULTIMET_NUGGET = ITEMS.registerItem("co_ultimet_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> VITALLIUM_NUGGET = ITEMS.registerItem("co_vitallium_nugget",
            Item::new, new Item.Properties());

    //Copper Alloys
    public static final DeferredItem<Item> ALUMINIUM_BRONZE_NUGGET = ITEMS.registerItem("cu_aluminium_bronze_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ARSENICAL_BRONZE_NUGGET = ITEMS.registerItem("cu_arsenical_bronze_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ARSENICAL_COPPER_NUGGET = ITEMS.registerItem("cu_arsenical_copper_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BELL_METAL_NUGGET = ITEMS.registerItem("cu_bell_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BERYLLIUM_COPPER_NUGGET = ITEMS.registerItem("cu_beryllium_copper_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BILLON_NUGGET = ITEMS.registerItem("cu_billon_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRASS_NUGGET = ITEMS.registerItem("cu_brass_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRONZE_NUGGET = ITEMS.registerItem("cu_bronze_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CALAMINE_BRASS_NUGGET = ITEMS.registerItem("cu_calamine_brass_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHINESE_SILVER_NUGGET = ITEMS.registerItem("cu_chinese_silver_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CONSTANTAN_NUGGET = ITEMS.registerItem("cu_constantan_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COPPER_HYDRIDE_NUGGET = ITEMS.registerItem("cu_copper_hydride_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COPPER_TUNGSTEN_NUGGET = ITEMS.registerItem("cu_copper_tungsten_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CORINTHIAN_BRONZE_NUGGET = ITEMS.registerItem("cu_corinthian_bronze_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CUNIFE_NUGGET = ITEMS.registerItem("cu_cunife_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CUAG_NUGGET = ITEMS.registerItem("cu_cuag_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CYMBAL_ALLOY_NUGGET = ITEMS.registerItem("cu_cymbal_alloy_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DUTCH_METAL_NUGGET = ITEMS.registerItem("cu_dutch_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FLORENTINE_BRONZE_NUGGET = ITEMS.registerItem("cu_florentine_bronze_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GILDING_METAL_NUGGET = ITEMS.registerItem("cu_gilding_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GLUCYDUR_NUGGET = ITEMS.registerItem("cu_glucydur_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GUANIN_NUGGET = ITEMS.registerItem("cu_guanin_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GUN_METAL_NUGGET = ITEMS.registerItem("cu_gun_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HEPATIZON_NUGGET = ITEMS.registerItem("cu_hepatizon_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MANGANIN_NUGGET = ITEMS.registerItem("cu_manganin_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MELCHIOR_NUGGET = ITEMS.registerItem("cu_melchior_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MUNTZ_METAL_NUGGET = ITEMS.registerItem("cu_muntz_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_SILVER_NUGGET = ITEMS.registerItem("cu_nickel_silver_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NORDIC_GOLD_NUGGET = ITEMS.registerItem("cu_nordic_gold_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ORMOLU_NUGGET = ITEMS.registerItem("cu_ormolu_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PHOSPHOR_BRONZE_NUGGET = ITEMS.registerItem("cu_phosphor_bronze_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PINCHBECK_NUGGET = ITEMS.registerItem("cu_pinchbeck_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PRINCES_METAL_NUGGET = ITEMS.registerItem("cu_princes_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SHAKUDO_NUGGET = ITEMS.registerItem("cu_shakudo_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILICON_BRONZE_NUGGET = ITEMS.registerItem("cu_silicon_bronze_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SPECULUM_METAL_NUGGET = ITEMS.registerItem("cu_speculum_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TOMBAC_NUGGET = ITEMS.registerItem("cu_tombac_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TUMBAGA_NUGGET = ITEMS.registerItem("cu_tumbaga_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WHITE_BRONZE_NUGGET = ITEMS.registerItem("cu_white_bronze_nugget",
            Item::new, new Item.Properties());

    //Gallium
    public static final DeferredItem<Item> AL_GA_NUGGET = ITEMS.registerItem("ga_alga_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GALFENOL_NUGGET = ITEMS.registerItem("ga_galfenol_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GALINSTAN_NUGGET = ITEMS.registerItem("ga_galinstan_nugget",
            Item::new, new Item.Properties());

    //Gold
    public static final DeferredItem<Item> COLORED_GOLD_NUGGET = ITEMS.registerItem("au_colored_gold_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CROWN_GOLD_NUGGET = ITEMS.registerItem("au_crown_gold_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ELECTRUM_NUGGET = ITEMS.registerItem("au_electrum_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> RHODITE_NUGGET = ITEMS.registerItem("au_rhodite_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ROSE_GOLD_NUGGET = ITEMS.registerItem("au_rose_gold_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WHITE_GOLD_NUGGET = ITEMS.registerItem("au_white_gold_nugget",
            Item::new, new Item.Properties());

    //Iron
    public static final DeferredItem<Item> ANTHRACITE_IRON_NUGGET = ITEMS.registerItem("fe_anthracite_iron_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BULAT_STEEL_NUGGET = ITEMS.registerItem("fe_bulat_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CAST_IRON_NUGGET = ITEMS.registerItem("fe_cast_iron_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHROMOLY_NUGGET = ITEMS.registerItem("fe_chromoly_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CRUCIBLE_STEEL_NUGGET = ITEMS.registerItem("fe_crucible_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DAMASCUS_STEEL_NUGGET = ITEMS.registerItem("fe_damascus_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DUCOL_NUGGET = ITEMS.registerItem("fe_ducol_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ELINVAR_NUGGET = ITEMS.registerItem("fe_elinvar_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERNICO_NUGGET = ITEMS.registerItem("fe_fernico_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROCHROMIUM_NUGGET = ITEMS.registerItem("fe_ferrochromium_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROMAGNESIUM_NUGGET = ITEMS.registerItem("fe_ferromagnesium_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROMANGANESE_NUGGET = ITEMS.registerItem("fe_ferromanganese_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROMOLYBDENUM_NUGGET = ITEMS.registerItem("fe_ferromolybdenum_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERRONICKEL_NUGGET = ITEMS.registerItem("fe_ferronickel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROPHOSPHORUS_NUGGET = ITEMS.registerItem("fe_ferrophosphorus_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROSILICON_NUGGET = ITEMS.registerItem("fe_ferrosilicon_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROTITANIUM_NUGGET = ITEMS.registerItem("fe_ferrotitanium_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROVANADIUM_NUGGET = ITEMS.registerItem("fe_ferrovanadium_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HIGHSPEED_STEEL_NUGGET = ITEMS.registerItem("fe_highspeed_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HSLA_STEEL_NUGGET = ITEMS.registerItem("fe_hsla_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> INVAR_NUGGET = ITEMS.registerItem("fe_invar_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> IRON_HYDRIDE_NUGGET = ITEMS.registerItem("fe_iron_hydride_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> KANTHAL_NUGGET = ITEMS.registerItem("fe_kanthal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> KOVAR_NUGGET = ITEMS.registerItem("fe_kovar_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MARAGING_STEEL_NUGGET = ITEMS.registerItem("fe_maraging_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MUSHET_STEEL_NUGGET = ITEMS.registerItem("fe_mushet_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PIG_IRON_NUGGET = ITEMS.registerItem("fe_pig_iron_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> REYNOLDS_FTO_NUGGET = ITEMS.registerItem("fe_reynolds_fto_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILICON_STEEL_NUGGET = ITEMS.registerItem("fe_silicon_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_STEEL_NUGGET = ITEMS.registerItem("fe_silver_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SPIEGELEISEN_NUGGET = ITEMS.registerItem("fe_spiegeleisen_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SPRING_STEEL_NUGGET = ITEMS.registerItem("fe_spring_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STAINLESS_STEEL_NUGGET = ITEMS.registerItem("fe_stainless_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STABALLOY_NUGGET = ITEMS.registerItem("fe_staballoy_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STEEL_NUGGET = ITEMS.registerItem("fe_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TOOL_STEEL_NUGGET = ITEMS.registerItem("fe_tool_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WEATHERING_STEEL_NUGGET = ITEMS.registerItem("fe_weathering_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WOOTZ_STEEL_NUGGET = ITEMS.registerItem("fe_wootz_steel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WROUGHT_IRON_NUGGET = ITEMS.registerItem("fe_wrought_iron_nugget",
            Item::new, new Item.Properties());

    //Lead
    public static final DeferredItem<Item> MOLYBDOCHALKOS_NUGGET = ITEMS.registerItem("pb_molybdochalkos_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SOLDER_NUGGET = ITEMS.registerItem("pb_solder_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TERNE_NUGGET = ITEMS.registerItem("pb_terne_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TYPE_METAL_NUGGET = ITEMS.registerItem("pb_type_metal_nugget",
            Item::new, new Item.Properties());

    //Magnesium
    public static final DeferredItem<Item> ELEKTRON_NUGGET = ITEMS.registerItem("mg_elektron_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TMGALZN_NUGGET = ITEMS.registerItem("mg_tmgalzn_nugget",
            Item::new, new Item.Properties());

    //Manganese
    public static final DeferredItem<Item> MNFZ_NUGGET = ITEMS.registerItem("mn_mnfz_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MNSZ_NUGGET = ITEMS.registerItem("mn_mnsz_nugget",
            Item::new, new Item.Properties());

    //Mercury (Cinnabar)
    public static final DeferredItem<Item> ZINC_AMALGAM_NUGGET = ITEMS.registerItem("hg_zinc_amalgam_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ASHTADHATU_NUGGET = ITEMS.registerItem("hg_ashtadhatu_nugget",
            Item::new, new Item.Properties());

    //Nickel
    public static final DeferredItem<Item> ALUMEL_NUGGET = ITEMS.registerItem("ni_alumel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRIGHTRAY_NUGGET = ITEMS.registerItem("ni_brightray_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHROMEL_NUGGET = ITEMS.registerItem("ni_chromel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COIN_SILVER_NUGGET = ITEMS.registerItem("ni_coin_silver_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COPPER_NICKEL_NUGGET = ITEMS.registerItem("ni_copper_nickel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CUPRONICKEL_NUGGET = ITEMS.registerItem("ni_cupronickel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GERMAN_SILVER_NUGGET = ITEMS.registerItem("ni_german_silver_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HASTELLOY_NUGGET = ITEMS.registerItem("ni_hastelloy_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HAUSLER_NUGGET = ITEMS.registerItem("ni_hausler_alloy_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> INCONEL_NUGGET = ITEMS.registerItem("ni_inconel_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> INCONEL_SES_NUGGET = ITEMS.registerItem("ni_inconel_ses_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item>  MONEL_METAL_NUGGET = ITEMS.registerItem("ni_monel_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_CARBON_NUGGET = ITEMS.registerItem("ni_nickel_carbon_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_HYDRIDE_NUGGET = ITEMS.registerItem("ni_nickel_hydride_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICROSIL_NUGGET = ITEMS.registerItem("ni_nicrosil_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NIMONIC_NUGGET = ITEMS.registerItem("ni_nimonic_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NISIL_NUGGET = ITEMS.registerItem("ni_nisil_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NITINOL_NUGGET = ITEMS.registerItem("ni_nitinol_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MU_METAL_NUGGET = ITEMS.registerItem("ni_mu_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PERMALLOY_NUGGET = ITEMS.registerItem("ni_permalloy_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SUPERMALLOY_NUGGET = ITEMS.registerItem("ni_supermalloy_nugget",
            Item::new, new Item.Properties());

    //Potassium
    public static final DeferredItem<Item> NAK_NUGGET = ITEMS.registerItem("k_nak_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> KLI_NUGGET = ITEMS.registerItem("k_kli_nugget",
            Item::new, new Item.Properties());

    //Rhodium
    public static final DeferredItem<Item> PSEUDO_PALLADIUM_NUGGET = ITEMS.registerItem("rh_pseudo_palladium_nugget",
            Item::new, new Item.Properties());

    //Scandium
    public static final DeferredItem<Item> SCANDIUM_HYDRIDE_NUGGET = ITEMS.registerItem("sc_scandium_hydride_nugget",
            Item::new, new Item.Properties());

    //Silver
    public static final DeferredItem<Item> ARGENTIUM_STERLING_SILVER_NUGGET = ITEMS.registerItem("ag_argentium_sterling_silver_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRITANNIA_SILVER_NUGGET = ITEMS.registerItem("ag_britannia_silver_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DORE_NUGGET = ITEMS.registerItem("ag_dore_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DYMALLOY_NUGGET = ITEMS.registerItem("ag_dymalloy_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GOLOID_NUGGET = ITEMS.registerItem("ag_goloid_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PLATINUM_SILVER_NUGGET = ITEMS.registerItem("ag_platinum_silver_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SHIBUICHI_NUGGET = ITEMS.registerItem("ag_shibuichi_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STERLING_SILVER_NUGGET = ITEMS.registerItem("ag_sterling_silver_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TIBETAN_SILVER_NUGGET = ITEMS.registerItem("ag_tibetan_silver_nugget",
            Item::new, new Item.Properties());

    //Tin
    public static final DeferredItem<Item> BABBITT_NUGGET = ITEMS.registerItem("sn_babbitt_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRITANNIUM_NUGGET = ITEMS.registerItem("sn_britannium_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PEWTER_NUGGET = ITEMS.registerItem("sn_pewter_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> QUEENS_METAL_NUGGET = ITEMS.registerItem("sn_queens_metal_nugget",
            Item::new, new Item.Properties());

    //Titanium
    public static final DeferredItem<Item> SAL_FV_NUGGET = ITEMS.registerItem("ti_salfv_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BETA_C_NUGGET = ITEMS.registerItem("ti_betac_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GUM_METAL_NUGGET = ITEMS.registerItem("ti_gum_metal_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_GOLD_NUGGET = ITEMS.registerItem("ti_titanium_gold_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_HYDRIDE_NUGGET = ITEMS.registerItem("ti_titanium_hydride_nugget",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_NITRIDE_NUGGET = ITEMS.registerItem("ti_titanium_nitride_nugget",
            Item::new, new Item.Properties());

    //Zirconium
    public static final DeferredItem<Item> ZIRCALOY_NUGGET = ITEMS.registerItem("zr_zircaloy_nugget",
            Item::new, new Item.Properties());

    //Alloys - Dust
    public static final DeferredItem<Item> AA_DUST = ITEMS.registerItem("al_aa_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> AL_LI_DUST = ITEMS.registerItem("al_alli_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALNICO_DUST = ITEMS.registerItem("al_alnico_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALUMINIUM_SCANDIUM_DUST = ITEMS.registerItem("al_aluminium_scandium_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BIRMABRIGHT_DUST = ITEMS.registerItem("al_birmabright_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DEVARDA_DUST = ITEMS.registerItem("al_devarda_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DURALUMIN_DUST = ITEMS.registerItem("al_duralumin_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HIDUMINIUM_DUST = ITEMS.registerItem("al_hiduminium_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HYDRONALIUM_DUST = ITEMS.registerItem("al_hydronalium_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ITALMA_DUST = ITEMS.registerItem("al_italma_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MAGNALIUM_DUST = ITEMS.registerItem("al_magnalium_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MAGNOX_DUST = ITEMS.registerItem("al_magnox_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NAMBE_DUST = ITEMS.registerItem("al_nambe_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NITIAL_DUST = ITEMS.registerItem("al_nitial_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILUMIN_DUST = ITEMS.registerItem("al_silumin_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> Y_ALLOY_DUST = ITEMS.registerItem("al_yalloy_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ZAMAK_DUST = ITEMS.registerItem("al_zamak_dust",
            Item::new, new Item.Properties());

    //Beryllium Alloys
    public static final DeferredItem<Item> LOCKALLOY_DUST = ITEMS.registerItem("be_lockalloy_dust",
            Item::new, new Item.Properties());

    //Bismuth Alloys
    public static final DeferredItem<Item> BISMANOL_DUST = ITEMS.registerItem("bi_bismanol_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CERROBEND_DUST = ITEMS.registerItem("bi_cerrobend_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CERROSAFE_DUST = ITEMS.registerItem("bi_cerrosafe_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FIELDS_METAL_DUST = ITEMS.registerItem("bi_fields_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ROSE_METAL_DUST = ITEMS.registerItem("bi_rose_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WOODS_METAL_DUST = ITEMS.registerItem("bi_woods_metal_dust",
            Item::new, new Item.Properties());

    //Chromium Alloys
    public static final DeferredItem<Item> CHROMIUM_HYDRIDE_DUST = ITEMS.registerItem("cr_chromium_hydride_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CRNISZWTI_DUST = ITEMS.registerItem("cr_crniszwti_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICHROME_DUST = ITEMS.registerItem("cr_nichrome_dust",
            Item::new, new Item.Properties());

    //Cobalt Alloys
    public static final DeferredItem<Item> ELGILOY_DUST = ITEMS.registerItem("co_elgiloy_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MEGALLIUM_DUST = ITEMS.registerItem("co_megallium_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STELLITE_DUST = ITEMS.registerItem("co_stellite_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TALONITE_DUST = ITEMS.registerItem("co_talonite_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ULTIMET_DUST = ITEMS.registerItem("co_ultimet_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> VITALLIUM_DUST = ITEMS.registerItem("co_vitallium_dust",
            Item::new, new Item.Properties());

    //Copper Alloys
    public static final DeferredItem<Item> ALUMINIUM_BRONZE_DUST = ITEMS.registerItem("cu_aluminium_bronze_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ARSENICAL_BRONZE_DUST = ITEMS.registerItem("cu_arsenical_bronze_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ARSENICAL_COPPER_DUST = ITEMS.registerItem("cu_arsenical_copper_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BELL_METAL_DUST = ITEMS.registerItem("cu_bell_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BERYLLIUM_COPPER_DUST = ITEMS.registerItem("cu_beryllium_copper_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BILLON_DUST = ITEMS.registerItem("cu_billon_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRASS_DUST = ITEMS.registerItem("cu_brass_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRONZE_DUST = ITEMS.registerItem("cu_bronze_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CALAMINE_BRASS_DUST = ITEMS.registerItem("cu_calamine_brass_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHINESE_SILVER_DUST = ITEMS.registerItem("cu_chinese_silver_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CONSTANTAN_DUST = ITEMS.registerItem("cu_constantan_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COPPER_HYDRIDE_DUST = ITEMS.registerItem("cu_copper_hydride_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COPPER_TUNGSTEN_DUST = ITEMS.registerItem("cu_copper_tungsten_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CORINTHIAN_BRONZE_DUST = ITEMS.registerItem("cu_corinthian_bronze_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CUNIFE_DUST = ITEMS.registerItem("cu_cunife_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CUAG_DUST = ITEMS.registerItem("cu_cuag_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CYMBAL_ALLOY_DUST = ITEMS.registerItem("cu_cymbal_alloy_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DUTCH_METAL_DUST = ITEMS.registerItem("cu_dutch_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FLORENTINE_BRONZE_DUST = ITEMS.registerItem("cu_florentine_bronze_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GILDING_METAL_DUST = ITEMS.registerItem("cu_gilding_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GLUCYDUR_DUST = ITEMS.registerItem("cu_glucydur_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GUANIN_DUST = ITEMS.registerItem("cu_guanin_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GUN_METAL_DUST = ITEMS.registerItem("cu_gun_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HEPATIZON_DUST = ITEMS.registerItem("cu_hepatizon_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MANGANIN_DUST = ITEMS.registerItem("cu_manganin_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MELCHIOR_DUST = ITEMS.registerItem("cu_melchior_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MUNTZ_METAL_DUST = ITEMS.registerItem("cu_muntz_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_SILVER_DUST = ITEMS.registerItem("cu_nickel_silver_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NORDIC_GOLD_DUST = ITEMS.registerItem("cu_nordic_gold_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ORMOLU_DUST = ITEMS.registerItem("cu_ormolu_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PHOSPHOR_BRONZE_DUST = ITEMS.registerItem("cu_phosphor_bronze_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PINCHBECK_DUST = ITEMS.registerItem("cu_pinchbeck_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PRINCES_METAL_DUST = ITEMS.registerItem("cu_princes_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SHAKUDO_DUST = ITEMS.registerItem("cu_shakudo_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILICON_BRONZE_DUST = ITEMS.registerItem("cu_silicon_bronze_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SPECULUM_METAL_DUST = ITEMS.registerItem("cu_speculum_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TOMBAC_DUST = ITEMS.registerItem("cu_tombac_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TUMBAGA_DUST = ITEMS.registerItem("cu_tumbaga_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WHITE_BRONZE_DUST = ITEMS.registerItem("cu_white_bronze_dust",
            Item::new, new Item.Properties());

    //Gallium
    public static final DeferredItem<Item> AL_GA_DUST = ITEMS.registerItem("ga_alga_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GALFENOL_DUST = ITEMS.registerItem("ga_galfenol_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GALINSTAN_DUST = ITEMS.registerItem("ga_galinstan_dust",
            Item::new, new Item.Properties());

    //Gold
    public static final DeferredItem<Item> COLORED_GOLD_DUST = ITEMS.registerItem("au_colored_gold_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CROWN_GOLD_DUST = ITEMS.registerItem("au_crown_gold_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ELECTRUM_DUST = ITEMS.registerItem("au_electrum_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> RHODITE_DUST = ITEMS.registerItem("au_rhodite_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ROSE_GOLD_DUST = ITEMS.registerItem("au_rose_gold_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WHITE_GOLD_DUST = ITEMS.registerItem("au_white_gold_dust",
            Item::new, new Item.Properties());

    //Iron
    public static final DeferredItem<Item> ANTHRACITE_IRON_DUST = ITEMS.registerItem("fe_anthracite_iron_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BULAT_STEEL_DUST = ITEMS.registerItem("fe_bulat_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CAST_IRON_DUST = ITEMS.registerItem("fe_cast_iron_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHROMOLY_DUST = ITEMS.registerItem("fe_chromoly_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CRUCIBLE_STEEL_DUST = ITEMS.registerItem("fe_crucible_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DAMASCUS_STEEL_DUST = ITEMS.registerItem("fe_damascus_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DUCOL_DUST = ITEMS.registerItem("fe_ducol_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ELINVAR_DUST = ITEMS.registerItem("fe_elinvar_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERNICO_DUST = ITEMS.registerItem("fe_fernico_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROCHROMIUM_DUST = ITEMS.registerItem("fe_ferrochromium_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROMAGNESIUM_DUST = ITEMS.registerItem("fe_ferromagnesium_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROMANGANESE_DUST = ITEMS.registerItem("fe_ferromanganese_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROMOLYBDENUM_DUST = ITEMS.registerItem("fe_ferromolybdenum_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERRONICKEL_DUST = ITEMS.registerItem("fe_ferronickel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROPHOSPHORUS_DUST = ITEMS.registerItem("fe_ferrophosphorus_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROSILICON_DUST = ITEMS.registerItem("fe_ferrosilicon_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROTITANIUM_DUST = ITEMS.registerItem("fe_ferrotitanium_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FERROVANADIUM_DUST = ITEMS.registerItem("fe_ferrovanadium_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HIGHSPEED_STEEL_DUST = ITEMS.registerItem("fe_highspeed_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HSLA_STEEL_DUST = ITEMS.registerItem("fe_hsla_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> INVAR_DUST = ITEMS.registerItem("fe_invar_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> IRON_HYDRIDE_DUST = ITEMS.registerItem("fe_iron_hydride_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> KANTHAL_DUST = ITEMS.registerItem("fe_kanthal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> KOVAR_DUST = ITEMS.registerItem("fe_kovar_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MARAGING_STEEL_DUST = ITEMS.registerItem("fe_maraging_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MUSHET_STEEL_DUST = ITEMS.registerItem("fe_mushet_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PIG_IRON_DUST = ITEMS.registerItem("fe_pig_iron_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> REYNOLDS_FTO_DUST = ITEMS.registerItem("fe_reynolds_fto_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILICON_STEEL_DUST = ITEMS.registerItem("fe_silicon_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_STEEL_DUST = ITEMS.registerItem("fe_silver_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SPIEGELEISEN_DUST = ITEMS.registerItem("fe_spiegeleisen_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SPRING_STEEL_DUST = ITEMS.registerItem("fe_spring_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STAINLESS_STEEL_DUST = ITEMS.registerItem("fe_stainless_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STABALLOY_DUST = ITEMS.registerItem("fe_staballoy_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STEEL_DUST = ITEMS.registerItem("fe_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TOOL_STEEL_DUST = ITEMS.registerItem("fe_tool_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WEATHERING_STEEL_DUST = ITEMS.registerItem("fe_weathering_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WOOTZ_STEEL_DUST = ITEMS.registerItem("fe_wootz_steel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> WROUGHT_IRON_DUST = ITEMS.registerItem("fe_wrought_iron_dust",
            Item::new, new Item.Properties());

    //Lead
    public static final DeferredItem<Item> MOLYBDOCHALKOS_DUST = ITEMS.registerItem("pb_molybdochalkos_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SOLDER_DUST = ITEMS.registerItem("pb_solder_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TERNE_DUST = ITEMS.registerItem("pb_terne_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TYPE_METAL_DUST = ITEMS.registerItem("pb_type_metal_dust",
            Item::new, new Item.Properties());

    //Magnesium
    public static final DeferredItem<Item> ELEKTRON_DUST = ITEMS.registerItem("mg_elektron_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TMGALZN_DUST = ITEMS.registerItem("mg_tmgalzn_dust",
            Item::new, new Item.Properties());

    //Manganese
    public static final DeferredItem<Item> MNFZ_DUST = ITEMS.registerItem("mn_mnfz_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MNSZ_DUST = ITEMS.registerItem("mn_mnsz_dust",
            Item::new, new Item.Properties());

    //Mercury (Cinnabar)
    public static final DeferredItem<Item> ZINC_AMALGAM_DUST = ITEMS.registerItem("hg_zinc_amalgam_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ASHTADHATU_DUST = ITEMS.registerItem("hg_ashtadhatu_dust",
            Item::new, new Item.Properties());

    //Nickel
    public static final DeferredItem<Item> ALUMEL_DUST = ITEMS.registerItem("ni_alumel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRIGHTRAY_DUST = ITEMS.registerItem("ni_brightray_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CHROMEL_DUST = ITEMS.registerItem("ni_chromel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COIN_SILVER_DUST = ITEMS.registerItem("ni_coin_silver_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> COPPER_NICKEL_DUST = ITEMS.registerItem("ni_copper_nickel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CUPRONICKEL_DUST = ITEMS.registerItem("ni_cupronickel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GERMAN_SILVER_DUST = ITEMS.registerItem("ni_german_silver_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HASTELLOY_DUST = ITEMS.registerItem("ni_hastelloy_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HAUSLER_DUST = ITEMS.registerItem("ni_hausler_alloy_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> INCONEL_DUST = ITEMS.registerItem("ni_inconel_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> INCONEL_SES_DUST = ITEMS.registerItem("ni_inconel_ses_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item>  MONEL_METAL_DUST = ITEMS.registerItem("ni_monel_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_CARBON_DUST = ITEMS.registerItem("ni_nickel_carbon_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICKEL_HYDRIDE_DUST = ITEMS.registerItem("ni_nickel_hydride_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NICROSIL_DUST = ITEMS.registerItem("ni_nicrosil_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NIMONIC_DUST = ITEMS.registerItem("ni_nimonic_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NISIL_DUST = ITEMS.registerItem("ni_nisil_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NITINOL_DUST = ITEMS.registerItem("ni_nitinol_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> MU_METAL_DUST = ITEMS.registerItem("ni_mu_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PERMALLOY_DUST = ITEMS.registerItem("ni_permalloy_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SUPERMALLOY_DUST = ITEMS.registerItem("ni_supermalloy_dust",
            Item::new, new Item.Properties());

    //Potassium
    public static final DeferredItem<Item> NAK_DUST = ITEMS.registerItem("k_nak_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> KLI_DUST = ITEMS.registerItem("k_kli_dust",
            Item::new, new Item.Properties());

    //Rhodium
    public static final DeferredItem<Item> PSEUDO_PALLADIUM_DUST = ITEMS.registerItem("rh_pseudo_palladium_dust",
            Item::new, new Item.Properties());

    //Scandium
    public static final DeferredItem<Item> SCANDIUM_HYDRIDE_DUST = ITEMS.registerItem("sc_scandium_hydride_dust",
            Item::new, new Item.Properties());

    //Silver
    public static final DeferredItem<Item> ARGENTIUM_STERLING_SILVER_DUST = ITEMS.registerItem("ag_argentium_sterling_silver_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRITANNIA_SILVER_DUST = ITEMS.registerItem("ag_britannia_silver_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DORE_DUST = ITEMS.registerItem("ag_dore_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> DYMALLOY_DUST = ITEMS.registerItem("ag_dymalloy_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GOLOID_DUST = ITEMS.registerItem("ag_goloid_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PLATINUM_SILVER_DUST = ITEMS.registerItem("ag_platinum_silver_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SHIBUICHI_DUST = ITEMS.registerItem("ag_shibuichi_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> STERLING_SILVER_DUST = ITEMS.registerItem("ag_sterling_silver_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TIBETAN_SILVER_DUST = ITEMS.registerItem("ag_tibetan_silver_dust",
            Item::new, new Item.Properties());

    //Tin
    public static final DeferredItem<Item> BABBITT_DUST = ITEMS.registerItem("sn_babbitt_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BRITANNIUM_DUST = ITEMS.registerItem("sn_britannium_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PEWTER_DUST = ITEMS.registerItem("sn_pewter_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> QUEENS_METAL_DUST = ITEMS.registerItem("sn_queens_metal_dust",
            Item::new, new Item.Properties());

    //Titanium
    public static final DeferredItem<Item> SAL_FV_DUST = ITEMS.registerItem("ti_salfv_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BETA_C_DUST = ITEMS.registerItem("ti_betac_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> GUM_METAL_DUST = ITEMS.registerItem("ti_gum_metal_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_GOLD_DUST = ITEMS.registerItem("ti_titanium_gold_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_HYDRIDE_DUST = ITEMS.registerItem("ti_titanium_hydride_dust",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_NITRIDE_DUST = ITEMS.registerItem("ti_titanium_nitride_dust",
            Item::new, new Item.Properties());

    //Zirconium
    public static final DeferredItem<Item> ZIRCALOY_DUST = ITEMS.registerItem("zr_zircaloy_dust",
            Item::new, new Item.Properties());

    //Hoplology - Tools
    public static final DeferredItem<SwordItem> ALUMINIUM_SWORD = ITEMS.registerItem("aluminium_sword",
            (properties) -> new SwordItem(ModToolTiers.ALUMINIUM, 5, -2.4f, properties));
    public static final DeferredItem<PickaxeItem> ALUMINIUM_PICKAXE = ITEMS.registerItem("aluminium_pickaxe",
            (properties) -> new PickaxeItem(ModToolTiers.ALUMINIUM, 1.0F, -2.8f, properties));
    public static final DeferredItem<ShovelItem> ALUMINIUM_SHOVEL = ITEMS.registerItem("aluminium_shovel",
            (properties) -> new ShovelItem(ModToolTiers.ALUMINIUM, 1.5F, -3.0f, properties));
    public static final DeferredItem<AxeItem> ALUMINIUM_AXE = ITEMS.registerItem("aluminium_axe",
            (properties) -> new AxeItem(ModToolTiers.ALUMINIUM, 6.0F, -3.2f, properties));
    public static final DeferredItem<HoeItem> ALUMINIUM_HOE = ITEMS.registerItem("aluminium_hoe",
            (properties) -> new HoeItem(ModToolTiers.ALUMINIUM, 0F, -3.0f, properties));

    public static final DeferredItem<SwordItem> SILVER_SWORD = ITEMS.registerItem("silver_sword",
            (properties) -> new SwordItem(ModToolTiers.SILVER, 5, -2.4f, properties));
    public static final DeferredItem<PickaxeItem> SILVER_PICKAXE = ITEMS.registerItem("silver_pickaxe",
            (properties) -> new PickaxeItem(ModToolTiers.SILVER, 1.0F, -2.8f, properties));
    public static final DeferredItem<ShovelItem> SILVER_SHOVEL = ITEMS.registerItem("silver_shovel",
            (properties) -> new ShovelItem(ModToolTiers.SILVER, 1.5F, -3.0f, properties));
    public static final DeferredItem<AxeItem> SILVER_AXE = ITEMS.registerItem("silver_axe",
            (properties) -> new AxeItem(ModToolTiers.SILVER, 6.0F, -3.2f, properties));
    public static final DeferredItem<HoeItem> SILVER_HOE = ITEMS.registerItem("silver_hoe",
            (properties) -> new HoeItem(ModToolTiers.SILVER, 0F, -3.0f, properties));

    public static final DeferredItem<SwordItem> TECHNETIUM_SWORD = ITEMS.registerItem("technetium_sword",
            (properties) -> new SwordItem(ModToolTiers.TECHNETIUM, 5, -2.4f, properties));
    public static final DeferredItem<PickaxeItem> TECHNETIUM_PICKAXE = ITEMS.registerItem("technetium_pickaxe",
            (properties) -> new PickaxeItem(ModToolTiers.TECHNETIUM, 1.0F, -2.8f, properties));
    public static final DeferredItem<ShovelItem> TECHNETIUM_SHOVEL = ITEMS.registerItem("technetium_shovel",
            (properties) -> new ShovelItem(ModToolTiers.TECHNETIUM, 1.5F, -3.0f, properties));
    public static final DeferredItem<AxeItem> TECHNETIUM_AXE = ITEMS.registerItem("technetium_axe",
            (properties) -> new AxeItem(ModToolTiers.TECHNETIUM, 6.0F, -3.2f, properties));
    public static final DeferredItem<HoeItem> TECHNETIUM_HOE = ITEMS.registerItem("technetium_hoe",
            (properties) -> new HoeItem(ModToolTiers.TECHNETIUM, 0F, -3.0f, properties));

    public static final DeferredItem<SwordItem> TITANIUM_SWORD = ITEMS.registerItem("titanium_sword",
            (properties) -> new SwordItem(ModToolTiers.TITANIUM, 5, -2.4f, properties));
    public static final DeferredItem<PickaxeItem> TITANIUM_PICKAXE = ITEMS.registerItem("titanium_pickaxe",
            (properties) -> new PickaxeItem(ModToolTiers.TITANIUM, 1.0F, -2.8f, properties));
    public static final DeferredItem<ShovelItem> TITANIUM_SHOVEL = ITEMS.registerItem("titanium_shovel",
            (properties) -> new ShovelItem(ModToolTiers.TITANIUM, 1.5F, -3.0f, properties));
    public static final DeferredItem<AxeItem> TITANIUM_AXE = ITEMS.registerItem("titanium_axe",
            (properties) -> new AxeItem(ModToolTiers.TITANIUM, 6.0F, -3.2f, properties));
    public static final DeferredItem<HoeItem> TITANIUM_HOE = ITEMS.registerItem("titanium_hoe",
            (properties) -> new HoeItem(ModToolTiers.TITANIUM, 0F, -3.0f, properties));

    //Hoplology - Armor
    public static final DeferredItem<ArmorItem> ALUMINIUM_HELMET = ITEMS.registerItem("aluminium_helmet",
            (properties)-> new ArmorItem(ModArmorMaterials.ALUMINIUM_ARMOR_MATERIAL, ArmorType.HELMET, properties));
    public static final DeferredItem<ArmorItem> ALUMINIUM_CHESTPLATE = ITEMS.registerItem("aluminium_chestplate",
            (properties)-> new ArmorItem(ModArmorMaterials.ALUMINIUM_ARMOR_MATERIAL, ArmorType.CHESTPLATE, properties));
    public static final DeferredItem<ArmorItem> ALUMINIUM_LEGGINGS = ITEMS.registerItem("aluminium_leggings",
            (properties)-> new ArmorItem(ModArmorMaterials.ALUMINIUM_ARMOR_MATERIAL, ArmorType.LEGGINGS, properties));
    public static final DeferredItem<ArmorItem> ALUMINIUM_BOOTS = ITEMS.registerItem("aluminium_boots",
            (properties)-> new ArmorItem(ModArmorMaterials.ALUMINIUM_ARMOR_MATERIAL, ArmorType.BOOTS, properties));

    //Silver
    public static final DeferredItem<ArmorItem> SILVER_HELMET = ITEMS.registerItem("silver_helmet",
            (properties)-> new ArmorItem(ModArmorMaterials.SILVER_ARMOR_MATERIAL, ArmorType.HELMET, properties));
    public static final DeferredItem<ArmorItem> SILVER_CHESTPLATE = ITEMS.registerItem("silver_chestplate",
            (properties)-> new ArmorItem(ModArmorMaterials.SILVER_ARMOR_MATERIAL, ArmorType.CHESTPLATE, properties));
    public static final DeferredItem<ArmorItem> SILVER_LEGGINGS = ITEMS.registerItem("silver_leggings",
            (properties)-> new ArmorItem(ModArmorMaterials.SILVER_ARMOR_MATERIAL, ArmorType.LEGGINGS, properties));
    public static final DeferredItem<ArmorItem> SILVER_BOOTS = ITEMS.registerItem("silver_boots",
            (properties)-> new ArmorItem(ModArmorMaterials.SILVER_ARMOR_MATERIAL, ArmorType.BOOTS, properties));

    //Silver
    public static final DeferredItem<ArmorItem> TECHNETIUM_HELMET = ITEMS.registerItem("technetium_helmet",
            (properties)-> new ArmorItem(ModArmorMaterials.TECHNETIUM_ARMOR_MATERIAL, ArmorType.HELMET, properties));
    public static final DeferredItem<ArmorItem> TECHNETIUM_CHESTPLATE = ITEMS.registerItem("technetium_chestplate",
            (properties)-> new ArmorItem(ModArmorMaterials.TECHNETIUM_ARMOR_MATERIAL, ArmorType.CHESTPLATE, properties));
    public static final DeferredItem<ArmorItem> TECHNETIUM_LEGGINGS = ITEMS.registerItem("technetium_leggings",
            (properties)-> new ArmorItem(ModArmorMaterials.TECHNETIUM_ARMOR_MATERIAL, ArmorType.LEGGINGS, properties));
    public static final DeferredItem<ArmorItem> TECHNETIUM_BOOTS = ITEMS.registerItem("technetium_boots",
            (properties)-> new ArmorItem(ModArmorMaterials.TECHNETIUM_ARMOR_MATERIAL, ArmorType.BOOTS, properties));

    //Titanium
    public static final DeferredItem<ArmorItem> TITANIUM_HELMET = ITEMS.registerItem("titanium_helmet",
            (properties)-> new ArmorItem(ModArmorMaterials.TITANIUM_ARMOR_MATERIAL, ArmorType.HELMET, properties));
    public static final DeferredItem<ArmorItem> TITANIUM_CHESTPLATE = ITEMS.registerItem("titanium_chestplate",
            (properties)-> new ArmorItem(ModArmorMaterials.TITANIUM_ARMOR_MATERIAL, ArmorType.CHESTPLATE, properties));
    public static final DeferredItem<ArmorItem> TITANIUM_LEGGINGS = ITEMS.registerItem("titanium_leggings",
            (properties)-> new ArmorItem(ModArmorMaterials.TITANIUM_ARMOR_MATERIAL, ArmorType.LEGGINGS, properties));
    public static final DeferredItem<ArmorItem> TITANIUM_BOOTS = ITEMS.registerItem("titanium_boots",
            (properties)-> new ArmorItem(ModArmorMaterials.TITANIUM_ARMOR_MATERIAL, ArmorType.BOOTS, properties));

    //Horse Armour
    public static final DeferredItem<Item> ALUMINIUM_HORSE_ARMOR = ITEMS.registerItem("aluminium_horse_armor",
            (properties)-> new AnimalArmorItem(ModArmorMaterials.ALUMINIUM_ARMOR_MATERIAL, AnimalArmorItem.BodyType.EQUESTRIAN,
                    properties.stacksTo(1)));
    public static final DeferredItem<Item> SILVER_HORSE_ARMOR = ITEMS.registerItem("silver_horse_armor",
            (properties)-> new AnimalArmorItem(ModArmorMaterials.SILVER_ARMOR_MATERIAL, AnimalArmorItem.BodyType.EQUESTRIAN,
                    properties.stacksTo(1)));
    public static final DeferredItem<Item> TECHNETIUM_HORSE_ARMOR = ITEMS.registerItem("technetium_horse_armor",
            (properties)-> new AnimalArmorItem(ModArmorMaterials.TECHNETIUM_ARMOR_MATERIAL, AnimalArmorItem.BodyType.EQUESTRIAN,
                    properties.stacksTo(1)));
    public static final DeferredItem<Item> TITANIUM_HORSE_ARMOR = ITEMS.registerItem("titanium_horse_armor",
            (properties)-> new AnimalArmorItem(ModArmorMaterials.TITANIUM_ARMOR_MATERIAL, AnimalArmorItem.BodyType.EQUESTRIAN,
                    properties.stacksTo(1)));

    //Hoplology - Parts
    public static final DeferredItem<Item> ALUMINIUM_AXEHEAD = ITEMS.registerItem("aluminium_axehead",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALUMINIUM_BLADE = ITEMS.registerItem("aluminium_blade",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALUMINIUM_GUARD = ITEMS.registerItem("aluminium_guard",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALUMINIUM_HILT = ITEMS.registerItem("aluminium_hilt",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALUMINIUM_SHOVELHEAD = ITEMS.registerItem("aluminium_shovelhead",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALUMINIUM_POMMEL = ITEMS.registerItem("aluminium_pommel",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALUMINIUM_PICK = ITEMS.registerItem("aluminium_pick",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ALUMINIUM_PLATE = ITEMS.registerItem("aluminium_plate",
            Item::new, new Item.Properties());

    public static final DeferredItem<Item> SILVER_AXEHEAD = ITEMS.registerItem("silver_axehead",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_BLADE = ITEMS.registerItem("silver_blade",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_GUARD = ITEMS.registerItem("silver_guard",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_HILT = ITEMS.registerItem("silver_hilt",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_SHOVELHEAD = ITEMS.registerItem("silver_shovelhead",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_POMMEL = ITEMS.registerItem("silver_pommel",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_PICK = ITEMS.registerItem("silver_pick",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILVER_PLATE = ITEMS.registerItem("silver_plate",
            Item::new, new Item.Properties());

    public static final DeferredItem<Item> TECHNETIUM_AXEHEAD = ITEMS.registerItem("technetium_axehead",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TECHNETIUM_BLADE = ITEMS.registerItem("technetium_blade",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TECHNETIUM_GUARD = ITEMS.registerItem("technetium_guard",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TECHNETIUM_HILT = ITEMS.registerItem("technetium_hilt",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TECHNETIUM_SHOVELHEAD = ITEMS.registerItem("technetium_shovelhead",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TECHNETIUM_POMMEL = ITEMS.registerItem("technetium_pommel",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TECHNETIUM_PICK = ITEMS.registerItem("technetium_pick",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TECHNETIUM_PLATE = ITEMS.registerItem("technetium_plate",
            Item::new, new Item.Properties());

    public static final DeferredItem<Item> TITANIUM_AXEHEAD = ITEMS.registerItem("titanium_axehead",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_BLADE = ITEMS.registerItem("titanium_blade",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_GUARD = ITEMS.registerItem("titanium_guard",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_HILT = ITEMS.registerItem("titanium_hilt",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_SHOVELHEAD = ITEMS.registerItem("titanium_shovelhead",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_POMMEL = ITEMS.registerItem("titanium_pommel",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_PICK = ITEMS.registerItem("titanium_pick",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TITANIUM_PLATE = ITEMS.registerItem("titanium_plate",
            Item::new, new Item.Properties());

    public static final DeferredItem<Item> FABRIC_STRAP = ITEMS.registerItem("fabric_strap",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> FABRIC_GRIP = ITEMS.registerItem("fabric_grip",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> LEATHER_STRAP = ITEMS.registerItem("leather_strap",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> LEATHER_GRIP = ITEMS.registerItem("leather_grip",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> ARMOUR_PADDING = ITEMS.registerItem("armour_padding",
            Item::new, new Item.Properties());

    //Nature - Crops
    public static final DeferredItem<Item> BHUT_JOLOKIA_CHILLI = ITEMS.registerItem("chilli_bhut_jolokia",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> BIRDS_EYE_CHILLI = ITEMS.registerItem("chilli_birds_eye",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CAROLINA_REAPER_CHILLI = ITEMS.registerItem("chilli_carolina_reaper",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> CAYENNE_CHILLI = ITEMS.registerItem("chilli_cayenne",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> HABANERO_CHILLI = ITEMS.registerItem("chilli_habanero",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> JALAPENO_CHILLI = ITEMS.registerItem("chilli_jalapeno",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> NAGA_GHOST_CHILLI = ITEMS.registerItem("chilli_naga_ghost",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> PADRON_CHILLI = ITEMS.registerItem("chilli_padron",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> POBLANO_CHILLI = ITEMS.registerItem("chilli_poblano",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SCOTCH_BONNET_CHILLI = ITEMS.registerItem("chilli_scotch_bonnet",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> SILING_LABUYO_CHILLI = ITEMS.registerItem("chilli_siling_labuyo",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TABASCO_CHILLI = ITEMS.registerItem("chilli_tabasco",
            Item::new, new Item.Properties());
    public static final DeferredItem<Item> TRINIDAD_SCORPION_CHILLI = ITEMS.registerItem("chilli_trinidad_scorpion",
            Item::new, new Item.Properties());

    //Nature - Seeds
    public static final DeferredItem<Item> BHUT_JOLOKIA_CHILLI_SEEDS = ITEMS.registerItem("chilli_bhut_jolokia_seeds",
            (properties) -> new BlockItem(ModBlocks.BHUT_JOLOKIA_CHILLI_CROP.get(), properties));
    
    public static final DeferredItem<Item> BIRDS_EYE_CHILLI_SEEDS = ITEMS.registerItem("chilli_birds_eye_seeds",
            (properties) -> new BlockItem(ModBlocks.BIRDS_EYE_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> CAROLINA_REAPER_CHILLI_SEEDS = ITEMS.registerItem("chilli_carolina_reaper_seeds",
            (properties) -> new BlockItem(ModBlocks.CAROLINA_REAPER_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> CAYENNE_CHILLI_SEEDS = ITEMS.registerItem("chilli_cayenne_seeds",
            (properties) -> new BlockItem(ModBlocks.CAYENNE_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> HABANERO_CHILLI_SEEDS = ITEMS.registerItem("chilli_habanero_seeds",
            (properties) -> new BlockItem(ModBlocks.HABANERO_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> JALAPENO_CHILLI_SEEDS = ITEMS.registerItem("chilli_jalapeno_seeds",
            (properties) -> new BlockItem(ModBlocks.JALAPENO_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> NAGA_GHOST_CHILLI_SEEDS = ITEMS.registerItem("chilli_naga_ghost_seeds",
            (properties) -> new BlockItem(ModBlocks.NAGA_GHOST_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> PADRON_CHILLI_SEEDS = ITEMS.registerItem("chilli_padron_seeds",
            (properties) -> new BlockItem(ModBlocks.PADRON_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> POBLANO_CHILLI_SEEDS = ITEMS.registerItem("chilli_poblano_seeds",
            (properties) -> new BlockItem(ModBlocks.POBLANO_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> SCOTCH_BONNET_CHILLI_SEEDS = ITEMS.registerItem("chilli_scotch_bonnet_seeds",
            (properties) -> new BlockItem(ModBlocks.SCOTCH_BONNET_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> SILING_LABUYO_CHILLI_SEEDS = ITEMS.registerItem("chilli_siling_labuyo_seeds",
            (properties) -> new BlockItem(ModBlocks.SILING_LABUYO_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> TABASCO_CHILLI_SEEDS = ITEMS.registerItem("chilli_tabasco_seeds",
            (properties) -> new BlockItem(ModBlocks.TABASCO_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> TRINIDAD_SCORPION_CHILLI_SEEDS = ITEMS.registerItem("chilli_trinidad_scorpion_seeds",
            (properties) -> new BlockItem(ModBlocks.TRINIDAD_SCORPION_CHILLI_CROP.get(), properties));

    public static final DeferredItem<Item> GOOSEBERRY_BERRIES = ITEMS.registerItem("gooseberry_berry",
            (properties) -> new BlockItem(ModBlocks.GOOSEBERRY_BUSH.get(), properties.food(ModFoodProperties.GOOSEBERRY_BERRY)));


    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
