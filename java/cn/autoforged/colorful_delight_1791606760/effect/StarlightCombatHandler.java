package cn.autoforged.colorful_delight_1791606760.effect;

import java.util.ArrayList;
import java.util.List;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.CriticalHitEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 星芒 / 星辰菜刀的战斗结算：双鸢花（挂目标 + 三项数值）、闪耀之星（伤害 +12%）、霜响（额外魔法伤害）。
 *
 * <p>时序说明（对应 {@code LivingEntity} 的实际调用链）：</p>
 * <ol>
 *   <li>{@code LivingHurtEvent} 在护甲减伤之前触发 —— 双鸢花的「受到伤害 +24%」「造成伤害 -16%」放这里；</li>
 *   <li>{@code CriticalHitEvent} 只在玩家攻击时触发 —— 双鸢花的「受到暴击伤害 +45%」改 damageModifier；</li>
 *   <li>{@code LivingDamageEvent} 在护甲 / 保护结算之后、扣血之前触发 —— 挂双鸢花、排队霜响的额外伤害。</li>
 * </ol>
 *
 * <p>霜响为什么不在 {@code LivingDamageEvent} 里直接 {@code target.hurt(...)}：</p>
 * <ul>
 *   <li>同一次受击里调用 {@code hurt()} 会撞上 10 tick 无敌帧，
 *       {@code amount <= lastHurt} 时原版直接返回 false，8% 的额外伤害会被吞掉；</li>
 *   <li>嵌套 {@code hurt()} 若把目标打死，内层会调用 {@code die()}，
 *       外层 {@code hurt()} 回到函数尾部再看到「已死亡」又会调用一次 {@code die()}，战利品会翻倍。</li>
 * </ul>
 * <p>所以额外伤害在 {@link #onServerTick} 里、下一个服务端 tick 的顶层执行，
 * 施加前把无敌帧清零，保证这一段的 8% 完整生效。</p>
 */
@Mod.EventBusSubscriber(modid = ColorfulDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class StarlightCombatHandler {

    /** 双鸢花：受到伤害 +24%。 */
    private static final float DOUBLE_IRIS_DAMAGE_TAKEN = 1.24F;
    /** 双鸢花：造成伤害 -16%。 */
    private static final float DOUBLE_IRIS_DAMAGE_DEALT = 0.84F;
    /** 双鸢花：受到暴击伤害 +45%。 */
    private static final float DOUBLE_IRIS_CRIT_TAKEN = 1.45F;
    /** 双鸢花持续 1 分 35 秒。 */
    private static final int DOUBLE_IRIS_DURATION = 95 * 20;
    /** 闪耀之星：每次造成伤害额外 +12%（按最终伤害计，不再过一遍护甲）。 */
    private static final float SHINING_STAR_EXTRA_DAMAGE = 0.12F;
    /** 霜响：自身当前生命值的 8%。 */
    private static final float FROST_ECHO_HEALTH_RATIO = 0.08F;

    /** 待结算的霜响伤害（下一个服务端 tick 顶层执行）。 */
    private static final List<PendingEcho> PENDING_ECHOES = new ArrayList<>();

    private StarlightCombatHandler() {
    }

    /** 一次待结算的霜响伤害。 */
    private record PendingEcho(LivingEntity target, DamageSource source, float amount) {
    }

    // ------------------------------------------------------------------ 双鸢花

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        LivingEntity target = event.getEntity();
        if (target.level().isClientSide) {
            return;
        }
        // 目标身上的双鸢花：受到的伤害 +24%
        if (target.hasEffect(ModMobEffects.DOUBLE_IRIS.get())) {
            event.setAmount(event.getAmount() * DOUBLE_IRIS_DAMAGE_TAKEN);
        }
        // 施加者身上的双鸢花：造成的伤害 -16%（自伤不套这一条）
        Entity attacker = event.getSource().getEntity();
        if (attacker instanceof LivingEntity living && living != target
                && living.hasEffect(ModMobEffects.DOUBLE_IRIS.get())) {
            event.setAmount(event.getAmount() * DOUBLE_IRIS_DAMAGE_DEALT);
        }
    }

    @SubscribeEvent
    public static void onCriticalHit(CriticalHitEvent event) {
        // Forge 每次玩家攻击都会发这个事件，只有 vanillaCritical 才是真正的暴击
        if (!event.isVanillaCritical()) {
            return;
        }
        if (event.getTarget() instanceof LivingEntity target
                && target.hasEffect(ModMobEffects.DOUBLE_IRIS.get())) {
            event.setDamageModifier(event.getDamageModifier() * DOUBLE_IRIS_CRIT_TAKEN);
        }
    }

    // ------------------------------------------------------------- 挂双鸢花 / 霜响

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        LivingEntity target = event.getEntity();
        if (target.level().isClientSide) {
            return;
        }
        DamageSource source = event.getSource();
        // 霜响自己造成的魔法伤害：不要递归，也不要再挂一次双鸢花
        if (source.is(DamageTypes.MAGIC)) {
            return;
        }
        Entity attackerEntity = source.getEntity();
        if (!(attackerEntity instanceof LivingEntity attacker) || attacker == target) {
            return;
        }
        if (!StarlightSupport.isWielding(attacker)) {
            return;
        }

        // 闪耀之星：每次造成伤害时额外 +12%（加在最终伤害上，属性是「当前伤害」）
        if (attacker.hasEffect(ModMobEffects.SHINING_STAR.get())) {
            event.setAmount(event.getAmount() * (1.0F + SHINING_STAR_EXTRA_DAMAGE));
        }

        // 双鸢花：目标身上没有才挂，持续时间固定、不刷新
        if (!target.hasEffect(ModMobEffects.DOUBLE_IRIS.get())) {
            target.addEffect(new MobEffectInstance(ModMobEffects.DOUBLE_IRIS.get(),
                    DOUBLE_IRIS_DURATION, 0, false, true, true), attacker);
        }

        // 霜响：8% 自身当前生命值的魔法伤害，延迟到下一 tick 顶层结算
        if (attacker.hasEffect(ModMobEffects.FROST_ECHO.get()) && !target.isDeadOrDying()) {
            float bonus = attacker.getHealth() * FROST_ECHO_HEALTH_RATIO;
            if (bonus > 0.0F) {
                PENDING_ECHOES.add(new PendingEcho(target, frostEchoSource(attacker), bonus));
            }
        }
    }

    // ------------------------------------------------------------- 霜响延迟结算

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || PENDING_ECHOES.isEmpty()) {
            return;
        }
        List<PendingEcho> pending = new ArrayList<>(PENDING_ECHOES);
        PENDING_ECHOES.clear();
        for (PendingEcho echo : pending) {
            LivingEntity target = echo.target();
            if (target.isRemoved() || target.isDeadOrDying()) {
                continue;
            }
            // 清掉上一次受击留下的无敌帧，避免 8% 被原版「最大受击」规则吞掉
            target.invulnerableTime = 0;
            target.hurt(echo.source(), echo.amount());
        }
    }

    /** 霜响的伤害来源：魔法伤害，施加者记为攻击者（击杀 / 战利品归因正常）。 */
    private static DamageSource frostEchoSource(LivingEntity attacker) {
        Holder<DamageType> type = attacker.level().registryAccess()
                .registryOrThrow(Registries.DAMAGE_TYPE)
                .getHolderOrThrow(DamageTypes.MAGIC);
        return new DamageSource(type, attacker);
    }
}
