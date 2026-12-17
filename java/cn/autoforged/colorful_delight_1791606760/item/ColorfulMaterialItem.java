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
 * 纯材料物品（染色之星 / 染色之星碎片），无战斗属性。
 * 仅在 tooltip 上追加一行“被色彩影响”的描述文本，风格与染色之星一致。
 */
public class ColorfulMaterialItem extends Item {

    private final String descriptionKey;

    public ColorfulMaterialItem(Properties properties, String descriptionKey) {
        super(properties);
        this.descriptionKey = descriptionKey;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(this.descriptionKey).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
    }
}
