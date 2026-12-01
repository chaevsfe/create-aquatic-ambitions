package net.davio.aquaticambitions.content.kinetics.fan.processing;

import com.simibubi.create.content.processing.recipe.ProcessingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder.ProcessingRecipeParams;

import io.github.fabricators_of_create.porting_lib.transfer.item.ItemStackHandler;
import io.github.fabricators_of_create.porting_lib.transfer.item.RecipeWrapper;
import net.davio.aquaticambitions.registry.CAARecipeTypes;
import net.minecraft.world.level.Level;

public class ChannelingRecipe extends ProcessingRecipe<ChannelingRecipe.ChannelingWrapper> {
    public ChannelingRecipe(ProcessingRecipeParams params) {
        super(CAARecipeTypes.CHANNELING, params);
    }
    @Override
    public boolean matches(ChannelingWrapper inv, Level worldIn){
        if (inv.isEmpty())
            return false;
        return ingredients.get(0)
                .test(inv.getItem(0));
    }
    @Override
    protected int getMaxInputCount() {
        return 1;
    }

    @Override
    protected int getMaxOutputCount() {
        return 12;
    }

    public static class ChannelingWrapper extends RecipeWrapper{
        public ChannelingWrapper() {
            super(new ItemStackHandler(1));
        }
    }
}
