package cn.autoforged.colorful_delight_1791606760.effect;

import java.util.UUID;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * 「星尘」：星辰花茶的专属正面效果。
 *
 * <p>攻击力 +20%、生命值上限 +20%（通过属性修饰符实现）；
 * 造成的伤害提高 35%（{@code MobEffect} 没有对应钩子，由 {@link StardustEffectHandler}
 * 监听 {@code LivingHurtEvent} 实现）。</p>
 *
 * <p>加成不随等级膨胀：{@link #getAttributeModifierValue} 固定返回修饰符本身的数值，
 * 而模组自身只会授予 I 级，因此不需要再额外做「把高等级压回 I 级」的每 tick 修正。</p>
 *
 * <p>生命上限回落时（效果结束 / 被清除 / 被牛奶解掉），用
 * {@link #removeAttributeModifiers} 把当前生命值压回新的上限。原版只在
 * {@code setHealth} 里向「当前上限」取最小值，上限降低时不会主动回收超出的血量，
 * 否则会留下「上限已经降回去、血却还是加成后的量」的超量治疗。</p>
 */
public class StardustEffect extends MobEffect {

    /** 攻击力 / 生命值上限属性修饰符的固定 UUID（mod 内唯一、跨存档稳定）。 */
    private static final UUID ATTACK_DAMAGE_UUID = UUID.fromString("8a1f2c1e-4b7a-4c3d-9f60-2a1b3c4d5e6f");
    private static final UUID MAX_HEALTH_UUID = UUID.fromString("1c2d3e4f-5a6b-4c7d-8e9f-0a1b2c3d4e5f");

    private static final int COLOR = 0xFFD54F;

    public StardustEffect() {
        super(MobEffectCategory.BENEFICIAL, COLOR);
        this.addAttributeModifier(Attributes.ATTACK_DAMAGE, ATTACK_DAMAGE_UUID.toString(),
                0.2D, AttributeModifier.Operation.MULTIPLY_TOTAL);
        this.addAttributeModifier(Attributes.MAX_HEALTH, MAX_HEALTH_UUID.toString(),
                0.2D, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    /**
     * 摘掉属性修饰符之后，再把超出新上限的生命值压回去。
     * <p>原版 {@code MobEffect#removeAttributeModifiers} 只负责删修饰符，
     * 生命上限随之降低，但实体当前血量不会自动减少；这里补上这一步。</p>
     */
    @Override
    public void removeAttributeModifiers(LivingEntity entity, AttributeMap attributes, int amplifier) {
        super.removeAttributeModifiers(entity, attributes, amplifier);
        float maxHealth = entity.getMaxHealth();
        if (entity.getHealth() > maxHealth) {
            entity.setHealth(maxHealth);
        }
    }

    /**
     * 属性加成固定为修饰符自身的数值，不随 amplifier 放大。
     * <p>原版实现是 {@code amount * (amplifier + 1)}，配合模组只发 I 级本来也没问题，
     * 但固定下来后即使被命令 / 其他模组授予更高等级，加成的量也不会失控。</p>
     */
    @Override
    public double getAttributeModifierValue(int amplifier, AttributeModifier modifier) {
        return modifier.getAmount();
    }
}
