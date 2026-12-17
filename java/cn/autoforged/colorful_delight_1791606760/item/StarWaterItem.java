package cn.autoforged.colorful_delight_1791606760.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

/**
 * 星辰水：可饮用的食物。
 *
 * <p>食物属性（饱食度 / 饱和度 / buff）在 {@link ModItems} 注册时通过
 * {@code FoodProperties} 配置。</p>
 *
 * <p>tooltip 上追加两行描述文本，翻译键为 {@code <descriptionKey>.line1} 与
 * {@code <descriptionKey>.line2}（进阶版传不同的 key 以显示不同台词）。</p>
 */
public class StarWaterItem extends DrinkableItem {

    public StarWaterItem(Properties properties, String descriptionKey) {
        super(properties, descriptionKey);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        this.appendLine(tooltip, this.descriptionKey + ".line1");
        this.appendLine(tooltip, this.descriptionKey + ".line2");
    }
}
