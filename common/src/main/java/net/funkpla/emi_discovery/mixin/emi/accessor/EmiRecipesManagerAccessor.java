package net.funkpla.emi_discovery.mixin.emi.accessor;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.stack.EmiStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.List;
import java.util.Map;

/**
 * EMI's indexes of recipes by input (catalysts included) and by output, built while EMI bakes its recipes.
 */
@Mixin(targets = "dev.emi.emi.registry.EmiRecipes$Manager", remap = false)
public interface EmiRecipesManagerAccessor {
    @Accessor(value = "byInput", remap = false)
    Map<EmiStack, List<EmiRecipe>> emi_discovery$getByInput();

    @Accessor(value = "byOutput", remap = false)
    Map<EmiStack, List<EmiRecipe>> emi_discovery$getByOutput();
}
