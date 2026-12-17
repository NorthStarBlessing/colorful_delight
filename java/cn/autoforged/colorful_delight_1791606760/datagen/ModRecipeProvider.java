package cn.autoforged.colorful_delight_1791606760.datagen;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import cn.autoforged.colorful_delight_1791606760.item.ModItems;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.StrictNBTIngredient;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

/**
 * 三组配方：
 * <ul>
 *   <li>染色之星 = 一圈同色染料 + 中心下界之星（有序合成）。</li>
 *   <li>切菜板：仅钻石刀可以把染色之星切碎成对应颜色碎片。</li>
 *   <li>星辰水 = 厨锅 + 对应碎片 + 糖 + 水瓶 + 钻石 + 红石，容器槽放玻璃瓶。</li>
 * </ul>
 */
public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> writer) {
        // 只有钻石刀才能切割染色之星。
        Ingredient diamondKnife = Ingredient.of(
                vectorwing.farmersdelight.common.registry.ModItems.DIAMOND_KNIFE.get());

        // 星辰苹果片：任意菜刀（前置 farmersdelight:tools/knives 标签）切星辰苹果 / 附魔·星辰苹果，一次 4 片。
        Ingredient anyKnife = Ingredient.of(ItemTags.create(
                new ResourceLocation("farmersdelight", "tools/knives")));
        addAppleCutting(writer, anyKnife, ModItems.DYED_STAR_APPLE_WHITE.get(), ModItems.DYED_STAR_APPLE_SLICE_WHITE.get());
        addAppleCutting(writer, anyKnife, ModItems.DYED_STAR_APPLE_PINK.get(), ModItems.DYED_STAR_APPLE_SLICE_PINK.get());
        addAppleCutting(writer, anyKnife, ModItems.DYED_STAR_APPLE_RED.get(), ModItems.DYED_STAR_APPLE_SLICE_RED.get());
        addAppleCutting(writer, anyKnife, ModItems.DYED_STAR_APPLE_YELLOW.get(), ModItems.DYED_STAR_APPLE_SLICE_YELLOW.get());
        addAppleCutting(writer, anyKnife, ModItems.DYED_STAR_APPLE_BLUE.get(), ModItems.DYED_STAR_APPLE_SLICE_BLUE.get());
        addAppleCutting(writer, anyKnife, ModItems.DYED_STAR_APPLE_GREEN.get(), ModItems.DYED_STAR_APPLE_SLICE_GREEN.get());
        addAppleCutting(writer, anyKnife, ModItems.DYED_STAR_APPLE_CYAN.get(), ModItems.DYED_STAR_APPLE_SLICE_CYAN.get());
        addAppleCutting(writer, anyKnife, ModItems.DYED_STAR_APPLE_PURPLE.get(), ModItems.DYED_STAR_APPLE_SLICE_PURPLE.get());
        addAppleCutting(writer, anyKnife, ModItems.ENCHANTED_DYED_STAR_APPLE_WHITE.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_SLICE_WHITE.get());
        addAppleCutting(writer, anyKnife, ModItems.ENCHANTED_DYED_STAR_APPLE_PINK.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_SLICE_PINK.get());
        addAppleCutting(writer, anyKnife, ModItems.ENCHANTED_DYED_STAR_APPLE_RED.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_SLICE_RED.get());
        addAppleCutting(writer, anyKnife, ModItems.ENCHANTED_DYED_STAR_APPLE_YELLOW.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_SLICE_YELLOW.get());
        addAppleCutting(writer, anyKnife, ModItems.ENCHANTED_DYED_STAR_APPLE_BLUE.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_SLICE_BLUE.get());
        addAppleCutting(writer, anyKnife, ModItems.ENCHANTED_DYED_STAR_APPLE_GREEN.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_SLICE_GREEN.get());
        addAppleCutting(writer, anyKnife, ModItems.ENCHANTED_DYED_STAR_APPLE_CYAN.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_SLICE_CYAN.get());
        addAppleCutting(writer, anyKnife, ModItems.ENCHANTED_DYED_STAR_APPLE_PURPLE.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_SLICE_PURPLE.get());

        addCutting(writer, diamondKnife, ModItems.DYED_NETHER_STAR_WHITE.get(), ModItems.DYED_STAR_SHARD_WHITE.get(), ModItems.DYED_STAR_POWDER_WHITE.get());
        addCutting(writer, diamondKnife, ModItems.DYED_NETHER_STAR_PINK.get(), ModItems.DYED_STAR_SHARD_PINK.get(), ModItems.DYED_STAR_POWDER_PINK.get());
        addCutting(writer, diamondKnife, ModItems.DYED_NETHER_STAR_RED.get(), ModItems.DYED_STAR_SHARD_RED.get(), ModItems.DYED_STAR_POWDER_RED.get());
        addCutting(writer, diamondKnife, ModItems.DYED_NETHER_STAR_YELLOW.get(), ModItems.DYED_STAR_SHARD_YELLOW.get(), ModItems.DYED_STAR_POWDER_YELLOW.get());
        addCutting(writer, diamondKnife, ModItems.DYED_NETHER_STAR_BLUE.get(), ModItems.DYED_STAR_SHARD_BLUE.get(), ModItems.DYED_STAR_POWDER_BLUE.get());
        addCutting(writer, diamondKnife, ModItems.DYED_NETHER_STAR_GREEN.get(), ModItems.DYED_STAR_SHARD_GREEN.get(), ModItems.DYED_STAR_POWDER_GREEN.get());
        addCutting(writer, diamondKnife, ModItems.DYED_NETHER_STAR_CYAN.get(), ModItems.DYED_STAR_SHARD_CYAN.get(), ModItems.DYED_STAR_POWDER_CYAN.get());
        addCutting(writer, diamondKnife, ModItems.DYED_NETHER_STAR_PURPLE.get(), ModItems.DYED_STAR_SHARD_PURPLE.get(), ModItems.DYED_STAR_POWDER_PURPLE.get());

        // 染色之星：一圈同色染料 + 中心下界之星。
        addStarRecipe(writer, Items.WHITE_DYE, ModItems.DYED_NETHER_STAR_WHITE.get());
        addStarRecipe(writer, Items.PINK_DYE, ModItems.DYED_NETHER_STAR_PINK.get());
        addStarRecipe(writer, Items.RED_DYE, ModItems.DYED_NETHER_STAR_RED.get());
        addStarRecipe(writer, Items.YELLOW_DYE, ModItems.DYED_NETHER_STAR_YELLOW.get());
        addStarRecipe(writer, Items.BLUE_DYE, ModItems.DYED_NETHER_STAR_BLUE.get());
        addStarRecipe(writer, Items.GREEN_DYE, ModItems.DYED_NETHER_STAR_GREEN.get());
        addStarRecipe(writer, Items.CYAN_DYE, ModItems.DYED_NETHER_STAR_CYAN.get());
        addStarRecipe(writer, Items.PURPLE_DYE, ModItems.DYED_NETHER_STAR_PURPLE.get());

        // 星辰水：厨锅配方，容器槽放玻璃瓶。
        addWaterRecipe(writer, ModItems.DYED_STAR_SHARD_WHITE.get(), ModItems.DYED_STAR_WATER_WHITE.get());
        addWaterRecipe(writer, ModItems.DYED_STAR_SHARD_PINK.get(), ModItems.DYED_STAR_WATER_PINK.get());
        addWaterRecipe(writer, ModItems.DYED_STAR_SHARD_RED.get(), ModItems.DYED_STAR_WATER_RED.get());
        addWaterRecipe(writer, ModItems.DYED_STAR_SHARD_YELLOW.get(), ModItems.DYED_STAR_WATER_YELLOW.get());
        addWaterRecipe(writer, ModItems.DYED_STAR_SHARD_BLUE.get(), ModItems.DYED_STAR_WATER_BLUE.get());
        addWaterRecipe(writer, ModItems.DYED_STAR_SHARD_GREEN.get(), ModItems.DYED_STAR_WATER_GREEN.get());
        addWaterRecipe(writer, ModItems.DYED_STAR_SHARD_CYAN.get(), ModItems.DYED_STAR_WATER_CYAN.get());
        addWaterRecipe(writer, ModItems.DYED_STAR_SHARD_PURPLE.get(), ModItems.DYED_STAR_WATER_PURPLE.get());

        // 附魔·星辰水：1 瓶对应的基础星辰水 + 5 个附魔金苹果，厨锅容器槽放治疗药水。
        addEnchantedWaterRecipe(writer, ModItems.DYED_STAR_WATER_WHITE.get(), ModItems.ENCHANTED_DYED_STAR_WATER_WHITE.get());
        addEnchantedWaterRecipe(writer, ModItems.DYED_STAR_WATER_PINK.get(), ModItems.ENCHANTED_DYED_STAR_WATER_PINK.get());
        addEnchantedWaterRecipe(writer, ModItems.DYED_STAR_WATER_RED.get(), ModItems.ENCHANTED_DYED_STAR_WATER_RED.get());
        addEnchantedWaterRecipe(writer, ModItems.DYED_STAR_WATER_YELLOW.get(), ModItems.ENCHANTED_DYED_STAR_WATER_YELLOW.get());
        addEnchantedWaterRecipe(writer, ModItems.DYED_STAR_WATER_BLUE.get(), ModItems.ENCHANTED_DYED_STAR_WATER_BLUE.get());
        addEnchantedWaterRecipe(writer, ModItems.DYED_STAR_WATER_GREEN.get(), ModItems.ENCHANTED_DYED_STAR_WATER_GREEN.get());
        addEnchantedWaterRecipe(writer, ModItems.DYED_STAR_WATER_CYAN.get(), ModItems.ENCHANTED_DYED_STAR_WATER_CYAN.get());
        addEnchantedWaterRecipe(writer, ModItems.DYED_STAR_WATER_PURPLE.get(), ModItems.ENCHANTED_DYED_STAR_WATER_PURPLE.get());

        // 星辰苹果：厨锅 + 金苹果 + 对应碎片×2 + 红石 + 钻石，容器槽放苹果。
        addAppleRecipe(writer, ModItems.DYED_STAR_SHARD_WHITE.get(), ModItems.DYED_STAR_APPLE_WHITE.get());
        addAppleRecipe(writer, ModItems.DYED_STAR_SHARD_PINK.get(), ModItems.DYED_STAR_APPLE_PINK.get());
        addAppleRecipe(writer, ModItems.DYED_STAR_SHARD_RED.get(), ModItems.DYED_STAR_APPLE_RED.get());
        addAppleRecipe(writer, ModItems.DYED_STAR_SHARD_YELLOW.get(), ModItems.DYED_STAR_APPLE_YELLOW.get());
        addAppleRecipe(writer, ModItems.DYED_STAR_SHARD_BLUE.get(), ModItems.DYED_STAR_APPLE_BLUE.get());
        addAppleRecipe(writer, ModItems.DYED_STAR_SHARD_GREEN.get(), ModItems.DYED_STAR_APPLE_GREEN.get());
        addAppleRecipe(writer, ModItems.DYED_STAR_SHARD_CYAN.get(), ModItems.DYED_STAR_APPLE_CYAN.get());
        addAppleRecipe(writer, ModItems.DYED_STAR_SHARD_PURPLE.get(), ModItems.DYED_STAR_APPLE_PURPLE.get());

        // 附魔·星辰苹果：厨锅 + 星辰苹果 + 金块×2 + 对应星粉末×2 + 对应星辰水，容器槽放金苹果。
        addEnchantedAppleRecipe(writer, ModItems.DYED_STAR_APPLE_WHITE.get(), ModItems.DYED_STAR_POWDER_WHITE.get(), ModItems.DYED_STAR_WATER_WHITE.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_WHITE.get());
        addEnchantedAppleRecipe(writer, ModItems.DYED_STAR_APPLE_PINK.get(), ModItems.DYED_STAR_POWDER_PINK.get(), ModItems.DYED_STAR_WATER_PINK.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_PINK.get());
        addEnchantedAppleRecipe(writer, ModItems.DYED_STAR_APPLE_RED.get(), ModItems.DYED_STAR_POWDER_RED.get(), ModItems.DYED_STAR_WATER_RED.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_RED.get());
        addEnchantedAppleRecipe(writer, ModItems.DYED_STAR_APPLE_YELLOW.get(), ModItems.DYED_STAR_POWDER_YELLOW.get(), ModItems.DYED_STAR_WATER_YELLOW.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_YELLOW.get());
        addEnchantedAppleRecipe(writer, ModItems.DYED_STAR_APPLE_BLUE.get(), ModItems.DYED_STAR_POWDER_BLUE.get(), ModItems.DYED_STAR_WATER_BLUE.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_BLUE.get());
        addEnchantedAppleRecipe(writer, ModItems.DYED_STAR_APPLE_GREEN.get(), ModItems.DYED_STAR_POWDER_GREEN.get(), ModItems.DYED_STAR_WATER_GREEN.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_GREEN.get());
        addEnchantedAppleRecipe(writer, ModItems.DYED_STAR_APPLE_CYAN.get(), ModItems.DYED_STAR_POWDER_CYAN.get(), ModItems.DYED_STAR_WATER_CYAN.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_CYAN.get());
        addEnchantedAppleRecipe(writer, ModItems.DYED_STAR_APPLE_PURPLE.get(), ModItems.DYED_STAR_POWDER_PURPLE.get(), ModItems.DYED_STAR_WATER_PURPLE.get(), ModItems.ENCHANTED_DYED_STAR_APPLE_PURPLE.get());

        // 星辰蛋糕：厨锅 + 对应染色之星 + 鸡蛋 + 糖×2 + 奶瓶 + 蛋糕切片，容器槽放蜂蜜瓶。
        addCakeRecipe(writer, ModItems.DYED_NETHER_STAR_WHITE.get(), ModItems.DYED_STAR_CAKE_WHITE.get());
        addCakeRecipe(writer, ModItems.DYED_NETHER_STAR_PINK.get(), ModItems.DYED_STAR_CAKE_PINK.get());
        addCakeRecipe(writer, ModItems.DYED_NETHER_STAR_RED.get(), ModItems.DYED_STAR_CAKE_RED.get());
        addCakeRecipe(writer, ModItems.DYED_NETHER_STAR_YELLOW.get(), ModItems.DYED_STAR_CAKE_YELLOW.get());
        addCakeRecipe(writer, ModItems.DYED_NETHER_STAR_BLUE.get(), ModItems.DYED_STAR_CAKE_BLUE.get());
        addCakeRecipe(writer, ModItems.DYED_NETHER_STAR_GREEN.get(), ModItems.DYED_STAR_CAKE_GREEN.get());
        addCakeRecipe(writer, ModItems.DYED_NETHER_STAR_CYAN.get(), ModItems.DYED_STAR_CAKE_CYAN.get());
        addCakeRecipe(writer, ModItems.DYED_NETHER_STAR_PURPLE.get(), ModItems.DYED_STAR_CAKE_PURPLE.get());

        // 星辰花茶：厨锅 + 对应染色之星 + 对应花 + 糖×2 + 甜浆果×2，容器槽放蜂蜜瓶。
        addFlowerTeaRecipe(writer, ModItems.DYED_NETHER_STAR_WHITE.get(), Items.LILY_OF_THE_VALLEY, ModItems.DYED_STAR_FLOWER_TEA_WHITE.get());
        addFlowerTeaRecipe(writer, ModItems.DYED_NETHER_STAR_PINK.get(), Items.PINK_PETALS, ModItems.DYED_STAR_FLOWER_TEA_PINK.get());
        addFlowerTeaRecipe(writer, ModItems.DYED_NETHER_STAR_RED.get(), Items.POPPY, ModItems.DYED_STAR_FLOWER_TEA_RED.get());
        addFlowerTeaRecipe(writer, ModItems.DYED_NETHER_STAR_YELLOW.get(), Items.DANDELION, ModItems.DYED_STAR_FLOWER_TEA_YELLOW.get());
        addFlowerTeaRecipe(writer, ModItems.DYED_NETHER_STAR_BLUE.get(), Items.BLUE_ORCHID, ModItems.DYED_STAR_FLOWER_TEA_BLUE.get());
        addFlowerTeaRecipe(writer, ModItems.DYED_NETHER_STAR_GREEN.get(), Items.OXEYE_DAISY, ModItems.DYED_STAR_FLOWER_TEA_GREEN.get());
        addFlowerTeaRecipe(writer, ModItems.DYED_NETHER_STAR_CYAN.get(), Items.AZURE_BLUET, ModItems.DYED_STAR_FLOWER_TEA_CYAN.get());
        addFlowerTeaRecipe(writer, ModItems.DYED_NETHER_STAR_PURPLE.get(), Items.LILAC, ModItems.DYED_STAR_FLOWER_TEA_PURPLE.get());

        // 附魔·星辰花茶：普通花茶（同色）+ 2 个附魔金苹果 + 3 个奶瓶，厨锅容器槽放龙息。
        addEnchantedFlowerTeaRecipe(writer, ModItems.DYED_STAR_FLOWER_TEA_WHITE.get(), ModItems.ENCHANTED_DYED_STAR_FLOWER_TEA_WHITE.get());
        addEnchantedFlowerTeaRecipe(writer, ModItems.DYED_STAR_FLOWER_TEA_PINK.get(), ModItems.ENCHANTED_DYED_STAR_FLOWER_TEA_PINK.get());
        addEnchantedFlowerTeaRecipe(writer, ModItems.DYED_STAR_FLOWER_TEA_RED.get(), ModItems.ENCHANTED_DYED_STAR_FLOWER_TEA_RED.get());
        addEnchantedFlowerTeaRecipe(writer, ModItems.DYED_STAR_FLOWER_TEA_YELLOW.get(), ModItems.ENCHANTED_DYED_STAR_FLOWER_TEA_YELLOW.get());
        addEnchantedFlowerTeaRecipe(writer, ModItems.DYED_STAR_FLOWER_TEA_BLUE.get(), ModItems.ENCHANTED_DYED_STAR_FLOWER_TEA_BLUE.get());
        addEnchantedFlowerTeaRecipe(writer, ModItems.DYED_STAR_FLOWER_TEA_GREEN.get(), ModItems.ENCHANTED_DYED_STAR_FLOWER_TEA_GREEN.get());
        addEnchantedFlowerTeaRecipe(writer, ModItems.DYED_STAR_FLOWER_TEA_CYAN.get(), ModItems.ENCHANTED_DYED_STAR_FLOWER_TEA_CYAN.get());
        addEnchantedFlowerTeaRecipe(writer, ModItems.DYED_STAR_FLOWER_TEA_PURPLE.get(), ModItems.ENCHANTED_DYED_STAR_FLOWER_TEA_PURPLE.get());
    }

    private static void addCutting(Consumer<FinishedRecipe> writer, Ingredient tool,
                                   ItemLike star, ItemLike shard, ItemLike powder) {
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(star), tool, shard, 4)
                .addResult(powder, 6)
                .save(writer);
    }

    /** 星辰苹果片：菜刀切苹果，一次 4 片（药水持续时间已在食物属性中除以 4）。 */
    private static void addAppleCutting(Consumer<FinishedRecipe> writer, Ingredient tool,
                                        ItemLike apple, ItemLike slice) {
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(apple), tool, slice, 4)
                .save(writer);
    }

    private static void addStarRecipe(Consumer<FinishedRecipe> writer, Item dye, Item result) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, result)
                .pattern("DDD")
                .pattern("DSD")
                .pattern("DDD")
                .define('D', dye)
                .define('S', Items.NETHER_STAR)
                .unlockedBy("has_nether_star", InventoryChangeTrigger.TriggerInstance.hasItems(Items.NETHER_STAR))
                .save(writer);
    }

    private static void addWaterRecipe(Consumer<FinishedRecipe> writer, Item shard, Item result) {
        CookingPotRecipeBuilder
                .cookingPotRecipe(result, 1, 200, 1.0F, Items.GLASS_BOTTLE)
                .addIngredient(shard)
                .addIngredient(Items.SUGAR)
                .addIngredient(waterBottle())
                .addIngredient(Items.DIAMOND)
                .addIngredient(Items.REDSTONE)
                .setRecipeBookTab(CookingPotRecipeBookTab.DRINKS)
                .unlockedByAnyIngredient(shard)
                .save(writer);
    }

    /**
     * 附魔·星辰水：1 瓶基础星辰水 + 5 个附魔金苹果，厨锅容器槽放治疗药水（带药水 NBT，精确匹配）。
     * 容器用带 NBT 的 {@link ItemStack} 表达，故直接写出 JSON（见 {@link CookingPotNbtContainerRecipe}）。
     */
    private static void addEnchantedWaterRecipe(Consumer<FinishedRecipe> writer, Item baseWater, Item result) {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(Ingredient.of(baseWater));
        for (int i = 0; i < 5; i++) {
            ingredients.add(Ingredient.of(Items.ENCHANTED_GOLDEN_APPLE));
        }
        ItemStack healingPotion = PotionUtils.setPotion(new ItemStack(Items.POTION), Potions.HEALING);
        ResourceLocation id = new ResourceLocation(ColorfulDelight.MOD_ID,
                "cooking/" + BuiltInRegistries.ITEM.getKey(result).getPath());
        writer.accept(new CookingPotNbtContainerRecipe(id, ingredients, new ItemStack(result),
                healingPotion, 1.0F, 200, CookingPotRecipeBookTab.DRINKS));
    }

    /**
     * 星辰苹果：厨锅配方，容器槽放苹果。
     * 材料 = 金苹果 ×1 + 对应碎片 ×2 + 红石 ×1 + 钻石 ×1。
     */
    private static void addAppleRecipe(Consumer<FinishedRecipe> writer, Item shard, Item result) {
        CookingPotRecipeBuilder
                .cookingPotRecipe(result, 1, 200, 1.0F, Items.APPLE)
                .addIngredient(Items.GOLDEN_APPLE)
                .addIngredient(shard)
                .addIngredient(shard)
                .addIngredient(Items.REDSTONE)
                .addIngredient(Items.DIAMOND)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .unlockedByAnyIngredient(shard)
                .save(writer);
    }

    /**
     * 附魔·星辰苹果：厨锅配方，容器槽放金苹果。
     * 材料 = 星辰苹果 ×1 + 金块 ×2 + 对应星粉末 ×2 + 对应星辰水 ×1（共 6 格，恰为厨锅上限）。
     */
    private static void addEnchantedAppleRecipe(Consumer<FinishedRecipe> writer, Item baseApple,
                                                Item powder, Item baseWater, Item result) {
        CookingPotRecipeBuilder
                .cookingPotRecipe(result, 1, 200, 1.0F, Items.GOLDEN_APPLE)
                .addIngredient(baseApple)
                .addIngredient(Items.GOLD_BLOCK)
                .addIngredient(Items.GOLD_BLOCK)
                .addIngredient(powder)
                .addIngredient(powder)
                .addIngredient(baseWater)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .unlockedByAnyIngredient(baseApple)
                .save(writer);
    }

    /**
     * 星辰蛋糕：厨锅配方，容器槽放蜂蜜瓶。
     * 材料 = 对应染色之星 ×1 + 鸡蛋 ×1 + 糖 ×2 + 奶瓶 ×1 + 蛋糕切片 ×1（共 6 格，恰为厨锅上限）。
     * 加的是整个染色之星，故一次产出 8 个星辰蛋糕。
     */
    private static void addCakeRecipe(Consumer<FinishedRecipe> writer, Item star, Item result) {
        CookingPotRecipeBuilder
                .cookingPotRecipe(result, 8, 200, 1.0F, Items.HONEY_BOTTLE)
                .addIngredient(star)
                .addIngredient(Items.EGG)
                .addIngredient(Items.SUGAR)
                .addIngredient(Items.SUGAR)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.MILK_BOTTLE.get())
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.CAKE_SLICE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .unlockedByAnyIngredient(star)
                .save(writer);
    }

    /**
     * 星辰花茶：厨锅配方，容器槽放蜂蜜瓶。
     * 材料 = 对应染色之星 ×1 + 对应花 ×1 + 糖 ×2 + 甜浆果 ×2（共 6 格，恰为厨锅上限）。
     */
    private static void addFlowerTeaRecipe(Consumer<FinishedRecipe> writer, Item star, Item flower, Item result) {
        CookingPotRecipeBuilder
                .cookingPotRecipe(result, 1, 200, 1.0F, Items.HONEY_BOTTLE)
                .addIngredient(star)
                .addIngredient(flower)
                .addIngredient(Items.SUGAR)
                .addIngredient(Items.SUGAR)
                .addIngredient(Items.SWEET_BERRIES)
                .addIngredient(Items.SWEET_BERRIES)
                .setRecipeBookTab(CookingPotRecipeBookTab.DRINKS)
                .unlockedByAnyIngredient(star)
                .save(writer);
    }

    /**
     * 附魔·星辰花茶：厨锅配方，容器槽放龙息。
     * 材料 = 普通花茶（同色）×1 + 附魔金苹果 ×2 + 奶瓶 ×3（共 6 格，恰为厨锅上限）。
     */
    private static void addEnchantedFlowerTeaRecipe(Consumer<FinishedRecipe> writer, Item baseTea, Item result) {
        CookingPotRecipeBuilder
                .cookingPotRecipe(result, 1, 200, 1.0F, Items.DRAGON_BREATH)
                .addIngredient(baseTea)
                .addIngredient(Items.ENCHANTED_GOLDEN_APPLE)
                .addIngredient(Items.ENCHANTED_GOLDEN_APPLE)
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.MILK_BOTTLE.get())
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.MILK_BOTTLE.get())
                .addIngredient(vectorwing.farmersdelight.common.registry.ModItems.MILK_BOTTLE.get())
                .setRecipeBookTab(CookingPotRecipeBookTab.DRINKS)
                .unlockedByAnyIngredient(baseTea)
                .save(writer);
    }

    /** 精确匹配普通水瓶（PotionUtils 写入 water 药水 NBT），避免任意药水都算数。 */
    private static Ingredient waterBottle() {
        return StrictNBTIngredient.of(PotionUtils.setPotion(new ItemStack(Items.POTION), Potions.WATER));
    }
}
