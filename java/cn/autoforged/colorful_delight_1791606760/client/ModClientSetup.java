package cn.autoforged.colorful_delight_1791606760.client;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import cn.autoforged.colorful_delight_1791606760.entity.ModEntities;
import cn.autoforged.colorful_delight_1791606760.entity.ThrownBlade;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * 客户端渲染注册：被投掷出去的飞刃直接用原版 {@link ThrownItemRenderer} 画物品本身，
 * 这样附魔光效、耐久损坏的贴图都会自动跟随。
 *
 * <p>加 {@code value = Dist.CLIENT} 保证服务端不会加载这个类。</p>
 */
@Mod.EventBusSubscriber(modid = ColorfulDelight.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ModClientSetup {

    private ModClientSetup() {
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.THROWN_BLADE.get(),
                context -> new ThrownItemRenderer<ThrownBlade>(context, 1.0F, true));
    }
}
