package cn.autoforged.colorful_delight_1791606760.datagen;

import cn.autoforged.colorful_delight_1791606760.ColorfulDelight;
import cn.autoforged.colorful_delight_1791606760.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

/**
 * 所有物品统一使用 item/generated 平面模型，纹理取自 item/&lt;registry_name&gt;.png。
 * <p>「附魔·星辰水」进阶版借用基础版星辰水的贴图（去掉 {@code enchanted_} 前缀），
 * 其附魔光效由 {@code EnchantedStarWaterItem#isFoil} 在运行时叠加，无需单独的 PNG。</p>
 */
public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ColorfulDelight.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        ModItems.ITEMS.getEntries().forEach(ro -> {
            String name = ro.getId().getPath();
            if (name.startsWith("enchanted_")) {
                this.withExistingParent(name, mcLoc("item/generated"))
                        .texture("layer0", modLoc("item/" + name.substring("enchanted_".length())));
            } else {
                this.basicItem(ro.get());
            }
        });
    }
}
