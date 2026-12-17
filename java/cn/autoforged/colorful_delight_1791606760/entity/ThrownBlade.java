package cn.autoforged.colorful_delight_1791606760.entity;

import cn.autoforged.colorful_delight_1791606760.item.ModItems;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

/**
 * 被投掷出去的「飞刃」：物品形态的投掷物，渲染的就是投出去的那件武器本身
 * （{@code ThrownItemRenderer} 直接画 {@link #getItem()}，附魔光效、损坏程度都跟着走）。
 *
 * <p>规则：</p>
 * <ul>
 *   <li>最多存在 30 秒（600 tick），到时自动消失；</li>
 *   <li>命中实体时造成「武器原伤害」——物品自带 ATTACK_DAMAGE 修饰符换算出的数值
 *       （菜刀 12.6、钻石剑 7 这种），再叠加 {@link #applicableEnchantments() 白名单}
 *       里附魔的直接伤害加成（锋利 / 亡灵杀手 / 节肢杀手，按目标生物类型结算），随后消失；</li>
 *   <li>横扫、火焰附加、击退这类二次伤害 / 附带效果不参与——投掷命中的是一段直接伤害。
 *       穿刺是 3 叉戟专属，而投掷只允许剑 / 斧 / 星辰菜刀，天然不会出现；</li>
 *   <li>命中方块同样消失，不掉落物品（投出去的是投影，本体一直在手上）。</li>
 * </ul>
 */
public class ThrownBlade extends ThrowableItemProjectile {

    /** 存在时间：30 秒。 */
    private static final int LIFETIME_TICKS = 30 * 20;

    /**
     * 白名单：只有这里列出的附魔才会给投掷伤害加成。
     *
     * <p>刻意写成运行时懒加载而不是静态 final 字段：如果类初始化时就去摸
     * {@link Enchantments}，可能在原版 Bootstrap 之前把附魔注册表提前初始化，
     * 所以等到真正命中时再取。</p>
     *
     * <p>要加新的生效附魔（例如某个直接加伤害的模组附魔），往这个 List 里加即可；
     * 横扫之刃 / 火焰附加 / 击退这类二次伤害或附带效果不要放进来。</p>
     */
    private static List<Enchantment> APPLICABLE;

    private static List<Enchantment> applicableEnchantments() {
        List<Enchantment> cached = APPLICABLE;
        if (cached == null) {
            cached = List.of(Enchantments.SHARPNESS, Enchantments.SMITE, Enchantments.BANE_OF_ARTHROPODS);
            APPLICABLE = cached;
        }
        return cached;
    }

    public ThrownBlade(EntityType<? extends ThrownBlade> type, Level level) {
        super(type, level);
    }

    public ThrownBlade(Level level, LivingEntity shooter, ItemStack stack) {
        super(ModEntities.THROWN_BLADE.get(), shooter, level);
        this.setItem(stack);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.STAR_KNIFE_WHITE.get();
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && this.tickCount > LIFETIME_TICKS) {
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (this.level().isClientSide) {
            return;
        }
        Entity target = result.getEntity();
        LivingEntity owner = this.getOwner() instanceof LivingEntity living ? living : null;
        float damage = this.getBladeDamage();
        if (target instanceof LivingEntity livingTarget) {
            damage += this.getEnchantmentDamage(livingTarget);
        }
        target.hurt(this.damageSources().thrown(this, owner), damage);
        this.discard();
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!this.level().isClientSide) {
            this.discard();
        }
    }

    /**
     * 武器原伤害：把物品上 ATTACK_DAMAGE 的修饰符按原版属性算法合起来，
     * 再加上玩家基础 1 点（和 tooltip 上显示的数值一致）。
     */
    private float getBladeDamage() {
        ItemStack stack = this.getItem();
        double addition = 0.0D;
        double multiplyBase = 0.0D;
        double multiplyTotal = 1.0D;
        for (AttributeModifier modifier : stack.getAttributeModifiers(EquipmentSlot.MAINHAND)
                .get(Attributes.ATTACK_DAMAGE)) {
            AttributeModifier.Operation operation = modifier.getOperation();
            if (operation == AttributeModifier.Operation.ADDITION) {
                addition += modifier.getAmount();
            } else if (operation == AttributeModifier.Operation.MULTIPLY_BASE) {
                multiplyBase += modifier.getAmount();
            } else {
                multiplyTotal *= 1.0D + modifier.getAmount();
            }
        }
        return (float) ((1.0D + addition) * (1.0D + multiplyBase) * multiplyTotal);
    }

    /** 白名单内附魔的直接伤害加成；名单外的附魔一律不参与结算。 */
    private float getEnchantmentDamage(LivingEntity target) {
        ItemStack stack = this.getItem();
        float bonus = 0.0F;
        for (Enchantment enchantment : applicableEnchantments()) {
            int level = EnchantmentHelper.getItemEnchantmentLevel(enchantment, stack);
            if (level > 0) {
                bonus += enchantment.getDamageBonus(level, target.getMobType());
            }
        }
        return bonus;
    }
}
