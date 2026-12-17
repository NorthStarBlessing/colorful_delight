package cn.autoforged.colorful_delight_1791606760.enchantment;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;

/**
 * 「星芒」：最高 1 级，可附在剑类 / 三叉戟 / 斧头 / 弓 / 弩上时触发三个专属效果。
 *
 * <p>触发逻辑不在附魔本身：</p>
 * <ul>
 *   <li>手持时给「闪耀之星」「霜响」——{@link cn.autoforged.colorful_delight_1791606760.effect.ShiningStarHandler}；</li>
 *   <li>命中目标时挂「双鸢花」并结算额外魔法伤害——{@link cn.autoforged.colorful_delight_1791606760.effect.StarlightCombatHandler}；</li>
 *   <li>判定入口统一走 {@link cn.autoforged.colorful_delight_1791606760.effect.StarlightSupport}。</li>
 * </ul>
 *
 * <p>获取途径：不生成在附魔台（{@link #isDiscoverable()} 为 false、
 * {@link #canApplyAtEnchantingTable} 为 false），只在击杀凋灵时 5% 掉一本 1 级附魔书
 * （{@link StarlightDropHandler}），再用铁砧敲到武器上。</p>
 *
 * <p>分类用原版 {@link EnchantmentCategory#BREAKABLE}（只作为兜底占位），
 * 真正允许的物品由 {@link #canEnchant} 白名单决定：不使用
 * {@code EnchantmentCategory.create(...)}，避免依赖 Forge 的枚举扩展转换。</p>
 */
public class StarlightEnchantment extends Enchantment {

    public StarlightEnchantment() {
        super(Rarity.VERY_RARE, EnchantmentCategory.BREAKABLE,
                new EquipmentSlot[]{EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND});
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }

    @Override
    public int getMinCost(int level) {
        return 1;
    }

    @Override
    public int getMaxCost(int level) {
        return 50;
    }

    @Override
    public boolean isTreasureOnly() {
        return false;
    }

    /** 不进附魔台随机池。 */
    @Override
    public boolean isDiscoverable() {
        return false;
    }

    @Override
    public boolean isTradeable() {
        return false;
    }

    @Override
    public boolean isAllowedOnBooks() {
        return true;
    }

    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack) {
        return false;
    }

    /** 白名单：剑 / 斧 / 三叉戟 / 弓 / 弩（不含菜刀，菜刀本来就自带三个效果）。 */
    @Override
    public boolean canEnchant(ItemStack stack) {
        return isSupported(stack.getItem());
    }

    public static boolean isSupported(Item item) {
        return item instanceof SwordItem
                || item instanceof AxeItem
                || item instanceof TridentItem
                || item instanceof BowItem
                || item instanceof CrossbowItem;
    }
}
