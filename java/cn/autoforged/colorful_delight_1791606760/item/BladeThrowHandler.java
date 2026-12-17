package cn.autoforged.colorful_delight_1791606760.item;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import cn.autoforged.colorful_delight_1791606760.enchantment.ModEnchantments;
import cn.autoforged.colorful_delight_1791606760.entity.ThrownBlade;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 「飞刃」投掷：右键把武器以物品形态扔出去。
 *
 * <p>可投掷对象：星辰菜刀（自带）或带「飞刃」附魔的剑 / 斧。</p>
 *
 * <ul>
 *   <li>投出去的是临时投影 —— 武器本体留在手上，每次投掷扣 1 点耐久；</li>
 *   <li>冷却 0.5 秒（10 tick），挂在物品冷却上；</li>
 *   <li>剩余耐久只剩 1 时不允许投掷，避免把最后一点耐久扔碎；</li>
 *   <li>创造模式由 {@code hurtAndBreak} 自己跳过扣耐久，冷却照常。</li>
 * </ul>
 *
 * <p>不用 {@code Item#use} 是因为剑 / 斧是原版物品，没法逐个改；
 * {@code RightClickItem} 能统一拦截，且不和方块交互打架（对方块右键成功时原版不会走 item use）。</p>
 */
@Mod.EventBusSubscriber(modid = ColorfulDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class BladeThrowHandler {

    /** 0.5 秒冷却 = 10 tick。 */
    private static final int COOLDOWN_TICKS = 10;
    /** 投掷初速度，和雪球 / 三叉戟接近。 */
    private static final float THROW_VELOCITY = 1.5F;
    private static final float THROW_INACCURACY = 1.0F;

    private BladeThrowHandler() {
    }

    @SubscribeEvent
    public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        ItemStack stack = event.getItemStack();
        if (!isThrowable(stack)) {
            return;
        }
        // 冷却中：不拦截，交给原版继续处理（右键本该有的行为不受影响）
        if (player.getCooldowns().isOnCooldown(stack.getItem())) {
            return;
        }
        // 只剩最后 1 点耐久时不扔，避免直接扔碎
        if (stack.getMaxDamage() - stack.getDamageValue() <= 1) {
            return;
        }

        Level level = event.getLevel();
        InteractionHand hand = event.getHand();
        if (!level.isClientSide) {
            ThrownBlade blade = new ThrownBlade(level, player, stack.copy());
            blade.shootFromRotation(player, player.getXRot(), player.getYRot(),
                    0.0F, THROW_VELOCITY, THROW_INACCURACY);
            level.addFreshEntity(blade);
            stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
            player.getCooldowns().addCooldown(stack.getItem(), COOLDOWN_TICKS);
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 0.6F, 1.15F);
        }
        player.swing(hand, true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }

    /** 星辰菜刀自带飞刃，剑 / 斧需要附魔；其他物品（例如被指令硬塞了附魔的 3 叉戟）一律不允许。 */
    private static boolean isThrowable(ItemStack stack) {
        if (stack.isEmpty()) {
            return false;
        }
        Item item = stack.getItem();
        if (item instanceof StarKnifeItem) {
            return true;
        }
        if (!(item instanceof SwordItem) && !(item instanceof AxeItem)) {
            return false;
        }
        return EnchantmentHelper.getItemEnchantmentLevel(ModEnchantments.FLYING_BLADE.get(), stack) > 0;
    }
}
