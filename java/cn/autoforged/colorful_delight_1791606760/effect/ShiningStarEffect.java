package cn.autoforged.colorful_delight_1791606760.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * 「闪耀之星」：手持星芒武器 / 星辰菜刀时给予的正面效果。
 *
 * <p>两段效果：</p>
 * <ul>
 *   <li>每次造成伤害时额外造成「当前伤害 12%」的伤害（{@link StarlightCombatHandler} 在
 *       {@code LivingDamageEvent} 里乘 1.12）；</li>
 *   <li>每秒 +1% 生命上限与攻击力、最高 +40% —— 需要动态改属性，
 *       由 {@link ShiningStarHandler} 用瞬态修饰符维护（这里只负责注册与图标 / 分类，
 *       不在 {@code MobEffect} 上写死属性修饰符，否则没法逐秒递增）。</li>
 * </ul>
 */
public class ShiningStarEffect extends MobEffect {

    /** 青色系，和「星粉末·青」图标一致。 */
    private static final int COLOR = 0x7FE8D8;

    public ShiningStarEffect() {
        super(MobEffectCategory.BENEFICIAL, COLOR);
    }
}
