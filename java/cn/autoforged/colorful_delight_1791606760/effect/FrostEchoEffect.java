package cn.autoforged.colorful_delight_1791606760.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * 「霜响」：手持星芒武器 / 星辰菜刀时给予的正面效果。
 *
 * <p>造成伤害时额外附带一段「自身当前生命值 8%」的魔法伤害，
 * 由 {@link StarlightCombatHandler} 监听 {@code LivingDamageEvent} 实现。</p>
 */
public class FrostEchoEffect extends MobEffect {

    /** 青色系，和「星辰菜刀·青」图标一致。 */
    private static final int COLOR = 0x9FE8FF;

    public FrostEchoEffect() {
        super(MobEffectCategory.BENEFICIAL, COLOR);
    }
}
