package cn.autoforged.colorful_delight_1791606760;

import cn.autoforged.colorful_delight_1791606760.effect.ModMobEffects;
import cn.autoforged.colorful_delight_1791606760.enchantment.ModEnchantments;
import cn.autoforged.colorful_delight_1791606760.entity.ModEntities;
import cn.autoforged.colorful_delight_1791606760.item.ModCreativeTabs;
import cn.autoforged.colorful_delight_1791606760.item.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * 色彩乐事 —— 农夫乐事(Farmer's Delight)附属模组。
 *
 * <p>添加 8 种「染色之星」与对应的 8 种「染色之星碎片」。
 * 碎片通过农夫乐事的切菜板(Cutting Board)+菜刀切碎对应颜色的染色之星获得，一次产出 4 个碎片。</p>
 */
@Mod(ColorfulDelight.MOD_ID)
public class ColorfulDelight {

    public static final String MOD_ID = "colorful_delight_1791606760";

    public ColorfulDelight() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
        ModMobEffects.register(modEventBus);
        ModEnchantments.register(modEventBus);
        ModEntities.register(modEventBus);
    }
}
