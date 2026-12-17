package cn.autoforged.colorful_delight_1791606760.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

/**
 * 星辰花茶：可饮用的花茶。
 *
 * <p>食物属性（饱食度 / 饱和度 / buff）在 {@link ModItems} 注册时通过
 * {@code FoodProperties} 配置，本类只负责 tooltip。</p>
 */
public class StarFlowerTeaItem extends DrinkableItem {

    public StarFlowerTeaItem(Properties properties, String descriptionKey) {
        super(properties, descriptionKey);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        this.appendLine(tooltip, this.descriptionKey);
    }
}
