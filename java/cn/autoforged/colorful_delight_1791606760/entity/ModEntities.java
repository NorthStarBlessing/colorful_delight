package cn.autoforged.colorful_delight_1791606760.entity;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * 实体注册：目前只有投掷出去的「飞刃」。
 *
 * <p>尺寸给 0.4×0.4（接近物品的视觉大小），客户端追踪范围 4 格、每 10 tick 同步一次，
 * 和原版投掷物同一档。</p>
 */
public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ColorfulDelight.MOD_ID);

    public static final RegistryObject<EntityType<ThrownBlade>> THROWN_BLADE =
            ENTITY_TYPES.register("thrown_blade", () -> EntityType.Builder
                    .<ThrownBlade>of(ThrownBlade::new, MobCategory.MISC)
                    .sized(0.4F, 0.4F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build("thrown_blade"));

    public static void register(IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
    }
}
