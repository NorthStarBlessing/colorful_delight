package cn.autoforged.colorful_delight_1791606760.effect;

import cn.autoforged.colorful_delight_1791606760.enchantment.ModEnchantments;
import cn.autoforged.colorful_delight_1791606760.item.StarKnifeItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

/**
 * 「星芒」判定工具。
 *
 * <p>两来源等价：</p>
 * <ul>
 *   <li>星辰菜刀（{@link StarKnifeItem}）自带全部三个效果，不需要附魔；</li>
 *   <li>剑 / 三叉戟 / 斧 / 弓 / 弩 需要带 1 级「星芒」附魔（{@link ModEnchantments#STARLIGHT}）。</li>
 * </ul>
 *
 * <p>主手或副手任意一件满足即可，和原版「手持」的判定口径一致。</p>
 */
public final class StarlightSupport {

    private StarlightSupport() {
    }

    /** 单件物品是否带星芒（星辰菜刀视作自带）。 */
    public static boolean isStarlight(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        if (stack.getItem() instanceof StarKnifeItem) {
            return true;
        }
        return EnchantmentHelper.getItemEnchantmentLevel(ModEnchantments.STARLIGHT.get(), stack) > 0;
    }

    /** 主手或副手是否有一件带星芒。 */
    public static boolean isWielding(LivingEntity entity) {
        return isStarlight(entity.getMainHandItem()) || isStarlight(entity.getOffhandItem());
    }
}
