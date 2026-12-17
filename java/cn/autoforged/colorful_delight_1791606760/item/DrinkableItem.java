package cn.autoforged.colorful_delight_1791606760.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

/**
 * 可饮用物品的公共父类：统一「饮用动画」与「喝完返还玻璃瓶」两件事。
 *
 * <p>容器返还参照原版蜂蜜瓶 {@code HoneyBottleItem}：{@code craftRemainder} 只对合成生效，
 * 饮用后的返还必须自己在 {@link #finishUsingItem} 里处理，因此统一放在这里，
 * 星辰水与星辰花茶（含附魔版）共用同一份逻辑，避免各写一遍。</p>
 *
 * <p>子类只需要决定 tooltip 显示几行文本：星辰水用 {@code .line1} / {@code .line2} 两行，
 * 星辰花茶用一行。</p>
 */
public abstract class DrinkableItem extends Item {

    /** tooltip 翻译键前缀，具体用几行由子类决定。 */
    protected final String descriptionKey;

    protected DrinkableItem(Properties properties, String descriptionKey) {
        super(properties);
        this.descriptionKey = descriptionKey;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    /**
     * 饮用结束后返还一个玻璃瓶。
     * <p>创造模式不返还（与蜂蜜瓶一致）；若饮用把整组喝空，直接返回瓶子作为结果堆栈。</p>
     */
    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        super.finishUsingItem(stack, level, entity);
        if (stack.isEmpty()) {
            return new ItemStack(Items.GLASS_BOTTLE);
        }
        if (entity instanceof Player player && !player.getAbilities().instabuild) {
            ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
            if (!player.getInventory().add(bottle)) {
                player.drop(bottle, false);
            }
        }
        return stack;
    }

    /** 追加灰色的斜体描述文本，具体内容由子类按自己的 key 组织。 */
    @Override
    public abstract void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag);

    /** 追加一行灰斜体描述文本的便捷方法。 */
    protected void appendLine(List<Component> tooltip, String key) {
        tooltip.add(Component.translatable(key).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
    }
}
