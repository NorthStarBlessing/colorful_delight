package cn.autoforged.colorful_delight_1791606760.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.KnifeItem;

/**
 * 星辰菜刀：直接复用农夫乐事的 {@link KnifeItem}，只额外追加一行灰斜体台词。
 *
 * <p>行为（切菜板切割、收获、攻击、附魔）全部沿用 {@link KnifeItem}；
 * 稀有度与台词由 {@link ModItems} 在注册时配置（EPIC 会让物品名显示为紫色）。</p>
 */
public class StarKnifeItem extends KnifeItem {

    private final String descriptionKey;

    public StarKnifeItem(Tier tier, float attackDamage, float attackSpeed, Properties properties, String descriptionKey) {
        super(tier, attackDamage, attackSpeed, properties);
        this.descriptionKey = descriptionKey;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.translatable(this.descriptionKey).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
    }
}
