package cn.autoforged.colorful_delight_1791606760.enchantment;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 「星芒」的唯一来源：击杀凋灵（{@link WitherBoss}）时 5% 掉一本 1 级附魔书。
 *
 * <p>不写进战利品表而是直接监听死亡事件，这样不依赖数据包、也不受抢夺影响；
 * 掉落物用 {@code spawnAtLocation} 生成在凋灵死亡位置。</p>
 */
@Mod.EventBusSubscriber(modid = ColorfulDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class StarlightDropHandler {

    private static final float DROP_CHANCE = 0.05F;

    private StarlightDropHandler() {
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        if (event.getEntity().level().isClientSide) {
            return;
        }
        if (!(event.getEntity() instanceof WitherBoss wither)) {
            return;
        }
        if (wither.getRandom().nextFloat() >= DROP_CHANCE) {
            return;
        }
        ItemStack book = EnchantedBookItem.createForEnchantment(
                new EnchantmentInstance(ModEnchantments.STARLIGHT.get(), 1));
        wither.spawnAtLocation(book);
    }
}
