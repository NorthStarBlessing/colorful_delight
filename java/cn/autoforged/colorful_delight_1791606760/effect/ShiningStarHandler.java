package cn.autoforged.colorful_delight_1791606760.effect;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 「闪耀之星」的成长：手持星芒武器 / 星辰菜刀时，每秒 +1% 生命上限与攻击力，最高 +40%。
 *
 * <p>实现方式：</p>
 * <ul>
 *   <li>效果本身只当图标（1 级、隐藏粒子），持续时间每 20 tick 续到 60 tick；</li>
 *   <li>层数记在 {@link #STACKS}（玩家 UUID → 已叠加秒数），用两个瞬态属性修饰符
 *       （生命上限、攻击力，均为 MULTIPLY_TOTAL）按 {@code 0.01 × 层数} 实时改写；</li>
 *   <li>松手 / 收回副手后，下一次 tick 就把两个效果和修饰符一起摘掉，层数清零，
 *       生命上限降回去时把当前血量压到新上限，避免留下超量治疗。</li>
 * </ul>
 *
 * <p>为什么不用 {@code MobEffect#addAttributeModifier}：那套修饰符在注册时写死，
 * 只会按 amplifier 线性放大，没法做到「每秒 +1%」这种逐秒递增；而且把 amplifier
 * 当成秒数会让 HUD 上显示「闪耀之星 40」。</p>
 */
@Mod.EventBusSubscriber(modid = ColorfulDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ShiningStarHandler {

    /** 生命上限修饰符的固定 UUID（mod 内唯一、跨存档稳定）。 */
    private static final UUID MAX_HEALTH_ID = UUID.fromString("6f1d2c3a-9b7e-4c58-8a11-2d3e4f5a6b7c");
    /** 攻击力修饰符的固定 UUID。 */
    private static final UUID ATTACK_DAMAGE_ID = UUID.fromString("9a8b7c6d-5e4f-4321-9abc-def012345678");

    /** 叠加上限：40 秒 = +40%。 */
    private static final int MAX_STACKS = 40;
    /** 每层 1%。 */
    private static final double STEP = 0.01D;
    /** 每秒结算一次。 */
    private static final int TICK_INTERVAL = 20;
    /** 效果续期时长（tick），比结算间隔长，保证不闪断。 */
    private static final int EFFECT_DURATION = 60;

    /** 玩家 UUID → 已叠加的秒数。 */
    private static final Map<UUID, Integer> STACKS = new HashMap<>();

    private ShiningStarHandler() {
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Player player = event.player;
        if (player.level().isClientSide) {
            return;
        }

        if (!StarlightSupport.isWielding(player)) {
            reset(player);
            return;
        }
        if (player.tickCount % TICK_INTERVAL != 0) {
            return;
        }

        // 被牛奶 / 指令清掉之后从 1% 重新累积，而不是接着上次的层数
        if (!player.hasEffect(ModMobEffects.SHINING_STAR.get())) {
            STACKS.remove(player.getUUID());
            applyModifiers(player, 0);
        }
        refresh(player, ModMobEffects.SHINING_STAR.get());
        refresh(player, ModMobEffects.FROST_ECHO.get());

        int current = STACKS.getOrDefault(player.getUUID(), 0);
        if (current < MAX_STACKS) {
            int next = current + 1;
            STACKS.put(player.getUUID(), next);
            applyModifiers(player, next);
        }
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof Player player) {
            STACKS.remove(player.getUUID());
        }
    }

    @SubscribeEvent
    public static void onPlayerLoggedOut(PlayerEvent.PlayerLoggedOutEvent event) {
        STACKS.remove(event.getEntity().getUUID());
    }

    /** 摘掉效果与修饰符，层数清零，并把当前血量压回新上限。 */
    private static void reset(Player player) {
        boolean hadEffect = player.hasEffect(ModMobEffects.SHINING_STAR.get())
                || player.hasEffect(ModMobEffects.FROST_ECHO.get());
        boolean hadStacks = STACKS.remove(player.getUUID()) != null;
        if (!hadEffect && !hadStacks) {
            return;
        }
        player.removeEffect(ModMobEffects.SHINING_STAR.get());
        player.removeEffect(ModMobEffects.FROST_ECHO.get());
        applyModifiers(player, 0);
    }

    /** 把两个效果续到 {@link #EFFECT_DURATION} tick（快到期才续，减少同步包）。 */
    private static void refresh(Player player, MobEffect effect) {
        MobEffectInstance instance = player.getEffect(effect);
        if (instance == null || instance.getDuration() < EFFECT_DURATION - TICK_INTERVAL) {
            player.addEffect(new MobEffectInstance(effect, EFFECT_DURATION, 0, false, false, true));
        }
    }

    /** 按层数改写两个瞬态修饰符；层数为 0 时只做移除。 */
    private static void applyModifiers(Player player, int stacks) {
        double amount = STEP * stacks;
        AttributeInstance maxHealth = player.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth != null) {
            maxHealth.removeModifier(MAX_HEALTH_ID);
            if (stacks > 0) {
                maxHealth.addTransientModifier(new AttributeModifier(MAX_HEALTH_ID,
                        "starlight_max_health", amount, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
        AttributeInstance attackDamage = player.getAttribute(Attributes.ATTACK_DAMAGE);
        if (attackDamage != null) {
            attackDamage.removeModifier(ATTACK_DAMAGE_ID);
            if (stacks > 0) {
                attackDamage.addTransientModifier(new AttributeModifier(ATTACK_DAMAGE_ID,
                        "starlight_attack_damage", amount, AttributeModifier.Operation.MULTIPLY_TOTAL));
            }
        }
        // 生命上限降回去之后，当前血量可能还停在高位，压回新上限
        float maxHealthNow = player.getMaxHealth();
        if (player.getHealth() > maxHealthNow) {
            player.setHealth(maxHealthNow);
        }
    }
}
