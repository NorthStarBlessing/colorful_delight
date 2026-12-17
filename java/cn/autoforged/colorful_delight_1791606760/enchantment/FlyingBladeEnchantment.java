package cn.autoforged.colorful_delight_1791606760.enchantment;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;

/**
 * 「飞刃」：让剑 / 斧也能像星辰菜刀一样右键投掷，最高 1 级。
 *
 * <p>投掷逻辑在 {@link cn.autoforged.colorful_delight_1791606760.item.BladeThrowHandler}，
 * 投出去的实体是 {@link cn.autoforged.colorful_delight_1791606760.entity.ThrownBlade}。</p>
 *
 * <p>获取：</p>
 * <ul>
 *   <li>附魔台：{@link #getMinCost}/{@link #getMaxCost} 定在 20~30，
 *       所以 15 书架（30 级、第 3 格）时能出；</li>
 *   <li>流浪商人：{@link FlyingBladeTrades} 每次生成交易时 30% 概率卖这本附魔书。</li>
 * </ul>
 *
 * <p>分类沿用 {@link EnchantmentCategory#BREAKABLE} 作为占位，真正允许的物品由
 * {@link #canEnchant} 决定（剑 / 斧），附魔台判定也重写成同一个白名单。</p>
 */
public class FlyingBladeEnchantment extends Enchantment {

    public FlyingBladeEnchantment() {
        super(Rarity.RARE, EnchantmentCategory.BREAKABLE,
                new EquipmentSlot[]{EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND});
    }

    @Override
    public int getMaxLevel() {
        return 1;
    }

    /** 附魔台成本下限 20：30 级（第 3 格）必在可达区间内。 */
    @Override
    public int getMinCost(int level) {
        return 20;
    }

    @Override
    public int getMaxCost(int level) {
        return 30;
    }

    @Override
    public boolean isTreasureOnly() {
        return false;
    }

    @Override
    public boolean isDiscoverable() {
        return true;
    }

    @Override
    public boolean isTradeable() {
        return true;
    }

    @Override
    public boolean isAllowedOnBooks() {
        return true;
    }

    /** 附魔台只给剑 / 斧（默认实现会按 BREAKABLE 放行所有可损坏物品，必须覆盖）。 */
    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack) {
        return canEnchant(stack);
    }

    @Override
    public boolean canEnchant(ItemStack stack) {
        return isSupported(stack.getItem());
    }

    public static boolean isSupported(Item item) {
        return item instanceof SwordItem || item instanceof AxeItem;
    }
}
