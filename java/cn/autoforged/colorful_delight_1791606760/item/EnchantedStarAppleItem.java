package cn.autoforged.colorful_delight_1791606760.item;

import net.minecraft.world.item.ItemStack;

/**
 * 附魔·星辰苹果：星辰苹果的进阶版。
 *
 * <p>复用基础版星辰苹果的全部食用逻辑（见 {@link StarAppleItem}），唯一的区别是
 * {@link #isFoil(ItemStack)} 恒返回 true，从而让物品贴图带上原版的附魔光效
 * （{@code ItemStack#hasFoil()} → 渲染 glint）。</p>
 */
public class EnchantedStarAppleItem extends StarAppleItem {

    public EnchantedStarAppleItem(Properties properties, String descriptionKey) {
        super(properties, descriptionKey);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
