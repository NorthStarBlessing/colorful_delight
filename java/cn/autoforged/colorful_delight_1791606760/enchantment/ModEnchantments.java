package cn.autoforged.colorful_delight_1791606760.enchantment;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * 附魔注册：星芒（{@link StarlightEnchantment}）与飞刃（{@link FlyingBladeEnchantment}）。
 *
 * <p>星芒不进附魔台随机池（{@code isDiscoverable() == false}、
 * {@code canApplyAtEnchantingTable() == false}），只能靠凋灵掉落（见
 * {@link StarlightDropHandler}）的铁砧附魔书获得。</p>
 *
 * <p>飞刃可以在附魔台第 3 格出，流浪商人也有 30% 概率卖书（{@link FlyingBladeTrades}）。</p>
 *
 * <p>两本附魔书都不手动塞进创造模式物品栏：原版「工具与实用物品」栏会用
 * {@code EnumSet.allOf(EnchantmentCategory.class)} 自动为注册表里的每个附魔生成书，
 * 模组附魔也会被带上。</p>
 */
public class ModEnchantments {

    public static final DeferredRegister<Enchantment> ENCHANTMENTS =
            DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, ColorfulDelight.MOD_ID);

    public static final RegistryObject<Enchantment> STARLIGHT =
            ENCHANTMENTS.register("starlight", StarlightEnchantment::new);

    public static final RegistryObject<Enchantment> FLYING_BLADE =
            ENCHANTMENTS.register("flying_blade", FlyingBladeEnchantment::new);

    public static void register(IEventBus modEventBus) {
        ENCHANTMENTS.register(modEventBus);
    }
}
