package net.megalogaminguk.megalosaio.datagen;

import net.megalogaminguk.megalosaio.block.ModBlocks;
import net.megalogaminguk.megalosaio.item.ModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
        super(provider, recipeOutput);
    }

    public static class Runner extends RecipeProvider.Runner{
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> provider) {
            super(packOutput, provider);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput){
            return new ModRecipeProvider(provider, recipeOutput);
        }

        @Override
        public String getName(){
            return "My Recipes";
        }
    }

    @Override
    protected void buildRecipes(){
        shaped(RecipeCategory.MISC, ModBlocks.BLACK_ASH_WALL.get(),4)
                .pattern(" B ")
                .pattern("BBB")
                .define('B', ModBlocks.BLACK_ASH_PLANKS.get())
                .unlockedBy("has_black_ash", has(ModBlocks.BLACK_ASH_PLANKS)).save(output);

        shaped(RecipeCategory.MISC, ModBlocks.EBONY_WALL.get(),4)
                .pattern(" B ")
                .pattern("BBB")
                .define('B', ModBlocks.EBONY_PLANKS.get())
                .unlockedBy("has_ebony", has(ModBlocks.EBONY_PLANKS)).save(output);

        shaped(RecipeCategory.MISC, ModBlocks.MAPLE_SYCAMORE_WALL.get(),4)
                .pattern(" B ")
                .pattern("BBB")
                .define('B', ModBlocks.MAPLE_SYCAMORE_PLANKS.get())
                .unlockedBy("has_maple_sycamore", has(ModBlocks.MAPLE_SYCAMORE_PLANKS)).save(output);

        shaped(RecipeCategory.MISC, ModBlocks.METALLURGIC_FURNACE.get())
                .pattern("tat")
                .pattern("pfp")
                .pattern("oao")
                .define('a', ModItems.ALUMINIUM_INGOT.get())
                .define('f', Blocks.FURNACE)
                .define('o', ModItems.OSMIUM_INGOT.get())
                .define('p', ModItems.PALLADIUM_INGOT.get())
                .define('t', ModItems.TITANIUM_INGOT.get())
                .unlockedBy("has_furnace", has(Blocks.FURNACE)).save(output);

        //Wool
        shapeless(RecipeCategory.MISC, ModBlocks.DARK_BLUE_WOOL_BLOCK.get(),1)
                        .requires(Blocks.WHITE_WOOL).requires(Items.BLACK_DYE).requires(Items.BLUE_DYE)
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL)).save(output);

        shapeless(RecipeCategory.MISC, ModBlocks.DARK_BROWN_WOOL_BLOCK.get(),1)
                .requires(Blocks.WHITE_WOOL).requires(Items.BLACK_DYE).requires(Items.BROWN_DYE)
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL)).save(output);

        shapeless(RecipeCategory.MISC, ModBlocks.DARK_GRAY_WOOL_BLOCK.get(),1)
                .requires(Blocks.WHITE_WOOL).requires(Items.BLACK_DYE).requires(Items.GRAY_DYE)
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL)).save(output);

        shapeless(RecipeCategory.MISC, ModBlocks.DARK_GREEN_WOOL_BLOCK.get(),1)
                .requires(Blocks.WHITE_WOOL).requires(Items.BLACK_DYE).requires(Items.GREEN_DYE)
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL)).save(output);

        shapeless(RecipeCategory.MISC, ModBlocks.DARK_RED_WOOL_BLOCK.get(),1)
                .requires(Blocks.WHITE_WOOL).requires(Items.BLACK_DYE).requires(Items.RED_DYE)
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL)).save(output);

        shapeless(RecipeCategory.MISC, ModBlocks.LIGHT_BROWN_WOOL_BLOCK.get(),1)
                .requires(Blocks.WHITE_WOOL).requires(Items.BROWN_DYE).requires(Items.WHITE_DYE)
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL)).save(output);

        shapeless(RecipeCategory.MISC, ModBlocks.LIGHT_GREEN_WOOL_BLOCK.get(),1)
                .requires(Blocks.WHITE_WOOL).requires(Items.WHITE_DYE).requires(Items.GREEN_DYE)
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL)).save(output);

        shapeless(RecipeCategory.MISC, ModBlocks.LIGHT_ORANGE_WOOL_BLOCK.get(),1)
                .requires(Blocks.WHITE_WOOL).requires(Items.ORANGE_DYE).requires(Items.WHITE_DYE)
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL)).save(output);

        shapeless(RecipeCategory.MISC, ModBlocks.LIGHT_PURPLE_WOOL_BLOCK.get(),1)
                .requires(Blocks.WHITE_WOOL).requires(Items.PURPLE_DYE).requires(Items.WHITE_DYE)
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL)).save(output);

        shapeless(RecipeCategory.MISC, ModBlocks.LIGHT_YELLOW_WOOL_BLOCK.get(),1)
                .requires(Blocks.WHITE_WOOL).requires(Items.YELLOW_DYE).requires(Items.WHITE_DYE)
                .unlockedBy("has_white_wool", has(Blocks.WHITE_WOOL)).save(output);

        //Black Ash
        stairBuilder(ModBlocks.BLACK_ASH_STAIRS.get(), Ingredient.of(ModBlocks.BLACK_ASH_PLANKS)).group("black_ash")
                .unlockedBy("has_black_ash", has(ModBlocks.BLACK_ASH_PLANKS)).save(output);

        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLACK_ASH_SLAB.get(), ModBlocks.BLACK_ASH_PLANKS.get());

        buttonBuilder(ModBlocks.BLACK_ASH_BUTTON.get(), Ingredient.of(ModBlocks.BLACK_ASH_PLANKS.get())).group("black_ash")
                .unlockedBy("has_black_ash", has(ModBlocks.BLACK_ASH_PLANKS.get())).save(output);

        pressurePlate(ModBlocks.BLACK_ASH_PRESSURE_PLATE.get(), ModBlocks.BLACK_ASH_PLANKS.get());

        fenceBuilder(ModBlocks.BLACK_ASH_FENCE.get(), Ingredient.of(ModBlocks.BLACK_ASH_PLANKS.get())).group("black_ash")
                .unlockedBy("has_black_ash", has(ModBlocks.BLACK_ASH_PLANKS.get())).save(output);

        fenceGateBuilder(ModBlocks.BLACK_ASH_FENCE_GATE.get(), Ingredient.of(ModBlocks.BLACK_ASH_PLANKS.get())).group("black_ash")
                .unlockedBy("has_black_ash", has(ModBlocks.BLACK_ASH_PLANKS.get())).save(output);

        doorBuilder(ModBlocks.BLACK_ASH_DOOR.get(), Ingredient.of(ModBlocks.BLACK_ASH_PLANKS.get())).group("black_ash")
                .unlockedBy("has_black_ash", has(ModBlocks.BLACK_ASH_PLANKS.get())).save(output);

        trapdoorBuilder(ModBlocks.BLACK_ASH_TRAPDOOR.get(), Ingredient.of(ModBlocks.BLACK_ASH_PLANKS.get())).group("black_ash")
                .unlockedBy("has_black_ash", has(ModBlocks.BLACK_ASH_PLANKS.get())).save(output);

        //Ebony
        stairBuilder(ModBlocks.EBONY_STAIRS.get(), Ingredient.of(ModBlocks.EBONY_PLANKS)).group("ebony")
                .unlockedBy("has_ebony", has(ModBlocks.EBONY_PLANKS)).save(output);

        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.EBONY_SLAB.get(), ModBlocks.EBONY_PLANKS.get());

        buttonBuilder(ModBlocks.EBONY_BUTTON.get(), Ingredient.of(ModBlocks.EBONY_PLANKS.get())).group("ebony")
                .unlockedBy("has_ebony", has(ModBlocks.EBONY_PLANKS.get())).save(output);

        pressurePlate(ModBlocks.EBONY_PRESSURE_PLATE.get(), ModBlocks.EBONY_PLANKS.get());

        fenceBuilder(ModBlocks.EBONY_FENCE.get(), Ingredient.of(ModBlocks.EBONY_PLANKS.get())).group("ebony")
                .unlockedBy("has_ebony", has(ModBlocks.EBONY_PLANKS.get())).save(output);

        fenceGateBuilder(ModBlocks.EBONY_FENCE_GATE.get(), Ingredient.of(ModBlocks.EBONY_PLANKS.get())).group("ebony")
                .unlockedBy("has_ebony", has(ModBlocks.EBONY_PLANKS.get())).save(output);

        doorBuilder(ModBlocks.EBONY_DOOR.get(), Ingredient.of(ModBlocks.EBONY_PLANKS.get())).group("ebony")
                .unlockedBy("has_ebony", has(ModBlocks.EBONY_PLANKS.get())).save(output);

        trapdoorBuilder(ModBlocks.EBONY_TRAPDOOR.get(), Ingredient.of(ModBlocks.EBONY_PLANKS.get())).group("ebony")
                .unlockedBy("has_ebony", has(ModBlocks.EBONY_PLANKS.get())).save(output);

        //Maple Sycamore
        stairBuilder(ModBlocks.MAPLE_SYCAMORE_STAIRS.get(), Ingredient.of(ModBlocks.MAPLE_SYCAMORE_PLANKS)).group("maple_sycamore")
                .unlockedBy("has_maple_sycamore", has(ModBlocks.MAPLE_SYCAMORE_PLANKS)).save(output);

        slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAPLE_SYCAMORE_SLAB.get(), ModBlocks.MAPLE_SYCAMORE_PLANKS.get());

        buttonBuilder(ModBlocks.MAPLE_SYCAMORE_BUTTON.get(), Ingredient.of(ModBlocks.MAPLE_SYCAMORE_PLANKS.get())).group("maple_sycamore")
                .unlockedBy("has_maple_sycamore", has(ModBlocks.MAPLE_SYCAMORE_PLANKS.get())).save(output);

        pressurePlate(ModBlocks.MAPLE_SYCAMORE_PRESSURE_PLATE.get(), ModBlocks.MAPLE_SYCAMORE_PLANKS.get());

        fenceBuilder(ModBlocks.MAPLE_SYCAMORE_FENCE.get(), Ingredient.of(ModBlocks.MAPLE_SYCAMORE_PLANKS.get())).group("maple_sycamore")
                .unlockedBy("has_maple_sycamore", has(ModBlocks.MAPLE_SYCAMORE_PLANKS.get())).save(output);

        fenceGateBuilder(ModBlocks.MAPLE_SYCAMORE_FENCE_GATE.get(), Ingredient.of(ModBlocks.MAPLE_SYCAMORE_PLANKS.get())).group("maple_sycamore")
                .unlockedBy("has_maple_sycamore", has(ModBlocks.MAPLE_SYCAMORE_PLANKS.get())).save(output);

        doorBuilder(ModBlocks.MAPLE_SYCAMORE_DOOR.get(), Ingredient.of(ModBlocks.MAPLE_SYCAMORE_PLANKS.get())).group("maple_sycamore")
                .unlockedBy("has_maple_sycamore", has(ModBlocks.MAPLE_SYCAMORE_PLANKS.get())).save(output);

        trapdoorBuilder(ModBlocks.MAPLE_SYCAMORE_TRAPDOOR.get(), Ingredient.of(ModBlocks.MAPLE_SYCAMORE_PLANKS.get())).group("maple_sycamore")
                .unlockedBy("has_maple_sycamore", has(ModBlocks.MAPLE_SYCAMORE_PLANKS.get())).save(output);

        //Items

    }
}
