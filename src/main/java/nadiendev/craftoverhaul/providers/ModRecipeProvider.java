package nadiendev.craftoverhaul.providers;

import net.minecraft.util.Util;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import nadiendev.craftoverhaul.CraftOverhaulMod;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.neoforged.neoforge.common.conditions.ICondition;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    private final HolderGetter<Item> items;

    protected ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
        this.items = registries.lookupOrThrow(Registries.ITEM);
    }

    @Override
    protected void buildRecipes() {
        // ==========================================
        // RECETAS SHAPELESS
        // ==========================================

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, Items.BLAZE_POWDER, 8)
            .requires(Items.ENDER_EYE)
            .unlockedBy("has_ender_eye", has(Items.ENDER_EYE))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "blaze_powder_from_eye_of_ender")));

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, Items.BLAZE_POWDER, 16)
            .requires(Items.BLAZE_ROD)
            .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "blaze_powder_from_blaze_rod")));

         // ==========================================
        // RECETAS DE HORNO
       // ==========================================
 
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(Items.ROTTEN_FLESH), RecipeCategory.MISC, CookingBookCategory.MISC, Items.LEATHER, 1.0f, 200)
            .unlockedBy("has_rotten_flesh", has(Items.ROTTEN_FLESH))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "leather_from_rotten_flesh_smelting")));
 
         // ==========================================
        // RECETAS DE ALTO HORNO
       // ==========================================
        SimpleCookingRecipeBuilder.blasting(Ingredient.of(Items.ROTTEN_FLESH), RecipeCategory.MISC, CookingBookCategory.MISC, Items.LEATHER, 1.0f, 100)
            .unlockedBy("has_rotten_flesh", has(Items.ROTTEN_FLESH))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "leather_from_rotten_flesh_blasting")));
 

           // ==========================================
          // RECETAS DEL AHUMADOR
         // ==========================================
        // -- SMOKING (ahumador) --
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(Items.ROTTEN_FLESH), RecipeCategory.MISC, Items.LEATHER, 1.0f, 100)
            .unlockedBy("has_rotten_flesh", has(Items.ROTTEN_FLESH))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "leather_from_rotten_flesh_smoking")));
 
           // ==========================================
          // RECETAS DE LA HOGUERA
         // ==========================================
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(Items.ROTTEN_FLESH), RecipeCategory.MISC, Items.LEATHER, 1.0f, 600)
            .unlockedBy("has_rotten_flesh", has(Items.ROTTEN_FLESH))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "leather_from_rotten_flesh_campfire")));
 
        // ==========================================
        // RECETAS SHAPED
        // ==========================================

        ShapedRecipeBuilder.shaped(items, RecipeCategory.TOOLS, Items.ELYTRA, 1)
            .pattern("aba").pattern("cdc").pattern("cec")
            .define('a', Items.DIAMOND).define('b', Items.STRING)
            .define('c', Items.PHANTOM_MEMBRANE).define('d', Items.NETHER_STAR)
            .define('e', Items.DIAMOND_BLOCK)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "elytra_from_diamonds_phantom_membrane_and_nether_star")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.REDSTONE, Items.SPAWNER, 1)
            .pattern("aba").pattern("bcb").pattern("aba")
            .define('a', Items.IRON_CHAIN).define('b', Items.NETHER_STAR)
            .define('c', Items.NETHERITE_BLOCK)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "mob_spawner_from_nether_star_and_chain")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, Items.BED.pick(DyeColor.LIME), 1)
            .pattern("aaa").pattern("bbb")
            .define('a', Items.CARPET.pick(DyeColor.LIME)).define('b', ItemTags.PLANKS)
            .unlockedBy("has_carpet", has(Items.CARPET.pick(DyeColor.LIME)))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "carpet_bed")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, Items.CHEST, 8)
            .pattern("aaa").pattern("a a").pattern("aaa")
            .define('a', ItemTags.LOGS)
            .unlockedBy("has_logs", has(ItemTags.LOGS))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "chest_from_logs")));

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.BUILDING_BLOCKS, Items.BRICK, 4)
            .requires(Items.BRICKS)
            .unlockedBy("has_bricks", has(Items.BRICKS))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "bricks_from_brick_block")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SADDLE, 1)
            .pattern("aaa").pattern("aba").pattern("b b")
            .define('a', Items.LEATHER).define('b', Items.IRON_INGOT)
            .unlockedBy("has_leather", has(Items.LEATHER))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "saddle_from_leather_and_iron")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.NETHERITE_BLOCK, 4)
            .pattern("aaa").pattern("abb").pattern("bb ")
            .define('a', Items.GOLD_BLOCK).define('b', Items.NETHERITE_SCRAP)
            .unlockedBy("has_netherite_scrap", has(Items.NETHERITE_SCRAP))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "netherite_block_recipeuwu")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, 4)
            .pattern("aba").pattern("aca").pattern("aaa")
            .define('a', Items.NETHER_BRICK).define('b', Items.ENDER_EYE)
            .define('c', Items.DIAMOND)
            .unlockedBy("has_diamond", has(Items.DIAMOND))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "smithing_netherite_upgrade")));

        // ==========================================
        // ARMADURA DE COTA DE MALLA SHAPED
        // ==========================================

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, Items.CHAINMAIL_HELMET, 1)
            .pattern("aaa").pattern("a a")
            .define('a', Items.IRON_CHAIN)
            .unlockedBy("has_chain", has(Items.IRON_CHAIN))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "chainmail_helmet")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, Items.CHAINMAIL_CHESTPLATE, 1)
            .pattern("a a").pattern("aaa").pattern("aaa")
            .define('a', Items.IRON_CHAIN)
            .unlockedBy("has_chain", has(Items.IRON_CHAIN))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "chainmail_chestplate")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, Items.CHAINMAIL_LEGGINGS, 1)
            .pattern("aaa").pattern("a a").pattern("a a")
            .define('a', Items.IRON_CHAIN)
            .unlockedBy("has_chain", has(Items.IRON_CHAIN))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "chainmail_leggings")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, Items.CHAINMAIL_BOOTS, 1)
            .pattern("a a").pattern("a a")
            .define('a', Items.IRON_CHAIN)
            .unlockedBy("has_chain", has(Items.IRON_CHAIN))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "chainmail_boots")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.FOOD, Items.ENCHANTED_GOLDEN_APPLE, 1)
            .pattern("aaa").pattern("aba").pattern("aaa")
            .define('a', Items.GOLD_BLOCK).define('b', Items.APPLE)
            .unlockedBy("has_gold_block", has(Items.GOLD_BLOCK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "enchanted_golden_apple_from_gold_blocks")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, Items.LODESTONE, 1)
            .pattern("aaa").pattern("aba").pattern("aaa")
            .define('a', Items.CHISELED_STONE_BRICKS).define('b', Items.COPPER_INGOT)
            .unlockedBy("has_copper", has(Items.COPPER_INGOT))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "magnetite_balanced")));

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, Items.CLAY_BALL, 4)
            .requires(Items.CLAY)
            .unlockedBy("has_clay", has(Items.CLAY))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "clay_from_clay_block")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.BUILDING_BLOCKS, Items.END_PORTAL_FRAME, 1)
            .pattern("aaa").pattern("bcb").pattern("bbb")
            .define('a', Items.NETHERITE_INGOT).define('b', Items.DIAMOND_BLOCK)
            .define('c', Items.ENDER_EYE)
            .unlockedBy("has_netherite", has(Items.NETHERITE_INGOT))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "end_portal_frame_from_netherite")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.DECORATIONS, Items.COBWEB, 1)
            .pattern("aaa").pattern("aaa").pattern("aaa")
            .define('a', Items.STRING)
            .unlockedBy("has_string", has(Items.STRING))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "cobweb_from_string")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.STICK, 16)
            .pattern("a  ").pattern("a  ").pattern("   ")
            .define('a', ItemTags.LOGS)
            .unlockedBy("has_logs", has(ItemTags.LOGS))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "stick_from_logs")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.STRING, 16)
            .pattern("   ").pattern(" a ").pattern("   ")
            .define('a', ItemTags.WOOL)
            .unlockedBy("has_wool", has(ItemTags.WOOL))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "string_from_wool")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.STRING, 9)
            .pattern("   ").pattern(" a ").pattern("   ")
            .define('a', Items.COBWEB)
            .unlockedBy("has_cobweb", has(Items.COBWEB))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "string_from_cobweb_shaped")));

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, Items.COCOA_BEANS, 3)
            .requires(Items.INK_SAC).requires(Items.DYE.pick(DyeColor.RED)).requires(Items.DYE.pick(DyeColor.YELLOW))
            .unlockedBy("has_dye", has(Items.DYE.pick(DyeColor.RED)))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "cocoa_beans_from_dyes")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.REDSTONE, Items.HEAVY_CORE, 1)
            .pattern("aaa").pattern("aba").pattern("aaa")
            .define('a', Items.OBSIDIAN).define('b', Items.NETHERITE_SCRAP)
            .unlockedBy("has_netherite_scrap", has(Items.NETHERITE_SCRAP))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "heavy_core")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.BELL, 1)
            .pattern("ccc").pattern("bab").pattern("b b")
            .define('a', Items.GOLD_BLOCK).define('b', Items.STONE)
            .define('c', ItemTags.LOGS)
            .unlockedBy("has_gold_block", has(Items.GOLD_BLOCK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "bell_recipe")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.BUILDING_BLOCKS, Items.CRYING_OBSIDIAN, 1)
            .pattern(" o ").pattern("oao").pattern(" o ")
            .define('a', Items.OBSIDIAN).define('o', Items.WATER_BUCKET)
            .unlockedBy("has_water_bucket", has(Items.WATER_BUCKET))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "crying_obsidian_recipe")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.TOTEM_OF_UNDYING, 1)
            .pattern("aba").pattern("bcb").pattern(" b ")
            .define('a', Items.EMERALD).define('b', Items.GOLD_INGOT)
            .define('c', Items.GOLD_BLOCK)
            .unlockedBy("has_emerald", has(Items.EMERALD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "totem_of_undying_recipe")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.NAME_TAG, 4)
            .pattern("   ").pattern(" a ").pattern("b  ")
            .define('a', TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "nuggets")))
            .define('b', Items.PAPER)
            .unlockedBy("has_paper", has(Items.PAPER))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "name_tag")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.TRIAL_KEY, 2)
            .pattern("aaa").pattern("bcb").pattern("bbb")
            .define('a', Items.POLISHED_TUFF).define('b', Items.COPPER_BLOCK.weathering().unaffected())
            .define('c', Items.TOTEM_OF_UNDYING)
            .unlockedBy("has_totem_of_undying", has(Items.TOTEM_OF_UNDYING))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "trial_key")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.OMINOUS_TRIAL_KEY, 2)
            .pattern("aaa").pattern("bcb").pattern("bbb")
            .define('a', Items.POLISHED_TUFF).define('b', Items.COPPER_BLOCK.weathering().oxidized())
            .define('c', Items.TOTEM_OF_UNDYING)
            .unlockedBy("has_totem_of_undying", has(Items.TOTEM_OF_UNDYING))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "ominous_trial_key")));

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.NETHER_STAR, 1)
            .pattern("aaa").pattern("bbb").pattern(" b ")
            .define('a', Items.WITHER_SKELETON_SKULL).define('b', Items.SOUL_SAND)
            .unlockedBy("has_wither_skeleton_skull", has(Items.WITHER_SKELETON_SKULL))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "nether_star_recipe_uwu")));

        // experience_bottle
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.EXPERIENCE_BOTTLE, 1)
            .pattern("abc")
            .define('a', Items.GLASS_BOTTLE)
            .define('b', Items.GLOWSTONE_DUST)
            .define('c', Items.LAPIS_LAZULI)
            .unlockedBy("has_glass_bottle", has(Items.GLASS_BOTTLE))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "experience_bottle_shaped")));

        // gilded_blackstone
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.GILDED_BLACKSTONE, 1)
            .pattern("ggg")
            .pattern("gbg")
            .pattern("ggg")
            .define('g', Items.GOLD_NUGGET)
            .define('b', Items.BLACKSTONE)
            .unlockedBy("has_gold_nugget", has(Items.GOLD_NUGGET))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "gilded_blackstone_shaped")));

        // calcite
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.CALCITE, 1)
            .pattern("ab")
            .define('a', Items.DIORITE)
            .define('b', Items.AMETHYST_SHARD)
            .unlockedBy("has_diorite", has(Items.DIORITE))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "calcite_shaped")));

        // ---- Bloques de champinon ----

        // red_mushroom_block
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.RED_MUSHROOM_BLOCK, 1)
            .pattern("aa")
            .pattern("aa")
            .define('a', Items.RED_MUSHROOM)
            .unlockedBy("has_red_mushroom", has(Items.RED_MUSHROOM))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "red_mushroom_block_shaped")));

        // brown_mushroom_block
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.BROWN_MUSHROOM_BLOCK, 1)
            .pattern("aa")
            .pattern("aa")
            .define('a', Items.BROWN_MUSHROOM)
            .unlockedBy("has_brown_mushroom", has(Items.BROWN_MUSHROOM))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "brown_mushroom_block_shaped")));

        // mushroom_stem
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSHROOM_STEM, 1)
            .pattern("rm")
            .pattern("mr")
            .define('r', Items.RED_MUSHROOM)
            .define('m', Items.BROWN_MUSHROOM)
            .unlockedBy("has_red_mushroom", has(Items.RED_MUSHROOM))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "mushroom_stem_shaped")));

        // sculk_vein
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SCULK_VEIN, 8)
            .pattern("dea")
            .define('d', Ingredient.of(Items.DEEPSLATE, Items.COBBLED_DEEPSLATE))
            .define('e', Items.ECHO_SHARD)
            .define('a', Items.AMETHYST_SHARD)
            .unlockedBy("has_deepslate", has(Items.DEEPSLATE))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "sculk_vein_shaped")));

        // sculk_sensor
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SCULK_SENSOR, 1)
            .pattern("a a")
            .pattern(" e ")
            .pattern("ddd")
            .define('d', Ingredient.of(Items.DEEPSLATE, Items.COBBLED_DEEPSLATE))
            .define('e', Items.ECHO_SHARD)
            .define('a', Items.AMETHYST_SHARD)
            .unlockedBy("has_deepslate", has(Items.DEEPSLATE))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "sculk_sensor_shaped")));

        // sculk_shrieker
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SCULK_SHRIEKER, 1)
            .pattern("e e")
            .pattern(" a ")
            .pattern("ddd")
            .define('d', Ingredient.of(Items.DEEPSLATE, Items.COBBLED_DEEPSLATE))
            .define('e', Items.ECHO_SHARD)
            .define('a', Items.AMETHYST_SHARD)
            .unlockedBy("has_deepslate", has(Items.DEEPSLATE))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "sculk_shrieker_shaped")));

        // sculk_catalyst
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SCULK_CATALYST, 1)
            .pattern(" e ")
            .pattern("aea")
            .pattern("ddd")
            .define('d', Ingredient.of(Items.DEEPSLATE, Items.COBBLED_DEEPSLATE))
            .define('e', Items.ECHO_SHARD)
            .define('a', Items.AMETHYST_SHARD)
            .unlockedBy("has_deepslate", has(Items.DEEPSLATE))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "sculk_catalyst_shaped")));

        // echo_shard_from_sculk
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.ECHO_SHARD, 9)
            .pattern("s")
            .define('s', Items.SCULK)
            .unlockedBy("has_sculk", has(Items.SCULK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "echo_shard_from_sculk_shaped")));

        // ---- Esponja ----

        // sponge
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SPONGE, 1)
            .pattern("wpw")
            .pattern("pbp")
            .pattern("wpw")
            .define('w', Items.WOOL.pick(DyeColor.YELLOW))
            .define('p', Items.PRISMARINE_SHARD)
            .define('b', Items.BONE_MEAL)
            .unlockedBy("has_yellow_wool", has(Items.WOOL.pick(DyeColor.YELLOW)))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "sponge_shaped")));

        // nautilus_shell_heart
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.NAUTILUS_SHELL, 1)
            .pattern("sbs")
            .pattern("bhb")
            .pattern("sbs")
            .define('s', Items.TURTLE_SCUTE)
            .define('b', Items.BONE_MEAL)
            .define('h', Items.HEART_OF_THE_SEA)
            .unlockedBy("has_turtle_scute", has(Items.TURTLE_SCUTE))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "nautilus_shell_heart_shaped")));

        // nautilus_shell_prismarine
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.NAUTILUS_SHELL, 1)
            .pattern("sbs")
            .pattern("bhb")
            .pattern("sbs")
            .define('s', Items.TURTLE_SCUTE)
            .define('b', Items.BONE_MEAL)
            .define('h', Items.PRISMARINE)
            .unlockedBy("has_turtle_scute", has(Items.TURTLE_SCUTE))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "nautilus_shell_prismarine_shaped")));

        // ghast_tear
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.GHAST_TEAR, 1)
            .pattern("igi")
            .pattern("gfg")
            .pattern("igi")
            .define('i', Items.IRON_INGOT)
            .define('g', Items.GUNPOWDER)
            .define('f', Items.FIRE_CHARGE)
            .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "ghast_tear_shaped")));

        // grass_block
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.GRASS_BLOCK, 1)
            .pattern("ab")
            .define('a', Items.DIRT)
            .define('b', Items.WHEAT_SEEDS)
            .unlockedBy("has_dirt", has(Items.DIRT))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "grass_block_shaped")));

        // mycelium
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MYCELIUM, 1)
            .pattern("ab")
            .define('a', Items.DIRT)
            .define('b', Ingredient.of(Items.RED_MUSHROOM, Items.BROWN_MUSHROOM))
            .unlockedBy("has_dirt", has(Items.DIRT))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "mycelium_shaped")));

        // podzol
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.PODZOL, 1)
            .pattern("ab")
            .define('a', Items.DIRT)
            .define('b', Items.SPRUCE_LEAVES)
            .unlockedBy("has_dirt", has(Items.DIRT))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "podzol_shaped")));

        // sea_pickle
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SEA_PICKLE, 1)
            .pattern("ktk")
            .define('k', Items.KELP)
            .define('t', Items.TORCH)
            .unlockedBy("has_kelp", has(Items.KELP))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "sea_pickle_shaped")));

        // lily_pad
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.LILY_PAD, 1)
            .pattern("aa")
            .pattern("aa")
            .define('a', ItemTags.LEAVES)
            .unlockedBy("has_leaves", has(ItemTags.LEAVES))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "lily_pad_shaped")));

        // dragon_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.DRAGON_EGG, 1)
            .pattern("ooo")
            .pattern("ono")
            .pattern("odo")
            .define('o', Items.OBSIDIAN)
            .define('n', Items.NETHER_STAR)
            .define('d', Items.DRAGON_BREATH)
            .unlockedBy("has_obsidian", has(Items.OBSIDIAN))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "dragon_egg_shaped")));

        // flint_from_gravel
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.FLINT, 1)
            .pattern("ggg")
            .define('g', Items.GRAVEL)
            .unlockedBy("has_gravel", has(Items.GRAVEL))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "flint_from_gravel_shaped")));

        // sniffer_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SNIFFER_EGG, 1)
            .pattern("msm")
            .pattern("ses")
            .pattern("msm")
            .define('m', Items.MOSS_BLOCK)
            .define('s', Ingredient.of(Items.SUSPICIOUS_SAND, Items.SAND))
            .define('e', Items.EGG)
            .unlockedBy("has_moss_block", has(Items.MOSS_BLOCK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "sniffer_egg_shaped")));

        // torchflower_seeds
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.TORCHFLOWER_SEEDS, 1)
            .pattern("ab")
            .define('a', Items.WHEAT_SEEDS)
            .define('b', Items.BLAZE_POWDER)
            .unlockedBy("has_wheat_seeds", has(Items.WHEAT_SEEDS))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "torchflower_seeds_shaped")));

        // pitcher_pod
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.PITCHER_POD, 1)
            .pattern("abc")
            .define('a', Items.WHEAT_SEEDS)
            .define('b', Items.DYE.pick(DyeColor.CYAN))
            .define('c', Items.BONE_MEAL)
            .unlockedBy("has_wheat_seeds", has(Items.WHEAT_SEEDS))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "pitcher_pod_shaped")));

        // chorus_flower
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.CHORUS_FLOWER, 1)
            .pattern(" e ")
            .pattern("ece")
            .pattern(" e ")
            .define('e', Items.END_STONE)
            .define('c', Items.CHORUS_FRUIT)
            .unlockedBy("has_end_stone", has(Items.END_STONE))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "chorus_flower_shaped")));

        // dragon_head
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.DRAGON_HEAD, 1)
            .pattern("oao")
            .pattern("asa")
            .pattern("oao")
            .define('o', Items.OBSIDIAN)
            .define('a', Items.DRAGON_BREATH)
            .define('s', Items.WITHER_SKELETON_SKULL)
            .unlockedBy("has_obsidian", has(Items.OBSIDIAN))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "dragon_head_shaped")));

        // suspicious_sand_desert_pyramid
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, new ItemStackTemplate(Items.SUSPICIOUS_SAND, DataComponentPatch.builder()
                .set(DataComponents.BLOCK_ENTITY_DATA, TypedEntityData.of(BlockEntityTypes.BRUSHABLE_BLOCK,
                    Util.make(new CompoundTag(), nbt -> nbt.putString("LootTable", "minecraft:archaeology/desert_pyramid"))))
                .build()))
            .pattern("ab")
            .define('a', Items.SAND)
            .define('b', Items.CHISELED_SANDSTONE)
            .unlockedBy("has_sand", has(Items.SAND))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "suspicious_sand_desert_pyramid_shaped")));

        // suspicious_sand_desert_well
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, new ItemStackTemplate(Items.SUSPICIOUS_SAND, DataComponentPatch.builder()
                .set(DataComponents.BLOCK_ENTITY_DATA, TypedEntityData.of(BlockEntityTypes.BRUSHABLE_BLOCK,
                    Util.make(new CompoundTag(), nbt -> nbt.putString("LootTable", "minecraft:archaeology/desert_well"))))
                .build()))
            .pattern("ab")
            .define('a', Items.SAND)
            .define('b', Items.CACTUS)
            .unlockedBy("has_sand", has(Items.SAND))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "suspicious_sand_desert_well_shaped")));

        // suspicious_sand_ocean_ruin_warm
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, new ItemStackTemplate(Items.SUSPICIOUS_SAND, DataComponentPatch.builder()
                .set(DataComponents.BLOCK_ENTITY_DATA, TypedEntityData.of(BlockEntityTypes.BRUSHABLE_BLOCK,
                    Util.make(new CompoundTag(), nbt -> nbt.putString("LootTable", "minecraft:archaeology/ocean_ruin_warm"))))
                .build()))
            .pattern("ab")
            .define('a', Items.SAND)
            .define('b', Items.SEA_PICKLE)
            .unlockedBy("has_sand", has(Items.SAND))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "suspicious_sand_ocean_ruin_warm_shaped")));

        // suspicious_gravel_ocean_ruin_cold
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, new ItemStackTemplate(Items.SUSPICIOUS_GRAVEL, DataComponentPatch.builder()
                .set(DataComponents.BLOCK_ENTITY_DATA, TypedEntityData.of(BlockEntityTypes.BRUSHABLE_BLOCK,
                    Util.make(new CompoundTag(), nbt -> nbt.putString("LootTable", "minecraft:archaeology/ocean_ruin_cold"))))
                .build()))
            .pattern("ab")
            .define('a', Items.GRAVEL)
            .define('b', Items.KELP)
            .unlockedBy("has_gravel", has(Items.GRAVEL))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "suspicious_gravel_ocean_ruin_cold_shaped")));

        // suspicious_gravel_trail_ruins_common
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, new ItemStackTemplate(Items.SUSPICIOUS_GRAVEL, DataComponentPatch.builder()
                .set(DataComponents.BLOCK_ENTITY_DATA, TypedEntityData.of(BlockEntityTypes.BRUSHABLE_BLOCK,
                    Util.make(new CompoundTag(), nbt -> nbt.putString("LootTable", "minecraft:archaeology/trail_ruins_common"))))
                .build()))
            .pattern("ab")
            .define('a', Items.GRAVEL)
            .define('b', Items.TERRACOTTA)
            .unlockedBy("has_gravel", has(Items.GRAVEL))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "suspicious_gravel_trail_ruins_common_shaped")));

        // suspicious_gravel_trail_ruins_rare
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, new ItemStackTemplate(Items.SUSPICIOUS_GRAVEL, DataComponentPatch.builder()
                .set(DataComponents.BLOCK_ENTITY_DATA, TypedEntityData.of(BlockEntityTypes.BRUSHABLE_BLOCK,
                    Util.make(new CompoundTag(), nbt -> nbt.putString("LootTable", "minecraft:archaeology/trail_ruins_rare"))))
                .build()))
            .pattern("ab")
            .define('a', Items.GRAVEL)
            .define('b', Items.EMERALD)
            .unlockedBy("has_gravel", has(Items.GRAVEL))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "suspicious_gravel_trail_ruins_rare_shaped")));

        // angler_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.ANGLER_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.FISHING_ROD)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "angler_pottery_sherd_shaped")));

        // archer_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.ARCHER_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.BOW)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "archer_pottery_sherd_shaped")));

        // arms_up_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.ARMS_UP_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.ARMOR_STAND)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "arms_up_pottery_sherd_shaped")));

        // blade_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.BLADE_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.IRON_SWORD)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "blade_pottery_sherd_shaped")));

        // brewer_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.BREWER_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.GLASS_BOTTLE)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "brewer_pottery_sherd_shaped")));

        // burn_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.BURN_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.FIRE_CHARGE)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "burn_pottery_sherd_shaped")));

        // danger_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.DANGER_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.TNT)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "danger_pottery_sherd_shaped")));

        // explorer_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.EXPLORER_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.MAP)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "explorer_pottery_sherd_shaped")));

        // friend_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.FRIEND_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.EMERALD)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "friend_pottery_sherd_shaped")));

        // heart_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.HEART_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.POPPY)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "heart_pottery_sherd_shaped")));

        // heartbreak_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.HEARTBREAK_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.DEAD_BUSH)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "heartbreak_pottery_sherd_shaped")));

        // howl_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.HOWL_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.BONE)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "howl_pottery_sherd_shaped")));

        // miner_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MINER_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.IRON_PICKAXE)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "miner_pottery_sherd_shaped")));

        // mourner_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MOURNER_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.LILY_OF_THE_VALLEY)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "mourner_pottery_sherd_shaped")));

        // plenty_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.PLENTY_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.CHEST)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "plenty_pottery_sherd_shaped")));

        // prize_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.PRIZE_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.DIAMOND)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "prize_pottery_sherd_shaped")));

        // sheaf_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SHEAF_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.WHEAT)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "sheaf_pottery_sherd_shaped")));

        // shelter_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SHELTER_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.OAK_SAPLING)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "shelter_pottery_sherd_shaped")));

        // skull_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SKULL_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.BONE_BLOCK)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "skull_pottery_sherd_shaped")));

        // snort_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SNORT_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.MOSS_BLOCK)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "snort_pottery_sherd_shaped")));

        // flow_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.FLOW_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.BREEZE_ROD)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "flow_pottery_sherd_shaped")));

        // guster_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.GUSTER_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.WIND_CHARGE)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "guster_pottery_sherd_shaped")));

        // scrape_pottery_sherd
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SCRAPE_POTTERY_SHERD, 1)
            .pattern("l")
            .pattern("t")
            .define('l', Items.BRICK)
            .define('t', Items.IRON_AXE)
            .unlockedBy("has_brick", has(Items.BRICK))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "scrape_pottery_sherd_shaped")));

        // ---- Huevos generadores: estrella del Nether + 4 huevos + 4 drops del mob ----

        // zombie_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.ZOMBIE_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.ROTTEN_FLESH)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "zombie_spawn_egg_shaped")));

        // drowned_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.DROWNED_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.COPPER_INGOT)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "drowned_spawn_egg_shaped")));

        // skeleton_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SKELETON_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.BONE)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "skeleton_spawn_egg_shaped")));

        // wither_skeleton_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.WITHER_SKELETON_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.WITHER_SKELETON_SKULL)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "wither_skeleton_spawn_egg_shaped")));

        // creeper_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.CREEPER_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.GUNPOWDER)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "creeper_spawn_egg_shaped")));

        // spider_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SPIDER_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.SPIDER_EYE)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "spider_spawn_egg_shaped")));

        // enderman_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.ENDERMAN_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.ENDER_PEARL)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "enderman_spawn_egg_shaped")));

        // blaze_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.BLAZE_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.BLAZE_ROD)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "blaze_spawn_egg_shaped")));

        // ghast_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.GHAST_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.GHAST_TEAR)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "ghast_spawn_egg_shaped")));

        // slime_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SLIME_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.SLIME_BALL)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "slime_spawn_egg_shaped")));

        // magma_cube_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MAGMA_CUBE_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.MAGMA_CREAM)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "magma_cube_spawn_egg_shaped")));

        // zombified_piglin_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.ZOMBIFIED_PIGLIN_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.GOLD_NUGGET)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "zombified_piglin_spawn_egg_shaped")));

        // piglin_brute_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.PIGLIN_BRUTE_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.GOLDEN_AXE)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "piglin_brute_spawn_egg_shaped")));

        // witch_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.WITCH_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.REDSTONE)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "witch_spawn_egg_shaped")));

        // vindicator_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.VINDICATOR_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.IRON_AXE)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "vindicator_spawn_egg_shaped")));

        // pillager_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.PILLAGER_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.CROSSBOW)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "pillager_spawn_egg_shaped")));

        // evoker_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.EVOKER_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.TOTEM_OF_UNDYING)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "evoker_spawn_egg_shaped")));

        // ravager_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.RAVAGER_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.SADDLE)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "ravager_spawn_egg_shaped")));

        // phantom_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.PHANTOM_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.PHANTOM_MEMBRANE)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "phantom_spawn_egg_shaped")));

        // shulker_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SHULKER_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.SHULKER_SHELL)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "shulker_spawn_egg_shaped")));

        // guardian_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.GUARDIAN_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.PRISMARINE_SHARD)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "guardian_spawn_egg_shaped")));

        // elder_guardian_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.ELDER_GUARDIAN_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.WET_SPONGE)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "elder_guardian_spawn_egg_shaped")));

        // warden_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.WARDEN_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.SCULK_CATALYST)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "warden_spawn_egg_shaped")));

        // wither_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.WITHER_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.NETHER_STAR)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "wither_spawn_egg_shaped")));

        // ender_dragon_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.ENDER_DRAGON_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.DRAGON_BREATH)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "ender_dragon_spawn_egg_shaped")));

        // cow_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.COW_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.BEEF)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "cow_spawn_egg_shaped")));

        // mooshroom_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MOOSHROOM_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.RED_MUSHROOM)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "mooshroom_spawn_egg_shaped")));

        // pig_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.PIG_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.PORKCHOP)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "pig_spawn_egg_shaped")));

        // sheep_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SHEEP_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', ItemTags.WOOL)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "sheep_spawn_egg_shaped")));

        // chicken_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.CHICKEN_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.FEATHER)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "chicken_spawn_egg_shaped")));

        // rabbit_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.RABBIT_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.RABBIT_FOOT)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "rabbit_spawn_egg_shaped")));

        // squid_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SQUID_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.INK_SAC)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "squid_spawn_egg_shaped")));

        // glow_squid_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.GLOW_SQUID_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.GLOW_INK_SAC)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "glow_squid_spawn_egg_shaped")));

        // cod_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.COD_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.COD)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "cod_spawn_egg_shaped")));

        // salmon_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SALMON_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.SALMON)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "salmon_spawn_egg_shaped")));

        // pufferfish_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.PUFFERFISH_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.PUFFERFISH)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "pufferfish_spawn_egg_shaped")));

        // tropical_fish_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.TROPICAL_FISH_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.TROPICAL_FISH)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "tropical_fish_spawn_egg_shaped")));

        // turtle_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.TURTLE_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.SEAGRASS)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "turtle_spawn_egg_shaped")));

        // bee_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.BEE_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.HONEYCOMB)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "bee_spawn_egg_shaped")));

        // panda_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.PANDA_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.BAMBOO)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "panda_spawn_egg_shaped")));

        // goat_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.GOAT_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.GOAT_HORN)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "goat_spawn_egg_shaped")));

        // sniffer_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SNIFFER_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.TORCHFLOWER_SEEDS)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "sniffer_spawn_egg_shaped")));

        // iron_golem_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.IRON_GOLEM_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.IRON_INGOT)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "iron_golem_spawn_egg_shaped")));

        // snow_golem_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.SNOW_GOLEM_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.SNOWBALL)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "snow_golem_spawn_egg_shaped")));

        // breeze_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.BREEZE_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.BREEZE_ROD)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "breeze_spawn_egg_shaped")));

        // armadillo_spawn_egg
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.ARMADILLO_SPAWN_EGG, 1)
            .pattern("hdh")
            .pattern("dnd")
            .pattern("hdh")
            .define('n', Items.NETHER_STAR)
            .define('h', Items.EGG)
            .define('d', Items.ARMADILLO_SCUTE)
            .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "armadillo_spawn_egg_shaped")));

        // ---- Discos de musica: diamantes arriba, eco al centro, tintes a los lados, obsidiana abajo ----

        // music_disc_13
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_13, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.YELLOW))
            .define('b', Items.DYE.pick(DyeColor.YELLOW))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_13_shaped")));

        // music_disc_cat
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_CAT, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.GREEN))
            .define('b', Items.DYE.pick(DyeColor.GREEN))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_cat_shaped")));

        // music_disc_blocks
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_BLOCKS, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.ORANGE))
            .define('b', Items.DYE.pick(DyeColor.ORANGE))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_blocks_shaped")));

        // music_disc_chirp
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_CHIRP, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.RED))
            .define('b', Items.DYE.pick(DyeColor.RED))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_chirp_shaped")));

        // music_disc_far
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_FAR, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.LIME))
            .define('b', Items.DYE.pick(DyeColor.LIME))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_far_shaped")));

        // music_disc_mall
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_MALL, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.PURPLE))
            .define('b', Items.DYE.pick(DyeColor.PURPLE))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_mall_shaped")));

        // music_disc_mellohi
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_MELLOHI, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.MAGENTA))
            .define('b', Items.DYE.pick(DyeColor.MAGENTA))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_mellohi_shaped")));

        // music_disc_stal
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_STAL, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.BLACK))
            .define('b', Items.DYE.pick(DyeColor.BLACK))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_stal_shaped")));

        // music_disc_strad
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_STRAD, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.WHITE))
            .define('b', Items.DYE.pick(DyeColor.WHITE))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_strad_shaped")));

        // music_disc_ward
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_WARD, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.CYAN))
            .define('b', Items.DYE.pick(DyeColor.CYAN))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_ward_shaped")));

        // music_disc_11
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_11, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.GRAY))
            .define('b', Items.DYE.pick(DyeColor.GRAY))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_11_shaped")));

        // music_disc_wait
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_WAIT, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.LIGHT_BLUE))
            .define('b', Items.DYE.pick(DyeColor.LIGHT_BLUE))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_wait_shaped")));

        // music_disc_pigstep
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_PIGSTEP, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.PINK))
            .define('b', Items.DYE.pick(DyeColor.PINK))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_pigstep_shaped")));

        // music_disc_otherside
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_OTHERSIDE, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.BLUE))
            .define('b', Items.DYE.pick(DyeColor.BLUE))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_otherside_shaped")));

        // music_disc_relic
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_RELIC, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.BROWN))
            .define('b', Items.DYE.pick(DyeColor.BROWN))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_relic_shaped")));

        // music_disc_creator
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_CREATOR, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.LIGHT_GRAY))
            .define('b', Items.DYE.pick(DyeColor.LIGHT_GRAY))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_creator_shaped")));

        // music_disc_creator_music_box
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_CREATOR_MUSIC_BOX, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.LIGHT_GRAY))
            .define('b', Items.DYE.pick(DyeColor.ORANGE))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_creator_music_box_shaped")));

        // music_disc_precipice
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_PRECIPICE, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.CYAN))
            .define('b', Items.DYE.pick(DyeColor.ORANGE))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_precipice_shaped")));

        // music_disc_tears
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_TEARS, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.WHITE))
            .define('b', Items.DYE.pick(DyeColor.LIGHT_BLUE))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_tears_shaped")));

        // music_disc_lava_chicken
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_LAVA_CHICKEN, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.RED))
            .define('b', Items.DYE.pick(DyeColor.YELLOW))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_lava_chicken_shaped")));

        // music_disc_bounce
        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, Items.MUSIC_DISC_BOUNCE, 1)
            .pattern("ddd")
            .pattern("aeb")
            .pattern("ooo")
            .define('e', Items.ECHO_SHARD)
            .define('d', Items.DIAMOND)
            .define('a', Items.DYE.pick(DyeColor.LIME))
            .define('b', Items.DYE.pick(DyeColor.YELLOW))
            .define('o', Items.OBSIDIAN)
            .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD))
            .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(CraftOverhaulMod.MODID, "music_disc_bounce_shaped")));
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            RecipeOutput noAdvancementOutput = new RecipeOutput() {
                @Override
                public void accept(ResourceKey<Recipe<?>> id, Recipe<?> recipe, AdvancementHolder advancement) {
                    output.accept(id, recipe, null);
                }

                @Override
                public Advancement.Builder advancement() {
                    return output.advancement();
                }

                @Override
                public void accept(ResourceKey<Recipe<?>> id, Recipe<?> recipe, AdvancementHolder advancement, ICondition... conditions) {
                    output.accept(id, recipe, null, conditions);
                }

                @Override
                public void includeRootAdvancement() {}
            };
            return new ModRecipeProvider(registries, noAdvancementOutput);
        }

        @Override
        public String getName() {
            return "CraftOverhaul Recipes";
        }
    }
}
