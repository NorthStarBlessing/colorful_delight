package cn.autoforged.colorful_delight_1791606760.effect;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 「安和」的减伤部分：持有该效果时受到的伤害降低 20%。
 *
 * <p>每秒回血由 {@link AnHeEffect#applyEffectTick} 自己完成；减伤没有对应的
 * {@code MobEffect} 钩子，只能监听 {@code LivingHurtEvent} 统一乘 0.8。</p>
 *
 * <p>效果本身不随等级变化（回血量与减伤比例都是固定值），模组也只授予 I 级，
 * 因此不需要每 tick 扫描实体做等级封顶。</p>
 */
@Mod.EventBusSubscriber(modid = ColorfulDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AnHeEffectHandler {

    private static final float DAMAGE_MULTIPLIER = 0.8F;

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.hasEffect(ModMobEffects.ANHE.get())) {
            event.setAmount(event.getAmount() * DAMAGE_MULTIPLIER);
        }
    }
}
