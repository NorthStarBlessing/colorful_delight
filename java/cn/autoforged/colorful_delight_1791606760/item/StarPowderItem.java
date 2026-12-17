package cn.autoforged.colorful_delight_1791606760.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

/**
 * 星粉末：切割染色之星得到碎片的副产物。
 *
 * <p>与染色之星碎片同为 EPIC 品质、免疫火焰 / 岩浆（在 {@code ModItems} 注册时配置）。
 * 本身带原版附魔光效（{@link #isFoil} 恒返回 true），并在 tooltip 追加一行灰斜体描述。</p>
 */
public class StarPowderItem extends Item {

    private final String descriptionKey;

    public StarPowderItem(Properties properties, String descriptionKey) {
        super(properties);
        this.descriptionKey = descriptionKey;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(this.descriptionKey).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
    }
}
