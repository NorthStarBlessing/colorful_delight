package cn.autoforged.colorful_delight_1791606760.enchantment;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraftforge.event.village.WandererTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 「飞刃」附魔书的流浪商人交易：每次流浪商人刷新交易时，30% 概率出现。
 *
 * <p>做法是往 {@link WandererTradesEvent} 的通用交易表里塞一个 {@link VillagerTrades.ItemListing}：
 * 原版 {@code addOffersFromItemListings} 对每个商人只会抽到它一次，所以
 * 在 {@code getOffer} 里掷 30% 正好等价于「每个流浪商人 30% 概率卖这本书」；
 * 不中时返回 {@code null}，原版会继续用别的交易填满格子，不会出现空槽。</p>
 */
@Mod.EventBusSubscriber(modid = ColorfulDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class FlyingBladeTrades {

    private static final float TRADE_CHANCE = 0.30F;

    private FlyingBladeTrades() {
    }

    @SubscribeEvent
    public static void onWandererTrades(WandererTradesEvent event) {
        event.getGenericTrades().add((trader, random) -> {
            if (random.nextFloat() >= TRADE_CHANCE) {
                return null;
            }
            ItemStack book = EnchantedBookItem.createForEnchantment(
                    new EnchantmentInstance(ModEnchantments.FLYING_BLADE.get(), 1));
            return new MerchantOffer(
                    new ItemStack(Items.EMERALD, 6 + random.nextInt(5)),
                    book, 3, 5, 0.05F);
        });
    }
}
