package cn.autoforged.colorful_delight_1791606760.item;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import cn.autoforged.colorful_delight_1791606760.effect.ModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.registry.ModEffects;

/**
 * 物品注册：8 种染色之星 + 8 种对应颜色碎片 + 8 种对应颜色星辰水。
 * 配色顺序：白 / 粉 / 红 / 黄 / 蓝 / 绿 / 青 / 紫。
 */
public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ColorfulDelight.MOD_ID);

    public static final String STAR_DESC = "item." + ColorfulDelight.MOD_ID + ".dyed_nether_star.desc";
    public static final String SHARD_DESC = "item." + ColorfulDelight.MOD_ID + ".dyed_star_shard.desc";
    public static final String POWDER_DESC = "item." + ColorfulDelight.MOD_ID + ".dyed_star_powder.desc";
    public static final String WATER_DESC = "item." + ColorfulDelight.MOD_ID + ".dyed_star_water.desc";
    public static final String ENCHANTED_WATER_DESC = "item." + ColorfulDelight.MOD_ID + ".enchanted_dyed_star_water.desc";
    public static final String APPLE_DESC = "item." + ColorfulDelight.MOD_ID + ".dyed_star_apple.desc";
    public static final String ENCHANTED_APPLE_DESC = "item." + ColorfulDelight.MOD_ID + ".enchanted_dyed_star_apple.desc";
    public static final String APPLE_SLICE_DESC = "item." + ColorfulDelight.MOD_ID + ".dyed_star_apple_slice.desc";
    public static final String ENCHANTED_APPLE_SLICE_DESC = "item." + ColorfulDelight.MOD_ID + ".enchanted_dyed_star_apple_slice.desc";
    public static final String CAKE_DESC = "item." + ColorfulDelight.MOD_ID + ".dyed_star_cake.desc";
    public static final String FLOWER_TEA_DESC = "item." + ColorfulDelight.MOD_ID + ".dyed_star_flower_tea.desc";
    public static final String ENCHANTED_FLOWER_TEA_DESC = "item." + ColorfulDelight.MOD_ID + ".enchanted_dyed_star_flower_tea.desc";
    public static final String STAR_KNIFE_DESC = "item." + ColorfulDelight.MOD_ID + ".star_knife.desc";

    /** 星辰水效果持续时间：5 分 30 秒 = 330 秒 = 6600 tick。 */
    private static final int WATER_DURATION = 6600;

    /** 星辰苹果效果持续时间：1 分 30 秒 = 90 秒 = 1800 tick。 */
    private static final int APPLE_DURATION = 1800;

    /** 附魔·星辰苹果效果持续时间：10 分 30 秒 = 630 秒 = 12600 tick。 */
    private static final int ENCHANTED_APPLE_DURATION = 12600;

    /**
     * 星辰苹果片由星辰苹果 / 附魔·星辰苹果用菜刀在切菜板切出（一次 4 片），
     * 为保持总量平衡，食物数值与效果持续时间均为整颗苹果的 1/4。
     */
    private static final int APPLE_SLICE_DURATION = APPLE_DURATION / 4;
    private static final int ENCHANTED_APPLE_SLICE_DURATION = ENCHANTED_APPLE_DURATION / 4;

    /** 星粉末效果持续时间：10 秒 = 200 tick。 */
    private static final int POWDER_DURATION = 200;

    /** 星辰蛋糕效果持续时间：10 分 30 秒 = 630 秒 = 12600 tick。 */
    private static final int CAKE_DURATION = 12600;

    /** 星辰花茶效果持续时间：5 分 30 秒 = 330 秒 = 6600 tick。 */
    private static final int FLOWER_TEA_DURATION = 6600;

    // ---------------------------------------------------------------------
    // 染色之星：stack=1，epic 稀有度，免疫火焰 / 岩浆
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> DYED_NETHER_STAR_WHITE = registerStar("dyed_nether_star_white");
    public static final RegistryObject<Item> DYED_NETHER_STAR_PINK = registerStar("dyed_nether_star_pink");
    public static final RegistryObject<Item> DYED_NETHER_STAR_RED = registerStar("dyed_nether_star_red");
    public static final RegistryObject<Item> DYED_NETHER_STAR_YELLOW = registerStar("dyed_nether_star_yellow");
    public static final RegistryObject<Item> DYED_NETHER_STAR_BLUE = registerStar("dyed_nether_star_blue");
    public static final RegistryObject<Item> DYED_NETHER_STAR_GREEN = registerStar("dyed_nether_star_green");
    public static final RegistryObject<Item> DYED_NETHER_STAR_CYAN = registerStar("dyed_nether_star_cyan");
    public static final RegistryObject<Item> DYED_NETHER_STAR_PURPLE = registerStar("dyed_nether_star_purple");

    // ---------------------------------------------------------------------
    // 染色之星碎片：stack=16，epic 稀有度，继承染色之星的免疫火焰 / 岩浆
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> DYED_STAR_SHARD_WHITE = registerShard("dyed_star_shard_white");
    public static final RegistryObject<Item> DYED_STAR_SHARD_PINK = registerShard("dyed_star_shard_pink");
    public static final RegistryObject<Item> DYED_STAR_SHARD_RED = registerShard("dyed_star_shard_red");
    public static final RegistryObject<Item> DYED_STAR_SHARD_YELLOW = registerShard("dyed_star_shard_yellow");
    public static final RegistryObject<Item> DYED_STAR_SHARD_BLUE = registerShard("dyed_star_shard_blue");
    public static final RegistryObject<Item> DYED_STAR_SHARD_GREEN = registerShard("dyed_star_shard_green");
    public static final RegistryObject<Item> DYED_STAR_SHARD_CYAN = registerShard("dyed_star_shard_cyan");
    public static final RegistryObject<Item> DYED_STAR_SHARD_PURPLE = registerShard("dyed_star_shard_purple");

    // ---------------------------------------------------------------------
    // 星粉末：切割染色之星得到碎片的副产物，一次 6 个，最大堆叠 16。
    // 可食用：3 点饥饿值 + 2 点饱和度（nutrition=3, saturationMod=1/3），
    // 外带一种颜色专属效果，持续 10 秒。
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> DYED_STAR_POWDER_WHITE = registerPowder("dyed_star_powder_white", MobEffects.DAMAGE_RESISTANCE);
    public static final RegistryObject<Item> DYED_STAR_POWDER_PINK = registerPowder("dyed_star_powder_pink", MobEffects.REGENERATION);
    public static final RegistryObject<Item> DYED_STAR_POWDER_RED = registerPowder("dyed_star_powder_red", MobEffects.DAMAGE_BOOST);
    public static final RegistryObject<Item> DYED_STAR_POWDER_YELLOW = registerPowder("dyed_star_powder_yellow", MobEffects.ABSORPTION);
    public static final RegistryObject<Item> DYED_STAR_POWDER_BLUE = registerPowder("dyed_star_powder_blue", MobEffects.WATER_BREATHING);
    public static final RegistryObject<Item> DYED_STAR_POWDER_GREEN = registerPowder("dyed_star_powder_green", MobEffects.LUCK);
    public static final RegistryObject<Item> DYED_STAR_POWDER_CYAN = registerPowder("dyed_star_powder_cyan", MobEffects.DOLPHINS_GRACE);
    public static final RegistryObject<Item> DYED_STAR_POWDER_PURPLE = registerPowder("dyed_star_powder_purple", MobEffects.NIGHT_VISION);

    // ---------------------------------------------------------------------
    // 星辰水：可饮用，共同效果为滋养 I + 饱和 II（各 5:30），外带一种颜色专属效果。
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> DYED_STAR_WATER_WHITE = registerWater("dyed_star_water_white", MobEffects.DAMAGE_RESISTANCE, 1);
    public static final RegistryObject<Item> DYED_STAR_WATER_PINK = registerWater("dyed_star_water_pink", MobEffects.HEALTH_BOOST, 1);
    public static final RegistryObject<Item> DYED_STAR_WATER_RED = registerWater("dyed_star_water_red", MobEffects.DAMAGE_BOOST, 1);
    public static final RegistryObject<Item> DYED_STAR_WATER_YELLOW = registerWater("dyed_star_water_yellow", MobEffects.ABSORPTION, 1);
    public static final RegistryObject<Item> DYED_STAR_WATER_BLUE = registerWater("dyed_star_water_blue", MobEffects.WATER_BREATHING, 0);
    public static final RegistryObject<Item> DYED_STAR_WATER_GREEN = registerWater("dyed_star_water_green", MobEffects.LUCK, 1);
    public static final RegistryObject<Item> DYED_STAR_WATER_CYAN = registerWater("dyed_star_water_cyan", MobEffects.DOLPHINS_GRACE, 0);
    public static final RegistryObject<Item> DYED_STAR_WATER_PURPLE = registerWater("dyed_star_water_purple", MobEffects.NIGHT_VISION, 0);

    // ---------------------------------------------------------------------
    // 附魔·星辰水：星辰水的进阶版。
    // 名称前缀 "enchanted_" 保持不变，物品模型会借用基础版（去前缀）的贴图并叠加附魔光效。
    // 饱食度 50 / 饱和度 50，基础 buff 效果等级翻倍，并额外附加：
    // 生命提升 XXIV、瞬间治疗 VIII、急迫 I（均 5:30，瞬间治疗除外）。
    // ---------------------------------------------------------------------
    // 各颜色专属效果的原始等级（白/红 IV、蓝/青/紫 VIII、粉/黄/绿 XVI），见 GUIDE「玩法说明」。
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_WATER_WHITE = registerEnchantedWater("enchanted_dyed_star_water_white", MobEffects.DAMAGE_RESISTANCE, 3);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_WATER_PINK = registerEnchantedWater("enchanted_dyed_star_water_pink", MobEffects.HEALTH_BOOST, 15);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_WATER_RED = registerEnchantedWater("enchanted_dyed_star_water_red", MobEffects.DAMAGE_BOOST, 3);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_WATER_YELLOW = registerEnchantedWater("enchanted_dyed_star_water_yellow", MobEffects.ABSORPTION, 15);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_WATER_BLUE = registerEnchantedWater("enchanted_dyed_star_water_blue", MobEffects.WATER_BREATHING, 7);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_WATER_GREEN = registerEnchantedWater("enchanted_dyed_star_water_green", MobEffects.LUCK, 15);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_WATER_CYAN = registerEnchantedWater("enchanted_dyed_star_water_cyan", MobEffects.DOLPHINS_GRACE, 7);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_WATER_PURPLE = registerEnchantedWater("enchanted_dyed_star_water_purple", MobEffects.NIGHT_VISION, 7);

    // ---------------------------------------------------------------------
    // 星辰苹果：可食用，饱食度 10 / 饱和度 10（nutrition=10, saturationMod=0.5）。
    // 共同附带滋养 IV（amp 3），再叠一种与星粉末相同的颜色专属效果（II 级，amp 1），
    // 效果全部持续 1:30（1800 tick）。厨锅容器槽放苹果。
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> DYED_STAR_APPLE_WHITE = registerApple("dyed_star_apple_white", MobEffects.DAMAGE_RESISTANCE);
    public static final RegistryObject<Item> DYED_STAR_APPLE_PINK = registerApple("dyed_star_apple_pink", MobEffects.REGENERATION);
    public static final RegistryObject<Item> DYED_STAR_APPLE_RED = registerApple("dyed_star_apple_red", MobEffects.DAMAGE_BOOST);
    public static final RegistryObject<Item> DYED_STAR_APPLE_YELLOW = registerApple("dyed_star_apple_yellow", MobEffects.ABSORPTION);
    public static final RegistryObject<Item> DYED_STAR_APPLE_BLUE = registerApple("dyed_star_apple_blue", MobEffects.WATER_BREATHING);
    public static final RegistryObject<Item> DYED_STAR_APPLE_GREEN = registerApple("dyed_star_apple_green", MobEffects.LUCK);
    public static final RegistryObject<Item> DYED_STAR_APPLE_CYAN = registerApple("dyed_star_apple_cyan", MobEffects.DOLPHINS_GRACE);
    public static final RegistryObject<Item> DYED_STAR_APPLE_PURPLE = registerApple("dyed_star_apple_purple", MobEffects.NIGHT_VISION);

    // ---------------------------------------------------------------------
    // 附魔·星辰苹果：星辰苹果的进阶版。
    // 名称前缀 "enchanted_" 让物品模型借用基础版（去前缀）的贴图并叠加附魔光效。
    // buff 等级 × 2：滋养 IV→VIII（amp 7）、颜色专属 II→IV（amp 3）；
    // 红色例外：其颜色专属效果即力量 IV，与额外附加的力量 X 重复，故红色不再叠加该颜色效果；
    // 额外附加瞬间治疗 X、村庄英雄 III、饱和 X、力量 X，持续时间 10:30（12600 tick）。
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_WHITE = registerEnchantedApple("enchanted_dyed_star_apple_white", MobEffects.DAMAGE_RESISTANCE);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_PINK = registerEnchantedApple("enchanted_dyed_star_apple_pink", MobEffects.REGENERATION);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_RED = registerEnchantedApple("enchanted_dyed_star_apple_red", MobEffects.DAMAGE_BOOST);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_YELLOW = registerEnchantedApple("enchanted_dyed_star_apple_yellow", MobEffects.ABSORPTION);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_BLUE = registerEnchantedApple("enchanted_dyed_star_apple_blue", MobEffects.WATER_BREATHING);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_GREEN = registerEnchantedApple("enchanted_dyed_star_apple_green", MobEffects.LUCK);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_CYAN = registerEnchantedApple("enchanted_dyed_star_apple_cyan", MobEffects.DOLPHINS_GRACE);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_PURPLE = registerEnchantedApple("enchanted_dyed_star_apple_purple", MobEffects.NIGHT_VISION);

    // ---------------------------------------------------------------------
    // 星辰苹果片：星辰苹果用菜刀在切菜板切出（一次 4 片），每片数值为整颗苹果的 1/4。
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> DYED_STAR_APPLE_SLICE_WHITE = registerAppleSlice("dyed_star_apple_slice_white", MobEffects.DAMAGE_RESISTANCE);
    public static final RegistryObject<Item> DYED_STAR_APPLE_SLICE_PINK = registerAppleSlice("dyed_star_apple_slice_pink", MobEffects.REGENERATION);
    public static final RegistryObject<Item> DYED_STAR_APPLE_SLICE_RED = registerAppleSlice("dyed_star_apple_slice_red", MobEffects.DAMAGE_BOOST);
    public static final RegistryObject<Item> DYED_STAR_APPLE_SLICE_YELLOW = registerAppleSlice("dyed_star_apple_slice_yellow", MobEffects.ABSORPTION);
    public static final RegistryObject<Item> DYED_STAR_APPLE_SLICE_BLUE = registerAppleSlice("dyed_star_apple_slice_blue", MobEffects.WATER_BREATHING);
    public static final RegistryObject<Item> DYED_STAR_APPLE_SLICE_GREEN = registerAppleSlice("dyed_star_apple_slice_green", MobEffects.LUCK);
    public static final RegistryObject<Item> DYED_STAR_APPLE_SLICE_CYAN = registerAppleSlice("dyed_star_apple_slice_cyan", MobEffects.DOLPHINS_GRACE);
    public static final RegistryObject<Item> DYED_STAR_APPLE_SLICE_PURPLE = registerAppleSlice("dyed_star_apple_slice_purple", MobEffects.NIGHT_VISION);

    // ---------------------------------------------------------------------
    // 附魔·星辰苹果片：附魔·星辰苹果用菜刀切出（一次 4 片），数值同为整颗的 1/4。
    // 沿用进阶版苹果的「红色不额外叠加力量颜色效果」处理。
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_SLICE_WHITE = registerEnchantedAppleSlice("enchanted_dyed_star_apple_slice_white", MobEffects.DAMAGE_RESISTANCE);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_SLICE_PINK = registerEnchantedAppleSlice("enchanted_dyed_star_apple_slice_pink", MobEffects.REGENERATION);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_SLICE_RED = registerEnchantedAppleSlice("enchanted_dyed_star_apple_slice_red", MobEffects.DAMAGE_BOOST);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_SLICE_YELLOW = registerEnchantedAppleSlice("enchanted_dyed_star_apple_slice_yellow", MobEffects.ABSORPTION);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_SLICE_BLUE = registerEnchantedAppleSlice("enchanted_dyed_star_apple_slice_blue", MobEffects.WATER_BREATHING);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_SLICE_GREEN = registerEnchantedAppleSlice("enchanted_dyed_star_apple_slice_green", MobEffects.LUCK);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_SLICE_CYAN = registerEnchantedAppleSlice("enchanted_dyed_star_apple_slice_cyan", MobEffects.DOLPHINS_GRACE);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_APPLE_SLICE_PURPLE = registerEnchantedAppleSlice("enchanted_dyed_star_apple_slice_purple", MobEffects.NIGHT_VISION);

    // ---------------------------------------------------------------------
    // 星辰蛋糕：厨锅制作，容器槽放蜂蜜瓶。
    // 饱食度 40 / 饱和度 40；共同效果滋养 V（amp 4）+ 生命回复 V（amp 4），
    // 再叠加对应星粉末的颜色专属效果（III 级，amp 2），全部持续 10:30（12600 tick）。
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> DYED_STAR_CAKE_WHITE = registerCake("dyed_star_cake_white", MobEffects.DAMAGE_RESISTANCE);
    public static final RegistryObject<Item> DYED_STAR_CAKE_PINK = registerCake("dyed_star_cake_pink", MobEffects.HEALTH_BOOST);
    public static final RegistryObject<Item> DYED_STAR_CAKE_RED = registerCake("dyed_star_cake_red", MobEffects.DAMAGE_BOOST);
    public static final RegistryObject<Item> DYED_STAR_CAKE_YELLOW = registerCake("dyed_star_cake_yellow", MobEffects.ABSORPTION);
    public static final RegistryObject<Item> DYED_STAR_CAKE_BLUE = registerCake("dyed_star_cake_blue", MobEffects.WATER_BREATHING);
    public static final RegistryObject<Item> DYED_STAR_CAKE_GREEN = registerCake("dyed_star_cake_green", MobEffects.LUCK);
    public static final RegistryObject<Item> DYED_STAR_CAKE_CYAN = registerCake("dyed_star_cake_cyan", MobEffects.DOLPHINS_GRACE);
    public static final RegistryObject<Item> DYED_STAR_CAKE_PURPLE = registerCake("dyed_star_cake_purple", MobEffects.NIGHT_VISION);

    // ---------------------------------------------------------------------
    // 星辰花茶：厨锅以「对应染色之星 + 对应花 + 糖×2 + 甜浆果×2」制作。
    // 饱食度 30 / 饱和度 30；共同效果为滋养 II + 专属「星尘」，再叠加对应颜色的颜色专属效果。
    // 满饱食度时也可饮用。
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> DYED_STAR_FLOWER_TEA_WHITE = registerFlowerTea("dyed_star_flower_tea_white", MobEffects.DAMAGE_RESISTANCE, 1);
    public static final RegistryObject<Item> DYED_STAR_FLOWER_TEA_PINK = registerFlowerTea("dyed_star_flower_tea_pink", MobEffects.REGENERATION, 1);
    public static final RegistryObject<Item> DYED_STAR_FLOWER_TEA_RED = registerFlowerTea("dyed_star_flower_tea_red", MobEffects.DAMAGE_BOOST, 1);
    public static final RegistryObject<Item> DYED_STAR_FLOWER_TEA_YELLOW = registerFlowerTea("dyed_star_flower_tea_yellow", MobEffects.ABSORPTION, 1);
    public static final RegistryObject<Item> DYED_STAR_FLOWER_TEA_BLUE = registerFlowerTea("dyed_star_flower_tea_blue", MobEffects.WATER_BREATHING, 0);
    public static final RegistryObject<Item> DYED_STAR_FLOWER_TEA_GREEN = registerFlowerTea("dyed_star_flower_tea_green", MobEffects.LUCK, 1);
    public static final RegistryObject<Item> DYED_STAR_FLOWER_TEA_CYAN = registerFlowerTea("dyed_star_flower_tea_cyan", MobEffects.DOLPHINS_GRACE, 0);
    public static final RegistryObject<Item> DYED_STAR_FLOWER_TEA_PURPLE = registerFlowerTea("dyed_star_flower_tea_purple", MobEffects.NIGHT_VISION, 0);

    // ---------------------------------------------------------------------
    // 附魔·星辰花茶：饱食度 / 饱和度 60 / 60，专属「星尘」维持 I 级；
    // 滋养 VI、饱和 XII，颜色专属效果统一提升到 VI 级。
    // 厨锅配方需加入普通花茶（同色）。
    // ---------------------------------------------------------------------
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_FLOWER_TEA_WHITE = registerEnchantedFlowerTea("enchanted_dyed_star_flower_tea_white", MobEffects.DAMAGE_RESISTANCE, 5);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_FLOWER_TEA_PINK = registerEnchantedFlowerTea("enchanted_dyed_star_flower_tea_pink", MobEffects.REGENERATION, 5);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_FLOWER_TEA_RED = registerEnchantedFlowerTea("enchanted_dyed_star_flower_tea_red", MobEffects.DAMAGE_BOOST, 5);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_FLOWER_TEA_YELLOW = registerEnchantedFlowerTea("enchanted_dyed_star_flower_tea_yellow", MobEffects.ABSORPTION, 5);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_FLOWER_TEA_BLUE = registerEnchantedFlowerTea("enchanted_dyed_star_flower_tea_blue", MobEffects.WATER_BREATHING, 5);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_FLOWER_TEA_GREEN = registerEnchantedFlowerTea("enchanted_dyed_star_flower_tea_green", MobEffects.LUCK, 5);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_FLOWER_TEA_CYAN = registerEnchantedFlowerTea("enchanted_dyed_star_flower_tea_cyan", MobEffects.DOLPHINS_GRACE, 5);
    public static final RegistryObject<Item> ENCHANTED_DYED_STAR_FLOWER_TEA_PURPLE = registerEnchantedFlowerTea("enchanted_dyed_star_flower_tea_purple", MobEffects.NIGHT_VISION, 5);

    // ---------------------------------------------------------------------
    // 星辰菜刀：功能与农夫乐事的菜刀完全一致（切菜板切割、收获、攻击、附魔）。
    // 复用农夫乐事的 KnifeItem（见 StarKnifeItem）；耐久 2200，攻击伤害 12.6（玩家基础 1 + 修饰符 11.6），攻速 -2.0。
    // 稀有度 EPIC，物品名显示为紫色；tooltip 追加一行灰斜体台词。
    // 通过锻造台升级：下界合金升级模板 + 钻石菜刀 + 对应染色之星。
    // 切菜板通过 forge:tools/knives / farmersdelight:tools/knives 标签识别。
    // ---------------------------------------------------------------------
    /**
     * 星辰菜刀的材质：耐久 2200，挖掘等级 / 速度 / 附魔性取下界合金档。
     * 攻击伤害单独由 {@link KnifeItem} 的修饰符给出（11.6），不再叠加材质加成。
     */
    private static final Tier STAR_KNIFE_TIER = new Tier() {
        @Override public int getUses() { return 2200; }
        @Override public float getSpeed() { return 9.0F; }
        @Override public float getAttackDamageBonus() { return 0.0F; }
        @Override public int getLevel() { return 4; }
        @Override public int getEnchantmentValue() { return 15; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.NETHERITE_INGOT); }
    };

    public static final RegistryObject<Item> STAR_KNIFE_WHITE = registerKnife("star_knife_white");
    public static final RegistryObject<Item> STAR_KNIFE_PINK = registerKnife("star_knife_pink");
    public static final RegistryObject<Item> STAR_KNIFE_RED = registerKnife("star_knife_red");
    public static final RegistryObject<Item> STAR_KNIFE_YELLOW = registerKnife("star_knife_yellow");
    public static final RegistryObject<Item> STAR_KNIFE_BLUE = registerKnife("star_knife_blue");
    public static final RegistryObject<Item> STAR_KNIFE_GREEN = registerKnife("star_knife_green");
    public static final RegistryObject<Item> STAR_KNIFE_CYAN = registerKnife("star_knife_cyan");
    public static final RegistryObject<Item> STAR_KNIFE_PURPLE = registerKnife("star_knife_purple");

    private static RegistryObject<Item> registerStar(String name) {
        return ITEMS.register(name, () -> new ColorfulMaterialItem(
                new Item.Properties()
                        .stacksTo(1)
                        .rarity(Rarity.EPIC)
                        .fireResistant(),
                STAR_DESC));
    }

    private static RegistryObject<Item> registerShard(String name) {
        return ITEMS.register(name, () -> new ColorfulMaterialItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.EPIC)
                        .fireResistant(),
                SHARD_DESC));
    }

    /**
     * 星辰菜刀：直接复用农夫乐事的 {@link KnifeItem}（自 {@link StarKnifeItem} 派生以追加台词）。
     * <p>行为（切菜板切割、收获、攻击、附魔）与农夫乐事的菜刀相同；
     * 材质用 {@link #STAR_KNIFE_TIER}（耐久 2200、下界合金档），
     * 攻击伤害修饰符 11.6 加上玩家基础 1 点，最终显示 12.6。</p>
     * <p>稀有度 {@link Rarity#EPIC}（紫色名字），tooltip 追加 {@link #STAR_KNIFE_DESC}。</p>
     */
    private static RegistryObject<Item> registerKnife(String name) {
        return ITEMS.register(name, () -> new StarKnifeItem(STAR_KNIFE_TIER, 11.6F, -2.0F,
                new Item.Properties().rarity(Rarity.EPIC),
                STAR_KNIFE_DESC));
    }

    /**
     * 星辰蛋糕：饱食度 40 + 饱和度 40（nutrition=40, saturationMod=0.5 → 实际饱和度 40）。
     * <p>共同附带滋养 V（amp 4）、生命回复 V（amp 4）与专属效果「安和」（每秒回复 5 点血量、受到伤害降低 20%），
     * 再叠加一种与星粉末相同的颜色专属效果（III 级，amp 2），全部持续 10:30（12600 tick）。
     * 厨锅制作，容器槽放蜂蜜瓶，一次产出 8 个（配方加的是整个染色之星）。</p>
     * <p>食用后还会清除任意一种负面效果（继承自蜂蜜的小特性，见 {@link StarCakeItem}）。</p>
     * <p>粉色蛋糕的颜色专属效果为生命提升 III（与共同的生命回复 V 不重复，正常叠加）。
     * 使用 {@link StarCakeItem} 以获得原版附魔光效（{@code isFoil}）。</p>
     */
    private static RegistryObject<Item> registerCake(String name, MobEffect colorEffect) {
        return ITEMS.register(name, () -> new StarCakeItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.RARE)
                        .food(buildCakeFood(colorEffect)),
                CAKE_DESC));
    }

    private static FoodProperties buildCakeFood(MobEffect colorEffect) {
        FoodProperties.Builder builder = new FoodProperties.Builder()
                .nutrition(40)
                .saturationMod(0.5F)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), CAKE_DURATION, 4), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, CAKE_DURATION, 4), 1.0F)
                .effect(() -> new MobEffectInstance(ModMobEffects.ANHE.get(), CAKE_DURATION, 0), 1.0F);
        // 若某颜色的颜色专属效果恰好是生命回复（与上面共同的生命回复重复）则不再叠加；当前没有颜色如此。
        if (colorEffect != MobEffects.REGENERATION) {
            builder.effect(() -> new MobEffectInstance(colorEffect, CAKE_DURATION, 2), 1.0F);
        }
        return builder.build();
    }

    /**
     * 星辰花茶：饱食度 30 / 饱和度 30（nutrition=30, saturationMod=0.5 → 实际饱和度 30）。
     * <p>共同附带滋养 II（amp 1）与专属效果「星尘」（攻击力 +20%、生命值上限 +20%、造成伤害 +35%，本物品授予 I 级），
     * 再叠加对应颜色的颜色专属效果（等级与基础星辰水原始等级一致：白/粉/红/黄/绿 II、蓝/青/紫 I），
     * 全部持续 5:30（6600 tick）。</p>
     * <p>满饱食度时也可饮用（{@code alwaysEat}）。</p>
     */
    private static RegistryObject<Item> registerFlowerTea(String name, MobEffect colorEffect, int colorAmplifier) {
        return ITEMS.register(name, () -> new StarFlowerTeaItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.EPIC)
                        .food(buildFlowerTeaFood(colorEffect, colorAmplifier)),
                FLOWER_TEA_DESC));
    }

    private static FoodProperties buildFlowerTeaFood(MobEffect colorEffect, int colorAmplifier) {
        return new FoodProperties.Builder()
                .nutrition(30)
                .saturationMod(0.5F)
                .alwaysEat()
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), FLOWER_TEA_DURATION, 1), 1.0F)
                .effect(() -> new MobEffectInstance(ModMobEffects.STARDUST.get(), FLOWER_TEA_DURATION, 0), 1.0F)
                .effect(() -> new MobEffectInstance(colorEffect, FLOWER_TEA_DURATION, colorAmplifier), 1.0F)
                .build();
    }

    /**
     * 附魔·星辰花茶：饱食度 / 饱和度 60 / 60。
     * <p>专属「星尘」维持 I 级；其余效果见 {@link #buildEnchantedFlowerTeaFood}。</p>
     * <p>满饱食度时也可饮用（{@code alwaysEat}）。</p>
     */
    private static RegistryObject<Item> registerEnchantedFlowerTea(String name, MobEffect colorEffect, int colorAmplifier) {
        return ITEMS.register(name, () -> new EnchantedStarFlowerTeaItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.EPIC)
                        .food(buildEnchantedFlowerTeaFood(colorEffect, colorAmplifier)),
                ENCHANTED_FLOWER_TEA_DESC));
    }

    /**
     * 附魔·星辰花茶：饱食度 / 饱和度 60 / 60。
     * <p>专属「星尘」维持 I 级（不再上调）；滋养 VI（amp 5）、饱和 XII（amp 11），
     * 颜色专属效果统一为 VI 级（amp 5，八色一致）。</p>
     * <p>原先低等级的滋养 I / 饱和 II 由上述两个高等级效果取代，不再重复叠加。</p>
     * <p>满饱食度时也可饮用（{@code alwaysEat}）。</p>
     */
    private static FoodProperties buildEnchantedFlowerTeaFood(MobEffect colorEffect, int colorAmplifier) {
        return new FoodProperties.Builder()
                .nutrition(60)
                .saturationMod(0.5F)
                .alwaysEat()
                .effect(() -> new MobEffectInstance(ModMobEffects.STARDUST.get(), FLOWER_TEA_DURATION, 0), 1.0F)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), FLOWER_TEA_DURATION, 5), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.SATURATION, FLOWER_TEA_DURATION, 11), 1.0F)
                .effect(() -> new MobEffectInstance(colorEffect, FLOWER_TEA_DURATION, colorAmplifier), 1.0F)
                .build();
    }

    /**
     * 星粉末：可食用副产物，最大堆叠 16，与染色之星碎片同级（EPIC），免疫火焰 / 岩浆，
     * 并带原版附魔光效（见 {@link StarPowderItem}）。
     * 3 点饥饿值 + 2 点饱和度（nutrition=3，saturationMod=1/3 → 实际饱和度 2），
     * 外带一种颜色专属效果（I 级），持续 10 秒。
     */
    private static RegistryObject<Item> registerPowder(String name, MobEffect colorEffect) {
        return ITEMS.register(name, () -> new StarPowderItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.EPIC)
                        .fireResistant()
                        .food(new FoodProperties.Builder()
                                .nutrition(3)
                                .saturationMod(1.0F / 3.0F)
                                .effect(() -> new MobEffectInstance(colorEffect, POWDER_DURATION, 0), 1.0F)
                                .build()),
                POWDER_DESC));
    }

    /**
     * 星辰水：20 饱食度 + 20 饱和度（nutrition=20, saturationMod=0.5 → 实际饱和度 20），
     * 共同附带滋养 I 与饱和 II，再叠加一种颜色专属效果；效果全部持续 5:30。
     * 满饱食度时也可饮用（{@code alwaysEat}）。
     */
    private static RegistryObject<Item> registerWater(String name, MobEffect colorEffect, int colorAmplifier) {
        return ITEMS.register(name, () -> new StarWaterItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.RARE)
                        .food(new FoodProperties.Builder()
                                .nutrition(20)
                                .saturationMod(0.5F)
                                .alwaysEat()
                                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), WATER_DURATION, 0), 1.0F)
                                .effect(() -> new MobEffectInstance(MobEffects.SATURATION, WATER_DURATION, 1), 1.0F)
                                .effect(() -> new MobEffectInstance(colorEffect, WATER_DURATION, colorAmplifier), 1.0F)
                                .build()),
                WATER_DESC));
    }

    /**
     * 附魔·星辰水：饱食度 50 + 饱和度 50（nutrition=50, saturationMod=0.5）。
     * <p>buff 等级在进阶版（滋养 II amp 1、饱和 IV amp 3）基础上再 ×4：滋养 VIII（amp 7）、
     * 饱和 XVI（amp 15）；生命提升 ×4 为 XXIV（amp 23）。</p>
     * <p>颜色专属效果回到各颜色原本的等级（不再统一为 V 级）：
     * 白/红 IV、蓝/青/紫 VIII、粉/黄/绿 XVI。</p>
     * <p>瞬间治疗 VIII（amp 7）、急迫 I（amp 0）维持不变。</p>
     * <p>额外附加：生命提升（非粉色）、瞬间治疗 VIII（amp 7）、急迫 I（amp 0）；
     * 除瞬间治疗外均持续 5:30（6600 tick）。</p>
     * <p>满饱食度时也可饮用（{@code alwaysEat}）。</p>
     * <p>粉色的颜色专属效果本身就是生命提升，与额外附加的生命提升重复；
     * 此时跳过额外的生命提升，只保留颜色专属的那一份。</p>
     */
    private static RegistryObject<Item> registerEnchantedWater(String name, MobEffect colorEffect, int colorAmplifier) {
        return ITEMS.register(name, () -> new EnchantedStarWaterItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.EPIC)
                        .food(buildEnchantedFood(colorEffect, colorAmplifier)),
                ENCHANTED_WATER_DESC));
    }

    private static FoodProperties buildEnchantedFood(MobEffect colorEffect, int colorAmplifier) {
        FoodProperties.Builder builder = new FoodProperties.Builder()
                .nutrition(50)
                .saturationMod(0.5F)
                .alwaysEat()
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), WATER_DURATION, 7), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.SATURATION, WATER_DURATION, 15), 1.0F)
                .effect(() -> new MobEffectInstance(colorEffect, WATER_DURATION, colorAmplifier), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.HEAL, 1, 7), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, WATER_DURATION, 0), 1.0F);
        // 粉色的颜色专属效果即生命提升，避免重复再叠加额外的生命提升。
        if (colorEffect != MobEffects.HEALTH_BOOST) {
            builder.effect(() -> new MobEffectInstance(MobEffects.HEALTH_BOOST, WATER_DURATION, 23), 1.0F);
        }
        return builder.build();
    }

    /**
     * 星辰苹果：饱食度 10 + 饱和度 10（nutrition=10, saturationMod=0.5 → 实际饱和度 10）。
     * <p>共同附带滋养 IV（amp 3）与一种颜色专属效果（II 级，amp 1），均持续 1:30（1800 tick）。</p>
     */
    private static RegistryObject<Item> registerApple(String name, MobEffect colorEffect) {
        return ITEMS.register(name, () -> new StarAppleItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.RARE)
                        .food(new FoodProperties.Builder()
                                .nutrition(10)
                                .saturationMod(0.5F)
                                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), APPLE_DURATION, 3), 1.0F)
                                .effect(() -> new MobEffectInstance(colorEffect, APPLE_DURATION, 1), 1.0F)
                                .build()),
                APPLE_DESC));
    }

    /**
     * 附魔·星辰苹果：星辰苹果的进阶版。
     * <p>基础 buff「等级」×2：滋养 IV→VIII（amp 7）、颜色专属 II→IV（amp 3）；
     * 红色例外：其颜色专属即力量 IV，与额外附加的力量 X 重复，故红色不再叠加颜色效果。</p>
     * <p>额外附加：瞬间治疗 X（amp 9）、村庄英雄 III（amp 2）、饱和 X（amp 9）、力量 X（amp 9）；
     * 除瞬间治疗外均持续 10:30（12600 tick）。</p>
     * <p>假设（需求未指明）：饱食度 / 饱和度沿用进阶版星辰水的放大策略取 50 / 50，
     * 与 {@code ENCHANTED_DYED_STAR_WATER} 保持一致；稀有度取 EPIC。</p>
     */
    private static RegistryObject<Item> registerEnchantedApple(String name, MobEffect colorEffect) {
        return ITEMS.register(name, () -> new EnchantedStarAppleItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.EPIC)
                        .food(buildEnchantedAppleFood(colorEffect)),
                ENCHANTED_APPLE_DESC));
    }

    private static FoodProperties buildEnchantedAppleFood(MobEffect colorEffect) {
        FoodProperties.Builder builder = new FoodProperties.Builder()
                .nutrition(50)
                .saturationMod(0.5F)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), ENCHANTED_APPLE_DURATION, 7), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.HEAL, 1, 9), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, ENCHANTED_APPLE_DURATION, 2), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.SATURATION, ENCHANTED_APPLE_DURATION, 9), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, ENCHANTED_APPLE_DURATION, 9), 1.0F);
        // 红色的颜色专属效果即力量 IV（amp 3），与额外附加的力量 X（amp 9）重复，故不再叠加该颜色效果。
        if (colorEffect != MobEffects.DAMAGE_BOOST) {
            builder.effect(() -> new MobEffectInstance(colorEffect, ENCHANTED_APPLE_DURATION, 3), 1.0F);
        }
        return builder.build();
    }

    /**
     * 星辰苹果片：饱食度与效果持续时间均为整颗星辰苹果的 1/4
     * （nutrition 10→2，效果 1800→450 tick），叠加保留原等级。
     */
    private static RegistryObject<Item> registerAppleSlice(String name, MobEffect colorEffect) {
        return ITEMS.register(name, () -> new StarAppleItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.RARE)
                        .food(new FoodProperties.Builder()
                                .nutrition(2)
                                .saturationMod(0.5F)
                                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), APPLE_SLICE_DURATION, 3), 1.0F)
                                .effect(() -> new MobEffectInstance(colorEffect, APPLE_SLICE_DURATION, 1), 1.0F)
                                .build()),
                APPLE_SLICE_DESC));
    }

    /**
     * 附魔·星辰苹果片：饱食度与效果持续时间均为整颗附魔·星辰苹果的 1/4
     * （nutrition 50→12，效果 12600→3150 tick），效果等级与原版一致。
     */
    private static RegistryObject<Item> registerEnchantedAppleSlice(String name, MobEffect colorEffect) {
        return ITEMS.register(name, () -> new EnchantedStarAppleItem(
                new Item.Properties()
                        .stacksTo(16)
                        .rarity(Rarity.EPIC)
                        .food(buildEnchantedAppleSliceFood(colorEffect)),
                ENCHANTED_APPLE_SLICE_DESC));
    }

    private static FoodProperties buildEnchantedAppleSliceFood(MobEffect colorEffect) {
        FoodProperties.Builder builder = new FoodProperties.Builder()
                .nutrition(12)
                .saturationMod(0.5F)
                .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), ENCHANTED_APPLE_SLICE_DURATION, 7), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.HEAL, 1, 9), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, ENCHANTED_APPLE_SLICE_DURATION, 2), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.SATURATION, ENCHANTED_APPLE_SLICE_DURATION, 9), 1.0F)
                .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, ENCHANTED_APPLE_SLICE_DURATION, 9), 1.0F);
        // 与附魔·星辰苹果一致：红色颜色专属即力量，与额外力量 X 重复，故不再叠加。
        if (colorEffect != MobEffects.DAMAGE_BOOST) {
            builder.effect(() -> new MobEffectInstance(colorEffect, ENCHANTED_APPLE_SLICE_DURATION, 3), 1.0F);
        }
        return builder.build();
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
