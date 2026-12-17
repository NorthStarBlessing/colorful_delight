package cn.autoforged.colorful_delight_1791606760.item;

import net.minecraft.world.item.ItemStack;

/**
 * 附魔·星辰花茶：星辰花茶的进阶版。
 *
 * <p>复用基础版的全部饮用逻辑（见 {@link StarFlowerTeaItem}），唯一区别是
 * {@link #isFoil(ItemStack)} 恒返回 true，从而带原版附魔光效。</p>
 */
public class EnchantedStarFlowerTeaItem extends StarFlowerTeaItem {

    public EnchantedStarFlowerTeaItem(Properties properties, String descriptionKey) {
        super(properties, descriptionKey);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
