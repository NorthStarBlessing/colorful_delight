package cn.autoforged.colorful_delight_1791606760.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

/**
 * 「安和」：星辰蛋糕专属正面效果。
 *
 * <p>每秒回复 5 点血量（每 20 tick 治疗 5 点），并使受到的伤害降低 20%
 * （减伤部分由 {@link AnHeEffectHandler} 监听 {@code LivingHurtEvent} 实现）。</p>
 */
public class AnHeEffect extends MobEffect {

    /** 青色的星辰蛋糕图标对应的代表色（青色）。 */
    private static final int COLOR = 0x00E5FF;

    public AnHeEffect() {
        super(MobEffectCategory.BENEFICIAL, COLOR);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return duration % 20 == 0;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level().isClientSide && entity.getHealth() < entity.getMaxHealth()) {
            entity.heal(5.0F);
        }
    }
}
