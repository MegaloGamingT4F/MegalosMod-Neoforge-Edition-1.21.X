package net.megalogaminguk.megalosaio.block;

import net.megalogaminguk.megalosaio.MegalosAIO;
import net.megalogaminguk.megalosaio.block.custom.misc.ModFlammableRotatedPillarBlock;
import net.megalogaminguk.megalosaio.block.custom.nature.bush.GooseberryBushBlock;
import net.megalogaminguk.megalosaio.block.custom.nature.crop.chilli.*;
import net.megalogaminguk.megalosaio.block.custom.technology.MetallurgicFurnaceBlock;
import net.megalogaminguk.megalosaio.block.custom.technology.PedestalBlock;
import net.megalogaminguk.megalosaio.worldgen.tree.ModTreeGrowers;
import net.megalogaminguk.megalosaio.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(MegalosAIO.MOD_ID);

    //Metallurgy - Ores
    public static final DeferredBlock<Block> ALUMINIUM_ORE = registerBlock("aluminium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> ANTIMONY_ORE = registerBlock("antimony_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> ARSENIC_ORE = registerBlock("arsenic_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> BARIUM_ORE = registerBlock("barium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> BERYLLIUM_ORE = registerBlock("beryllium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> BISMUTH_ORE = registerBlock("bismuth_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> CADMIUM_ORE = registerBlock("cadmium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> CAESIUM_ORE = registerBlock("caesium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> CALCIUM_ORE = registerBlock("calcium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> CHROMIUM_ORE = registerBlock("chromium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> CINNABAR_ORE = registerBlock("cinnabar_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> COBALT_ORE = registerBlock("cobalt_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> GERMANIUM_ORE = registerBlock("germanium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> GALLIUM_ORE = registerBlock("gallium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> HAFNIUM_ORE = registerBlock("hafnium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> INDIUM_ORE = registerBlock("indium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> IRIDIUM_ORE = registerBlock("iridium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> LEAD_ORE = registerBlock("lead_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> LITHIUM_ORE = registerBlock("lithium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> MAGNESIUM_ORE = registerBlock("magnesium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> MANGANESE_ORE = registerBlock("manganese_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> MOLYBDENUM_ORE = registerBlock("molybdenum_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> NICKEL_ORE = registerBlock("nickel_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> NIOBIUM_ORE = registerBlock("niobium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> OSMIUM_ORE = registerBlock("osmium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> PALLADIUM_ORE = registerBlock("palladium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> PHOSPHORUS_ORE = registerBlock("phosphorus_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> PLATINUM_ORE = registerBlock("platinum_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> POTASSIUM_ORE = registerBlock("potassium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RHENIUM_ORE = registerBlock("rhenium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RHODIUM_ORE = registerBlock("rhodium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RUBIDIUM_ORE = registerBlock("rubidium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> RUTHENIUM_ORE = registerBlock("ruthenium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> SCANDIUM_ORE = registerBlock("scandium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> SELENIUM_ORE = registerBlock("selenium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> SILICON_ORE = registerBlock("silicon_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> SILVER_ORE = registerBlock("silver_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> SODIUM_ORE = registerBlock("sodium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> STRONTIUM_ORE = registerBlock("strontium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> TANTALUM_ORE = registerBlock("tantalum_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> TECHNETIUM_ORE = registerBlock("technetium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> TELLURIUM_ORE = registerBlock("tellurium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> THALLIUM_ORE = registerBlock("thallium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> TIN_ORE = registerBlock("tin_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> TITANIUM_ORE = registerBlock("titanium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> TUNGSTEN_ORE = registerBlock("tungsten_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> VANADIUM_ORE = registerBlock("vanadium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> YTTRIUM_ORE = registerBlock("yttrium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> ZINC_ORE = registerBlock("zinc_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> ZIRCONIUM_ORE = registerBlock("zirconium_ore",
            (properties) -> new DropExperienceBlock(UniformInt.of(2, 4),
                    properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));

    //Metallurgy - Blocks
    public static final DeferredBlock<Block> ALUMINIUM_BLOCK = registerBlock("aluminium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ANTIMONY_BLOCK = registerBlock("antimony_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ARSENIC_BLOCK = registerBlock("arsenic_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BARIUM_BLOCK = registerBlock("barium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BERYLLIUM_BLOCK = registerBlock("beryllium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BISMUTH_BLOCK = registerBlock("bismuth_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CADMIUM_BLOCK = registerBlock("cadmium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CAESIUM_BLOCK = registerBlock("caesium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CALCIUM_BLOCK = registerBlock("calcium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CHROMIUM_BLOCK = registerBlock("chromium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CINNABAR_BLOCK = registerBlock("cinnabar_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> COBALT_BLOCK = registerBlock("cobalt_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GERMANIUM_BLOCK = registerBlock("germanium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GALLIUM_BLOCK = registerBlock("gallium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> HAFNIUM_BLOCK = registerBlock("hafnium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> INDIUM_BLOCK = registerBlock("indium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> IRIDIUM_BLOCK = registerBlock("iridium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> LEAD_BLOCK = registerBlock("lead_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> LITHIUM_BLOCK = registerBlock("lithium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MAGNESIUM_BLOCK = registerBlock("magnesium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MANGANESE_BLOCK = registerBlock("manganese_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MOLYBDENUM_BLOCK = registerBlock("molybdenum_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NICKEL_BLOCK = registerBlock("nickel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NIOBIUM_BLOCK = registerBlock("niobium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> OSMIUM_BLOCK = registerBlock("osmium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PALLADIUM_BLOCK = registerBlock("palladium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PHOSPHORUS_BLOCK = registerBlock("phosphorus_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PLATINUM_BLOCK = registerBlock("platinum_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> POTASSIUM_BLOCK = registerBlock("potassium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RHENIUM_BLOCK = registerBlock("rhenium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RHODIUM_BLOCK = registerBlock("rhodium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RUBIDIUM_BLOCK = registerBlock("rubidium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RUTHENIUM_BLOCK = registerBlock("ruthenium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SCANDIUM_BLOCK = registerBlock("scandium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SELENIUM_BLOCK = registerBlock("selenium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SILICON_BLOCK = registerBlock("silicon_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SILVER_BLOCK = registerBlock("silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SODIUM_BLOCK = registerBlock("sodium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> STRONTIUM_BLOCK = registerBlock("strontium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TANTALUM_BLOCK = registerBlock("tantalum_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TECHNETIUM_BLOCK = registerBlock("technetium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TELLURIUM_BLOCK = registerBlock("tellurium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> THALLIUM_BLOCK = registerBlock("thallium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TIN_BLOCK = registerBlock("tin_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TITANIUM_BLOCK = registerBlock("titanium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TUNGSTEN_BLOCK = registerBlock("tungsten_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> VANADIUM_BLOCK = registerBlock("vanadium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> YTTRIUM_BLOCK = registerBlock("yttrium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ZINC_BLOCK = registerBlock("zinc_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ZIRCONIUM_BLOCK = registerBlock("zirconium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Metallurgy - Raw Blocks
    public static final DeferredBlock<Block> RAW_ALUMINIUM_BLOCK = registerBlock("raw_aluminium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_ANTIMONY_BLOCK = registerBlock("raw_antimony_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_ARSENIC_BLOCK = registerBlock("raw_arsenic_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_BARIUM_BLOCK = registerBlock("raw_barium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_BERYLLIUM_BLOCK = registerBlock("raw_beryllium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_BISMUTH_BLOCK = registerBlock("raw_bismuth_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_CADMIUM_BLOCK = registerBlock("raw_cadmium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_CAESIUM_BLOCK = registerBlock("raw_caesium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_CALCIUM_BLOCK = registerBlock("raw_calcium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_CHROMIUM_BLOCK = registerBlock("raw_chromium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_CINNABAR_BLOCK = registerBlock("raw_cinnabar_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_COBALT_BLOCK = registerBlock("raw_cobalt_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_GERMANIUM_BLOCK = registerBlock("raw_germanium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_GALLIUM_BLOCK = registerBlock("raw_gallium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_HAFNIUM_BLOCK = registerBlock("raw_hafnium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_INDIUM_BLOCK = registerBlock("raw_indium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_IRIDIUM_BLOCK = registerBlock("raw_iridium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_LEAD_BLOCK = registerBlock("raw_lead_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_LITHIUM_BLOCK = registerBlock("raw_lithium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_MAGNESIUM_BLOCK = registerBlock("raw_magnesium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_MANGANESE_BLOCK = registerBlock("raw_manganese_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_MOLYBDENUM_BLOCK = registerBlock("raw_molybdenum_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_NICKEL_BLOCK = registerBlock("raw_nickel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_NIOBIUM_BLOCK = registerBlock("raw_niobium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_OSMIUM_BLOCK = registerBlock("raw_osmium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_PALLADIUM_BLOCK = registerBlock("raw_palladium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_PHOSPHORUS_BLOCK = registerBlock("raw_phosphorus_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_PLATINUM_BLOCK = registerBlock("raw_platinum_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_POTASSIUM_BLOCK = registerBlock("raw_potassium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_RHENIUM_BLOCK = registerBlock("raw_rhenium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_RHODIUM_BLOCK = registerBlock("raw_rhodium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_RUBIDIUM_BLOCK = registerBlock("raw_rubidium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_RUTHENIUM_BLOCK = registerBlock("raw_ruthenium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_SCANDIUM_BLOCK = registerBlock("raw_scandium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_SELENIUM_BLOCK = registerBlock("raw_selenium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_SILICON_BLOCK = registerBlock("raw_silicon_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_SILVER_BLOCK = registerBlock("raw_silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_SODIUM_BLOCK = registerBlock("raw_sodium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_STRONTIUM_BLOCK = registerBlock("raw_strontium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_TANTALUM_BLOCK = registerBlock("raw_tantalum_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_TECHNETIUM_BLOCK = registerBlock("raw_technetium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_TELLURIUM_BLOCK = registerBlock("raw_tellurium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_THALLIUM_BLOCK = registerBlock("raw_thallium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_TIN_BLOCK = registerBlock("raw_tin_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_TITANIUM_BLOCK = registerBlock("raw_titanium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_TUNGSTEN_BLOCK = registerBlock("raw_tungsten_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_VANADIUM_BLOCK = registerBlock("raw_vanadium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_YTTRIUM_BLOCK = registerBlock("raw_yttrium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_ZINC_BLOCK = registerBlock("raw_zinc_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RAW_ZIRCONIUM_BLOCK = registerBlock("raw_zirconium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Alloys - Blocks
    public static final DeferredBlock<Block> AA_BLOCK = registerBlock("al_aa_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> AL_LI_BLOCK = registerBlock("al_alli_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ALNICO_BLOCK = registerBlock("al_alnico_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ALUMINIUM_SCANDIUM_BLOCK = registerBlock("al_aluminium_scandium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BIRMABRIGHT_BLOCK = registerBlock("al_birmabright_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DEVARDA_BLOCK = registerBlock("al_devarda_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DURALUMIN_BLOCK = registerBlock("al_duralumin_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> HIDUMINIUM_BLOCK = registerBlock("al_hiduminium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> HYDRONALIUM_BLOCK = registerBlock("al_hydronalium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ITALMA_BLOCK = registerBlock("al_italma_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MAGNALIUM_BLOCK = registerBlock("al_magnalium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MAGNOX_BLOCK = registerBlock("al_magnox_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NAMBE_BLOCK = registerBlock("al_nambe_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NITIAL_BLOCK = registerBlock("al_nitial_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SILUMIN_BLOCK = registerBlock("al_silumin_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> Y_ALLOY_BLOCK = registerBlock("al_yalloy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ZAMAK_BLOCK = registerBlock("al_zamak_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Beryllium
    public static final DeferredBlock<Block> LOCKALLOY_BLOCK = registerBlock("be_lockalloy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Bismuth
    public static final DeferredBlock<Block> BISMANOL_BLOCK = registerBlock("bi_bismanol_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CERROBEND_BLOCK = registerBlock("bi_cerrobend_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CERROSAFE_BLOCK = registerBlock("bi_cerrosafe_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FIELDS_METAL_BLOCK = registerBlock("bi_fields_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ROSE_METAL_BLOCK = registerBlock("bi_rose_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> WOODS_METAL_BLOCK = registerBlock("bi_woods_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Chromium
    public static final DeferredBlock<Block> CHROMIUM_HYDRIDE_BLOCK = registerBlock("cr_chromium_hydride_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CRNISZWTI_BLOCK = registerBlock("cr_crniszwti_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NICHROME_BLOCK = registerBlock("cr_nichrome_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Cobalt
    public static final DeferredBlock<Block> ELGILOY_BLOCK = registerBlock("co_elgiloy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MEGALLIUM_BLOCK = registerBlock("co_megallium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> STELLITE_BLOCK = registerBlock("co_stellite_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TALONITE_BLOCK = registerBlock("co_talonite_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ULTIMET_BLOCK = registerBlock("co_ultimet_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> VITALLIUM_BLOCK = registerBlock("co_vitallium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Copper
    public static final DeferredBlock<Block> ALUMINIUM_BRONZE_BLOCK = registerBlock("cu_aluminium_bronze_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ARSENICAL_BRONZE_BLOCK = registerBlock("cu_arsenical_bronze_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ARSENICAL_COPPER_BLOCK = registerBlock("cu_arsenical_copper_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BELL_METAL_BLOCK = registerBlock("cu_bell_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BERYLLIUM_COPPER_BLOCK = registerBlock("cu_beryllium_copper_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BILLON_BLOCK = registerBlock("cu_billon_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BRASS_BLOCK = registerBlock("cu_brass_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BRONZE_BLOCK = registerBlock("cu_bronze_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CALAMINE_BRASS_BLOCK = registerBlock("cu_calamine_brass_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CHINESE_SILVER_BLOCK = registerBlock("cu_chinese_silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CONSTANTAN_BLOCK = registerBlock("cu_constantan_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> COPPER_HYDRIDE_BLOCK = registerBlock("cu_copper_hydride_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> COPPER_TUNGSTEN_BLOCK = registerBlock("cu_copper_tungsten_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CORINTHIAN_BRONZE_BLOCK = registerBlock("cu_corinthian_bronze_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CUNIFE_BLOCK = registerBlock("cu_cunife_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CUAG_BLOCK = registerBlock("cu_cuag_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CYMBAL_ALLOY_BLOCK = registerBlock("cu_cymbal_alloy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DUTCH_METAL_BLOCK = registerBlock("cu_dutch_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FLORENTINE_BRONZE_BLOCK = registerBlock("cu_florentine_bronze_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GILDING_METAL_BLOCK = registerBlock("cu_gilding_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GLUCYDUR_BLOCK = registerBlock("cu_glucydur_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GUANIN_BLOCK = registerBlock("cu_guanin_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GUN_METAL_BLOCK = registerBlock("cu_gun_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> HEPATIZON_BLOCK = registerBlock("cu_hepatizon_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MANGANIN_BLOCK = registerBlock("cu_manganin_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MELCHIOR_BLOCK = registerBlock("cu_melchior_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MUNTZ_METAL_BLOCK = registerBlock("cu_muntz_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NICKEL_SILVER_BLOCK = registerBlock("cu_nickel_silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NORDIC_GOLD_BLOCK = registerBlock("cu_nordic_gold_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ORMOLU_BLOCK = registerBlock("cu_ormolu_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PHOSPHOR_BRONZE_BLOCK = registerBlock("cu_phosphor_bronze_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PINCHBECK_BLOCK = registerBlock("cu_pinchbeck_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PRINCES_METAL_BLOCK = registerBlock("cu_princes_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SHAKUDO_BLOCK = registerBlock("cu_shakudo_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SILICON_BRONZE_BLOCK = registerBlock("cu_silicon_bronze_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SPECULUM_METAL_BLOCK = registerBlock("cu_speculum_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TOMBAC_BLOCK = registerBlock("cu_tombac_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TUMBAGA_BLOCK = registerBlock("cu_tumbaga_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> WHITE_BRONZE_BLOCK = registerBlock("cu_white_bronze_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Gallium
    public static final DeferredBlock<Block> AL_GA_BLOCK = registerBlock("ga_alga_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GALFENOL_BLOCK = registerBlock("ga_galfenol_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GALINSTAN_BLOCK = registerBlock("ga_galinstan_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Gold
    public static final DeferredBlock<Block> COLORED_GOLD_BLOCK = registerBlock("au_colored_gold_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CROWN_GOLD_BLOCK = registerBlock("au_crown_gold_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ELECTRUM_BLOCK = registerBlock("au_electrum_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> RHODITE_BLOCK = registerBlock("au_rhodite_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ROSE_GOLD_BLOCK = registerBlock("au_rose_gold_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> WHITE_GOLD_BLOCK = registerBlock("au_white_gold_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Iron
    public static final DeferredBlock<Block> ANTHRACITE_IRON_BLOCK = registerBlock("fe_anthracite_iron_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BULAT_STEEL_BLOCK = registerBlock("fe_bulat_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CAST_IRON_BLOCK = registerBlock("fe_cast_iron_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CHROMOLY_BLOCK = registerBlock("fe_chromoly_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CRUCIBLE_STEEL_BLOCK = registerBlock("fe_crucible_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DAMASCUS_STEEL_BLOCK = registerBlock("fe_damascus_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DUCOL_BLOCK = registerBlock("fe_ducol_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ELINVAR_BLOCK = registerBlock("fe_elinvar_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FERNICO_BLOCK = registerBlock("fe_fernico_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FERROCHROMIUM_BLOCK = registerBlock("fe_ferrochromium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FERROMAGNESIUM_BLOCK = registerBlock("fe_ferromagnesium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FERROMANGANESE_BLOCK = registerBlock("fe_ferromanganese_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FERROMOLYBDENUM_BLOCK = registerBlock("fe_ferromolybdenum_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FERRONICKEL_BLOCK = registerBlock("fe_ferronickel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FERROPHOSPHORUS_BLOCK = registerBlock("fe_ferrophosphorus_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FERROSILICON_BLOCK = registerBlock("fe_ferrosilicon_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FERROTITANIUM_BLOCK = registerBlock("fe_ferrotitanium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> FERROVANADIUM_BLOCK = registerBlock("fe_ferrovanadium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> HIGHSPEED_STEEL_BLOCK = registerBlock("fe_highspeed_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> HSLA_STEEL_BLOCK = registerBlock("fe_hsla_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> INVAR_BLOCK = registerBlock("fe_invar_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> IRON_HYDRIDE_BLOCK = registerBlock("fe_iron_hydride_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> KANTHAL_BLOCK = registerBlock("fe_kanthal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> KOVAR_BLOCK = registerBlock("fe_kovar_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MARAGING_STEEL_BLOCK = registerBlock("fe_maraging_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MUSHET_STEEL_BLOCK = registerBlock("fe_mushet_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PIG_IRON_BLOCK = registerBlock("fe_pig_iron_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> REYNOLDS_FTO_BLOCK = registerBlock("fe_reynolds_fto_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SILICON_STEEL_BLOCK = registerBlock("fe_silicon_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SILVER_STEEL_BLOCK = registerBlock("fe_silver_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SPIEGELEISEN_BLOCK = registerBlock("fe_spiegeleisen_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SPRING_STEEL_BLOCK = registerBlock("fe_spring_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> STAINLESS_STEEL_BLOCK = registerBlock("fe_stainless_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> STABALLOY_BLOCK = registerBlock("fe_staballoy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> STEEL_BLOCK = registerBlock("fe_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TOOL_STEEL_BLOCK = registerBlock("fe_tool_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> WEATHERING_STEEL_BLOCK = registerBlock("fe_weathering_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> WOOTZ_STEEL_BLOCK = registerBlock("fe_wootz_steel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> WROUGHT_IRON_BLOCK = registerBlock("fe_wrought_iron_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Lead
    public static final DeferredBlock<Block> MOLYBDOCHALKOS_BLOCK = registerBlock("pb_molybdochalkos_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SOLDER_BLOCK = registerBlock("pb_solder_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TERNE_BLOCK = registerBlock("pb_terne_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TYPE_METAL_BLOCK = registerBlock("pb_type_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Magnesium
    public static final DeferredBlock<Block> ELEKTRON_BLOCK = registerBlock("mg_elektron_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TMGALZN_BLOCK = registerBlock("mg_tmgalzn_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Manganese
    public static final DeferredBlock<Block> MNFZ_BLOCK = registerBlock("mn_mnfz_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MNSZ_BLOCK = registerBlock("mn_mnsz_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Mercury (Cinnabar)
    public static final DeferredBlock<Block> ZINC_AMALGAM_BLOCK = registerBlock("hg_zinc_amalgam_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> ASHTADHATU_BLOCK = registerBlock("hg_ashtadhatu_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Nickel
    public static final DeferredBlock<Block> ALUMEL_BLOCK = registerBlock("ni_alumel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BRIGHTRAY_BLOCK = registerBlock("ni_brightray_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CHROMEL_BLOCK = registerBlock("ni_chromel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> COIN_SILVER_BLOCK = registerBlock("ni_coin_silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> COPPER_NICKEL_BLOCK = registerBlock("ni_copper_nickel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> CUPRONICKEL_BLOCK = registerBlock("ni_cupronickel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GERMAN_SILVER_BLOCK = registerBlock("ni_german_silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> HASTELLOY_BLOCK = registerBlock("ni_hastelloy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> HAUSLER_BLOCK = registerBlock("ni_hausler_alloy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> INCONEL_BLOCK = registerBlock("ni_inconel_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> INCONEL_SES_BLOCK = registerBlock("ni_inconel_ses_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MONEL_METAL_BLOCK = registerBlock("ni_monel_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> MU_METAL_BLOCK = registerBlock("ni_mu_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NICKEL_CARBON_BLOCK = registerBlock("ni_nickel_carbon_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NICKEL_HYDRIDE_BLOCK = registerBlock("ni_nickel_hydride_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NICROSIL_BLOCK = registerBlock("ni_nicrosil_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NIMONIC_BLOCK = registerBlock("ni_nimonic_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NISIL_BLOCK = registerBlock("ni_nisil_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NITINOL_BLOCK = registerBlock("ni_nitinol_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PERMALLOY_BLOCK = registerBlock("ni_permalloy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SUPERMALLOY_BLOCK = registerBlock("ni_supermalloy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Potassium
    public static final DeferredBlock<Block> KLI_BLOCK = registerBlock("k_kli_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> NAK_BLOCK = registerBlock("k_nak_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Rhodium
    public static final DeferredBlock<Block> PSEUDO_PALLADIUM_BLOCK = registerBlock("rh_pseudo_palladium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Scandium
    public static final DeferredBlock<Block> SCANDIUM_HYDRIDE_BLOCK = registerBlock("sc_scandium_hydride_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Silver
    public static final DeferredBlock<Block> ARGENTIUM_STERLING_SILVER_BLOCK = registerBlock("ag_argentium_sterling_silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BRITANNIA_SILVER_BLOCK = registerBlock("ag_britannia_silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DORE_BLOCK = registerBlock("ag_dore_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> DYMALLOY_BLOCK = registerBlock("ag_dymalloy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GOLOID_BLOCK = registerBlock("ag_goloid_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PLATINUM_SILVER_BLOCK = registerBlock("ag_platinum_silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SHIBUICHI_BLOCK = registerBlock("ag_shibuichi_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> STERLING_SILVER_BLOCK = registerBlock("ag_sterling_silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TIBETAN_SILVER_BLOCK = registerBlock("ag_tibetan_silver_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Tin
    public static final DeferredBlock<Block> BABBITT_BLOCK = registerBlock("sn_babbitt_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> BRITANNIUM_BLOCK = registerBlock("sn_britannium_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> PEWTER_BLOCK = registerBlock("sn_pewter_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> QUEENS_METAL_BLOCK = registerBlock("sn_queens_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Titanium
    public static final DeferredBlock<Block> BETA_C_BLOCK = registerBlock("ti_betac_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> GUM_METAL_BLOCK = registerBlock("ti_gum_metal_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> SAL_FV_BLOCK = registerBlock("ti_salfv_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TITANIUM_GOLD_BLOCK = registerBlock("ti_titanium_gold_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TITANIUM_HYDRIDE_BLOCK = registerBlock("ti_titanium_hydride_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));
    public static final DeferredBlock<Block> TITANIUM_NITRIDE_BLOCK = registerBlock("ti_titanium_nitride_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Zirconium
    public static final DeferredBlock<Block> ZIRCALOY_BLOCK = registerBlock("zr_zircaloy_block",
            (properties) -> new Block(properties.strength(4f).requiresCorrectToolForDrops().sound(SoundType.METAL)));

    //Wool Variants
    public static final DeferredBlock<Block> LIGHT_GREEN_WOOL_BLOCK = registerBlock("light_green_wool",
            (properties) -> new Block(properties.strength(0.8f).requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> DARK_GREEN_WOOL_BLOCK = registerBlock("dark_green_wool",
            (properties) -> new Block(properties.strength(0.8f).requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> LIGHT_BROWN_WOOL_BLOCK = registerBlock("light_brown_wool",
            (properties) -> new Block(properties.strength(0.8f).requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> DARK_BROWN_WOOL_BLOCK = registerBlock("dark_brown_wool",
            (properties) -> new Block(properties.strength(0.8f).requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> DARK_RED_WOOL_BLOCK = registerBlock("dark_red_wool",
            (properties) -> new Block(properties.strength(0.8f).requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> DARK_BLUE_WOOL_BLOCK = registerBlock("dark_blue_wool",
            (properties) -> new Block(properties.strength(0.8f).requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> LIGHT_YELLOW_WOOL_BLOCK = registerBlock("light_yellow_wool",
            (properties) -> new Block(properties.strength(0.8f).requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> LIGHT_ORANGE_WOOL_BLOCK = registerBlock("light_orange_wool",
            (properties) -> new Block(properties.strength(0.8f).requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> DARK_GRAY_WOOL_BLOCK = registerBlock("dark_gray_wool",
            (properties) -> new Block(properties.strength(0.8f).requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> LIGHT_PURPLE_WOOL_BLOCK = registerBlock("light_purple_wool",
            (properties) -> new Block(properties.strength(0.8f).requiresCorrectToolForDrops().sound(SoundType.WOOL)));

    //Nature - Trees - Log
    public static final DeferredBlock<Block> BLACK_ASH_LOG = registerBlock("black_ash_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));
    public static final DeferredBlock<Block> MAPLE_SYCAMORE_LOG = registerBlock("maple_sycamore_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));
    public static final DeferredBlock<Block> EBONY_LOG = registerBlock("ebony_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    //Nature - Trees - Wood
    public static final DeferredBlock<Block> BLACK_ASH_WOOD = registerBlock("black_ash_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));
    public static final DeferredBlock<Block> MAPLE_SYCAMORE_WOOD = registerBlock("maple_sycamore_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));
    public static final DeferredBlock<Block> EBONY_WOOD = registerBlock("ebony_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    //Nature - Trees - Stripped Log
    public static final DeferredBlock<Block> STRIPPED_BLACK_ASH_LOG = registerBlock("stripped_black_ash_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));
    public static final DeferredBlock<Block> STRIPPED_MAPLE_SYCAMORE_LOG = registerBlock("stripped_maple_sycamore_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));
    public static final DeferredBlock<Block> STRIPPED_EBONY_LOG = registerBlock("stripped_ebony_log",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    //Nature - Trees - Stripped Wood
    public static final DeferredBlock<Block> STRIPPED_BLACK_ASH_WOOD = registerBlock("stripped_black_ash_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));
    public static final DeferredBlock<Block> STRIPPED_MAPLE_SYCAMORE_WOOD = registerBlock("stripped_maple_sycamore_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));
    public static final DeferredBlock<Block> STRIPPED_EBONY_WOOD = registerBlock("stripped_ebony_wood",
            (properties) -> new ModFlammableRotatedPillarBlock(properties.instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.CHERRY_WOOD).ignitedByLava()));

    //Nature - Trees - Planks
    public static final DeferredBlock<Block> BLACK_ASH_PLANKS = registerBlock("black_ash_planks",
            (properties) -> new Block(properties) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });

    public static final DeferredBlock<Block> MAPLE_SYCAMORE_PLANKS = registerBlock("maple_sycamore_planks",
            (properties) -> new Block(properties) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });

    public static final DeferredBlock<Block> EBONY_PLANKS = registerBlock("ebony_planks",
            (properties) -> new Block(properties) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 20;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 5;
                }
            });

    //Nature - Trees - Leaves
    public static final DeferredBlock<Block> BLACK_ASH_LEAVES = registerBlock("black_ash_leaves",
            (properties) -> new LeavesBlock(properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.CHERRY_LEAVES)
                    .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).ignitedByLava().pushReaction(PushReaction.DESTROY))  {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;
                }
            });

    public static final DeferredBlock<Block> MAPLE_SYCAMORE_LEAVES = registerBlock("maple_sycamore_leaves",
            (properties) -> new LeavesBlock(properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.CHERRY_LEAVES)
                    .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).ignitedByLava().pushReaction(PushReaction.DESTROY))  {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;
                }
            });

    public static final DeferredBlock<Block> EBONY_LEAVES = registerBlock("ebony_leaves",
            (properties) -> new LeavesBlock(properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.CHERRY_LEAVES)
                    .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).ignitedByLava().pushReaction(PushReaction.DESTROY)) {
                @Override
                public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return true;
                }

                @Override
                public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 60;
                }

                @Override
                public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
                    return 30;
                }
            });

    //Nature - Trees - Black Ash Sapling
    public static final DeferredBlock<Block> BLACK_ASH_SAPLING = registerBlock("black_ash_sapling",
            (properties) -> new SaplingBlock(ModTreeGrowers.BLACK_ASH,
                    properties.mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak()
                            .sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    //Nature - Trees - Maple Sycamore Sapling
    public static final DeferredBlock<Block> MAPLE_SYCAMORE_SAPLING = registerBlock("maple_sycamore_sapling",
            (properties) -> new SaplingBlock(ModTreeGrowers.MAPLE_SYCAMORE,
                    properties.mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak()
                            .sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    //Nature - Trees - Ebony Sapling
    public static final DeferredBlock<Block> EBONY_SAPLING = registerBlock("ebony_sapling",
            (properties) -> new SaplingBlock(ModTreeGrowers.EBONY,
                    properties.mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak()
                            .sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));

    //Nature - Doors, Stairs and Pressable items
    //Stairs
    public static final DeferredBlock<StairBlock> BLACK_ASH_STAIRS = registerBlock("black_ash_stairs",
            (properties) -> new StairBlock(ModBlocks.BLACK_ASH_PLANKS.get().defaultBlockState(),
                    properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<StairBlock> MAPLE_SYCAMORE_STAIRS = registerBlock("maple_sycamore_stairs",
            (properties) -> new StairBlock(ModBlocks.MAPLE_SYCAMORE_PLANKS.get().defaultBlockState(),
                    properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<StairBlock> EBONY_STAIRS = registerBlock("ebony_stairs",
            (properties) -> new StairBlock(ModBlocks.EBONY_PLANKS.get().defaultBlockState(),
                    properties.strength(2f).requiresCorrectToolForDrops()));

    //Slab
    public static final DeferredBlock<SlabBlock> BLACK_ASH_SLAB = registerBlock("black_ash_slab",
            (properties) -> new SlabBlock(properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<SlabBlock> MAPLE_SYCAMORE_SLAB = registerBlock("maple_sycamore_slab",
            (properties) -> new SlabBlock(properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<SlabBlock> EBONY_SLAB = registerBlock("ebony_slab",
            (properties) -> new SlabBlock(properties.strength(2f).requiresCorrectToolForDrops()));

    //Pressure Plate
    public static final DeferredBlock<PressurePlateBlock> BLACK_ASH_PRESSURE_PLATE = registerBlock("black_ash_pressure_plate",
            (properties) -> new PressurePlateBlock(BlockSetType.OAK, properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<PressurePlateBlock> MAPLE_SYCAMORE_PRESSURE_PLATE = registerBlock("maple_sycamore_pressure_plate",
            (properties) -> new PressurePlateBlock(BlockSetType.OAK, properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<PressurePlateBlock> EBONY_PRESSURE_PLATE = registerBlock("ebony_pressure_plate",
            (properties) -> new PressurePlateBlock(BlockSetType.OAK, properties.strength(2f).requiresCorrectToolForDrops()));

    //Buttons
    public static final DeferredBlock<ButtonBlock> BLACK_ASH_BUTTON = registerBlock("black_ash_button",
            (properties) -> new ButtonBlock(BlockSetType.OAK, 20,properties.strength(2f).requiresCorrectToolForDrops().noCollission()));
    public static final DeferredBlock<ButtonBlock> MAPLE_SYCAMORE_BUTTON = registerBlock("maple_sycamore_button",
            (properties) -> new ButtonBlock(BlockSetType.OAK, 20,properties.strength(2f).requiresCorrectToolForDrops().noCollission()));
    public static final DeferredBlock<ButtonBlock> EBONY_BUTTON = registerBlock("ebony_button",
            (properties) -> new ButtonBlock(BlockSetType.OAK, 20,properties.strength(2f).requiresCorrectToolForDrops().noCollission()));

    //Fence
    public static final DeferredBlock<FenceBlock> BLACK_ASH_FENCE = registerBlock("black_ash_fence",
                (properties) -> new FenceBlock(properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FenceBlock> MAPLE_SYCAMORE_FENCE = registerBlock("maple_sycamore_fence",
            (properties) -> new FenceBlock(properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FenceBlock> EBONY_FENCE = registerBlock("ebony_fence",
            (properties) -> new FenceBlock(properties.strength(2f).requiresCorrectToolForDrops()));

    //Fence Gate
    public static final DeferredBlock<FenceGateBlock> BLACK_ASH_FENCE_GATE = registerBlock("black_ash_fence_gate",
            (properties) -> new FenceGateBlock(WoodType.OAK,properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FenceGateBlock> MAPLE_SYCAMORE_FENCE_GATE = registerBlock("maple_sycamore_fence_gate",
            (properties) -> new FenceGateBlock(WoodType.OAK,properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FenceGateBlock> EBONY_FENCE_GATE = registerBlock("ebony_fence_gate",
            (properties) -> new FenceGateBlock(WoodType.OAK,properties.strength(2f).requiresCorrectToolForDrops()));

    //Wall
    public static final DeferredBlock<WallBlock> BLACK_ASH_WALL = registerBlock("black_ash_wall",
            (properties) -> new WallBlock(properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<WallBlock> MAPLE_SYCAMORE_WALL = registerBlock("maple_sycamore_wall",
            (properties) -> new WallBlock(properties.strength(2f).requiresCorrectToolForDrops()));
    public static final DeferredBlock<WallBlock> EBONY_WALL = registerBlock("ebony_wall",
            (properties) -> new WallBlock(properties.strength(2f).requiresCorrectToolForDrops()));

    //Door
    public static final DeferredBlock<DoorBlock> BLACK_ASH_DOOR = registerBlock("black_ash_door",
            (properties) -> new DoorBlock(BlockSetType.OAK, properties.strength(2f).requiresCorrectToolForDrops().noOcclusion()));
    public static final DeferredBlock<DoorBlock> MAPLE_SYCAMORE_DOOR = registerBlock("maple_sycamore_door",
            (properties) -> new DoorBlock(BlockSetType.OAK, properties.strength(2f).requiresCorrectToolForDrops().noOcclusion()));
    public static final DeferredBlock<DoorBlock> EBONY_DOOR = registerBlock("ebony_door",
            (properties) -> new DoorBlock(BlockSetType.OAK, properties.strength(2f).requiresCorrectToolForDrops().noOcclusion()));

    //Trapdoor
    public static final DeferredBlock<TrapDoorBlock> BLACK_ASH_TRAPDOOR = registerBlock("black_ash_trapdoor",
            (properties) -> new TrapDoorBlock(BlockSetType.OAK, properties.strength(2f).requiresCorrectToolForDrops().noOcclusion()));
    public static final DeferredBlock<TrapDoorBlock> MAPLE_SYCAMORE_TRAPDOOR = registerBlock("maple_sycamore_trapdoor",
            (properties) -> new TrapDoorBlock(BlockSetType.OAK, properties.strength(2f).requiresCorrectToolForDrops().noOcclusion()));
    public static final DeferredBlock<TrapDoorBlock> EBONY_TRAPDOOR = registerBlock("ebony_trapdoor",
            (properties) -> new TrapDoorBlock(BlockSetType.OAK, properties.strength(2f).requiresCorrectToolForDrops().noOcclusion()));

    //Nature - Crop Blocks
    public static final DeferredBlock<Block> BHUT_JOLOKIA_CHILLI_CROP = BLOCKS.registerBlock("chilli_bhut_jolokia_crop",
            (properties) -> new BhutJolokiaChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> BIRDS_EYE_CHILLI_CROP = BLOCKS.registerBlock("chilli_birds_eye_crop",
            (properties) -> new BirdsEyeChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> CAROLINA_REAPER_CHILLI_CROP = BLOCKS.registerBlock("chilli_carolina_reaper_crop",
            (properties) -> new CarolinaReaperChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> CAYENNE_CHILLI_CROP = BLOCKS.registerBlock("chilli_cayenne_crop",
            (properties) -> new CayenneChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> HABANERO_CHILLI_CROP = BLOCKS.registerBlock("chilli_habanero_crop",
            (properties) -> new HabaneroChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> JALAPENO_CHILLI_CROP = BLOCKS.registerBlock("chilli_jalapeno_crop",
            (properties) -> new JalapenoChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> NAGA_GHOST_CHILLI_CROP = BLOCKS.registerBlock("chilli_naga_ghost_crop",
            (properties) -> new NagaGhostChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> PADRON_CHILLI_CROP = BLOCKS.registerBlock("chilli_padron_crop",
            (properties) -> new PadronChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> POBLANO_CHILLI_CROP = BLOCKS.registerBlock("chilli_poblano_crop",
            (properties) -> new PoblanoChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> SCOTCH_BONNET_CHILLI_CROP = BLOCKS.registerBlock("chilli_scotch_bonnet_crop",
            (properties) -> new ScotchBonnetChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> SILING_LABUYO_CHILLI_CROP = BLOCKS.registerBlock("chilli_siling_labuyo_crop",
            (properties) -> new SilingLabuyoChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> TABASCO_CHILLI_CROP = BLOCKS.registerBlock("chilli_tabasco_crop",
            (properties) -> new TabascoChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> TRINIDAD_SCORPION_CHILLI_CROP = BLOCKS.registerBlock("chilli_trinidad_scorpion_crop",
            (properties) -> new TrinidadScorpionChilliCropBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    //Bush
    public static final DeferredBlock<Block> GOOSEBERRY_BUSH = BLOCKS.registerBlock("gooseberry_bush",
            (properties) -> new GooseberryBushBlock(properties.mapColor(MapColor.PLANT).strength(0.2F)
                    .randomTicks().sound(SoundType.CROP).noOcclusion().pushReaction(PushReaction.DESTROY)));

    //Technology
    public static final DeferredBlock<Block> PEDESTAL = registerBlock("pedestal",
            (properties) -> new PedestalBlock(properties.noOcclusion()));

    public static final DeferredBlock<Block> METALLURGIC_FURNACE = registerBlock("metallurgic_furnace", MetallurgicFurnaceBlock::new);

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function){
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void  registerBlockItem(String name, DeferredBlock<T> block){
        ModItems.ITEMS.registerItem(name, (properties) -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
