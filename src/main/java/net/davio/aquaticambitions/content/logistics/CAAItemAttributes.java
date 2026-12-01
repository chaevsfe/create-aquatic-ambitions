package net.davio.aquaticambitions.content.logistics;

import com.simibubi.create.api.registry.CreateBuiltInRegistries;
import com.simibubi.create.content.logistics.item.filter.attribute.ItemAttributeType;
import com.simibubi.create.content.logistics.item.filter.attribute.SingletonItemAttribute;
import io.github.fabricators_of_create.porting_lib.transfer.item.RecipeWrapper;
import net.davio.aquaticambitions.CreateAquaticAmbitions;
import net.davio.aquaticambitions.content.kinetics.fan.processing.ChannelingRecipe;
import net.davio.aquaticambitions.registry.CAARecipeTypes;
import net.minecraft.core.Registry;
import net.minecraft.world.item.ItemStack;
import java.util.function.BiPredicate;

import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.Container;


public class CAAItemAttributes {
    private static final RecipeWrapper RECIPE_WRAPPER = new ChannelingRecipe.ChannelingWrapper();

    public static final ItemAttributeType CAN_BE_CHANNELED =
            register("can_be_channeled",
                    singleton("can_be_channeled", (s, w) -> testRecipe(s, w, CAARecipeTypes.CHANNELING.getType())));

    private static ItemAttributeType singleton(String id, BiPredicate<ItemStack, Level> predicate) {
        return new SingletonItemAttribute.Type(type -> new SingletonItemAttribute(type, predicate, id));
    }

    private static ItemAttributeType register(String id, ItemAttributeType type) {
        return Registry.register(CreateBuiltInRegistries.ITEM_ATTRIBUTE_TYPE, CreateAquaticAmbitions.asResource(id), type);
    }

    private static <T extends Recipe<Container>> boolean testRecipe(ItemStack s, Level w, RecipeType<T> type) {
        RECIPE_WRAPPER.setItem(0, s.copy());
        return w.getRecipeManager()
                .getRecipeFor(type, RECIPE_WRAPPER, w)
                .isPresent();
    }

    public static void register() {
    }
}
