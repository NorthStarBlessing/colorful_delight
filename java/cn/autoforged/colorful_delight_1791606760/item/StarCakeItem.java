package cn.autoforged.colorful_delight_1791606760.item;

import java.util.List;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * 星辰蛋糕：因配方加入了蜂蜜，食用后带有蜂蜜的小特性——清除任意一种负面效果。
 *
 * <p>沿用 {@link EnchantedStarAppleItem} 的附魔光效与 tooltip，仅在
 * {@link #finishUsingItem} 时额外随机移除一个负面效果。</p>
 */
public class StarCakeItem extends EnchantedStarAppleItem {

    public StarCakeItem(Properties properties, String descriptionKey) {
        super(properties, descriptionKey);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide) {
            List<MobEffect> harmfulEffects = entity.getActiveEffects().stream()
                    .map(MobEffectInstance::getEffect)
                    .filter(effect -> effect.getCategory() == MobEffectCategory.HARMFUL)
                    .toList();
            if (!harmfulEffects.isEmpty()) {
                MobEffect chosen = harmfulEffects.get(level.random.nextInt(harmfulEffects.size()));
                entity.removeEffect(chosen);
            }
        }
        return result;
    }
}
