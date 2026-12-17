package cn.autoforged.colorful_delight_1791606760.item;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * 本模组专属创造模式选项卡：所有「色彩乐事」物品都放这里，不再混入农夫乐事的主栏。
 * 翻译键 {@code itemGroup.colorful_delight_1791606760} 见 lang 文件。
 *
 * <p>附魔书不放在这里：原版「工具与实用物品」栏会自动为注册表里的每个附魔生成
 * 满级附魔书（{@code EnumSet.allOf(EnchantmentCategory.class)}），模组的星芒 / 飞刃
 * 也会被带过去，这里再放一本就重复了。</p>
 */
public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ColorfulDelight.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TAB_COLORFUL_DELIGHT = CREATIVE_TABS.register(
            ColorfulDelight.MOD_ID,
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + ColorfulDelight.MOD_ID))
                    .icon(() -> new ItemStack(ModItems.DYED_NETHER_STAR_WHITE.get()))
                    .displayItems((parameters, output) ->
                            ModItems.ITEMS.getEntries().forEach(ro -> output.accept(ro.get())))
                    .build());

    public static void register(IEventBus modEventBus) {
        CREATIVE_TABS.register(modEventBus);
    }
}
