package cn.autoforged.colorful_delight_1791606760.effect;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 「星尘」的伤害增益：持有该效果时造成的伤害提高 35%。
 *
 * <p>{@code MobEffect} 没有「造成伤害」的钩子，因此监听 {@code LivingHurtEvent}，
 * 检查伤害来源的施加者是否持有「星尘」，持有则把本次伤害乘 1.35。</p>
 *
 * <p>属性的部分（攻击力 +20%、生命上限 +20%）由 {@link StardustEffect} 自己处理，
 * 不需要每 tick 扫描实体。</p>
 */
@Mod.EventBusSubscriber(modid = ColorfulDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class StardustEffectHandler {

    private static final float OUTGOING_DAMAGE_MULTIPLIER = 1.35F;

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        Entity attacker = event.getSource().getEntity();
        if (attacker instanceof LivingEntity living) {
            if (living.hasEffect(ModMobEffects.STARDUST.get())) {
                event.setAmount(event.getAmount() * OUTGOING_DAMAGE_MULTIPLIER);
            }
        }
    }
}
