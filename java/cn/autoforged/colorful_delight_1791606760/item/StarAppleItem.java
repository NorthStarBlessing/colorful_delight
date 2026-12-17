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
 * 星辰苹果：可食用的魔法苹果。
 *
 * <p>食物属性（饱食度 / 饱和度 / buff）在 {@link ModItems} 注册时通过
 * {@code FoodProperties} 配置，本类只负责在 tooltip 上追加一行灰斜体台词。</p>
 */
public class StarAppleItem extends Item {

    private final String descriptionKey;

    public StarAppleItem(Properties properties, String descriptionKey) {
        super(properties);
        this.descriptionKey = descriptionKey;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(this.descriptionKey).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
    }
}
