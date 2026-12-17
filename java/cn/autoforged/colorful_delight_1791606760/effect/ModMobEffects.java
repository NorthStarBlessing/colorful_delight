package cn.autoforged.colorful_delight_1791606760.effect;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * 状态效果注册：星辰蛋糕专属的「安和」、星辰花茶专属的「星尘」，
 * 以及星芒 / 星辰菜刀的三个专属效果「双鸢花」「闪耀之星」「霜响」。
 *
 * <p>图标按设计指定：双鸢花 = 染色之星-青、闪耀之星 = 星粉末-青、霜响 = 星辰菜刀-青，
 * 对应 {@code assets/colorful_delight_1791606760/textures/mob_effect/*.png}。</p>
 */
public class ModMobEffects {

    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, ColorfulDelight.MOD_ID);

    public static final RegistryObject<MobEffect> ANHE = MOB_EFFECTS.register("anhe", AnHeEffect::new);
    public static final RegistryObject<MobEffect> STARDUST = MOB_EFFECTS.register("stardust", StardustEffect::new);

    /** 双鸢花：挂在被击中的目标身上的减益，固定 1:35，效果结束前不会再次挂上。 */
    public static final RegistryObject<MobEffect> DOUBLE_IRIS = MOB_EFFECTS.register("double_iris", DoubleIrisEffect::new);
    /** 闪耀之星：手持星芒 / 星辰菜刀时每秒 +1% 生命上限与攻击力，最高 +40%。 */
    public static final RegistryObject<MobEffect> SHINING_STAR = MOB_EFFECTS.register("shining_star", ShiningStarEffect::new);
    /** 霜响：手持星芒 / 星辰菜刀时，造成伤害额外附带自身当前生命值 8% 的魔法伤害。 */
    public static final RegistryObject<MobEffect> FROST_ECHO = MOB_EFFECTS.register("frost_echo", FrostEchoEffect::new);

    public static void register(IEventBus modEventBus) {
        MOB_EFFECTS.register(modEventBus);
    }
}
