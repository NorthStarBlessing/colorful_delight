package cn.autoforged.colorful_delight_1791606760.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * 「双鸢花」：手持星芒武器 / 星辰菜刀命中目标后，挂在<b>目标</b>身上的减益，固定 1:35（1900 tick）。
 *
 * <p>效果本身不挂属性修饰符，三项数值全部由 {@link StarlightCombatHandler} 在事件里结算：</p>
 * <ul>
 *   <li>受到伤害 +24%（{@code LivingHurtEvent}，乘在目标身上）；</li>
 *   <li>造成伤害 -16%（{@code LivingHurtEvent}，按伤害来源的施加者判断）；</li>
 *   <li>受到暴击伤害 +45%（{@code CriticalHitEvent}，只认原版暴击）。</li>
 * </ul>
 *
 * <p>同一目标身上已经有时不再续时长，也就是「效果结束后才能挂上下一次」，
 * 判断写在 {@link StarlightCombatHandler#onLivingDamage} 里。</p>
 */
public class DoubleIrisEffect extends MobEffect {

    /** 青色系，和「染色之星·青」图标一致。 */
    private static final int COLOR = 0x2ED3E8;

    public DoubleIrisEffect() {
        super(MobEffectCategory.HARMFUL, COLOR);
    }
}
