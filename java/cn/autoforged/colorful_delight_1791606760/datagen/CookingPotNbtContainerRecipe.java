package cn.autoforged.colorful_delight_1791606760.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.registry.ModRecipeSerializers;

/**
 * 农夫乐事厨锅配方的 {@link FinishedRecipe} 实现。
 *
 * <p>农夫乐事自带的 {@code CookingPotRecipeBuilder} 只接受 {@code ItemLike} 作为容器，
 * 无法表达「容器槽需要放带 NBT 的治疗药水」。此实现直接按
 * {@code CookingPotRecipe.Serializer} 的 JSON 格式写出，容器用带 {@code nbt} 字段的
 * {@link ItemStack} 表示，从而精确匹配特定药水。</p>
 */
public class CookingPotNbtContainerRecipe implements FinishedRecipe {

    private final ResourceLocation id;
    private final List<Ingredient> ingredients;
    private final ItemStack result;
    private final ItemStack container;
    private final float experience;
    private final int cookingTime;
    private final CookingPotRecipeBookTab tab;

    public CookingPotNbtContainerRecipe(ResourceLocation id, List<Ingredient> ingredients,
                                        ItemStack result, ItemStack container,
                                        float experience, int cookingTime,
                                        CookingPotRecipeBookTab tab) {
        this.id = id;
        this.ingredients = ingredients;
        this.result = result;
        this.container = container;
        this.experience = experience;
        this.cookingTime = cookingTime;
        this.tab = tab;
    }

    @Override
    public void serializeRecipeData(JsonObject json) {
        if (this.tab != null) {
            json.addProperty("recipe_book_tab", this.tab.toString());
        }

        JsonArray arrayIngredients = new JsonArray();
        for (Ingredient ingredient : this.ingredients) {
            arrayIngredients.add(ingredient.toJson());
        }
        json.add("ingredients", arrayIngredients);

        JsonObject objectResult = new JsonObject();
        objectResult.addProperty("item", BuiltInRegistries.ITEM.getKey(this.result.getItem()).toString());
        if (this.result.getCount() > 1) {
            objectResult.addProperty("count", this.result.getCount());
        }
        json.add("result", objectResult);

        if (!this.container.isEmpty()) {
            JsonObject objectContainer = new JsonObject();
            objectContainer.addProperty("item", BuiltInRegistries.ITEM.getKey(this.container.getItem()).toString());
            CompoundTag tag = this.container.getTag();
            if (tag != null) {
                objectContainer.addProperty("nbt", tag.toString());
            }
            json.add("container", objectContainer);
        }

        if (this.experience > 0.0F) {
            json.addProperty("experience", this.experience);
        }
        json.addProperty("cookingtime", this.cookingTime);
    }

    @Override
    public ResourceLocation getId() {
        return this.id;
    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipeSerializers.COOKING.get();
    }

    @Override
    public JsonObject serializeAdvancement() {
        return null;
    }

    @Override
    public ResourceLocation getAdvancementId() {
        return null;
    }
}
