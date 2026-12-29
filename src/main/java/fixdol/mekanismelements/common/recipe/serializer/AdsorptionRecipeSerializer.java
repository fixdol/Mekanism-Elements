package fixdol.mekanismelements.common.recipe.serializer;

import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;
import mekanism.api.recipes.MekanismRecipe;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.crafting.Recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import fixdol.mekanismelements.api.recipes.AdsorptionRecipe;
import mekanism.api.SerializationConstants;
import mekanism.api.chemical.ChemicalStackTemplate;
import mekanism.api.recipes.ingredients.FluidStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.RecipeSerializer;

public final class AdsorptionRecipeSerializer {

    private AdsorptionRecipeSerializer() {
    }

    public static <RECIPE extends AdsorptionRecipe> RecipeSerializer<RECIPE> create(IFactory<RECIPE> factory) {
        return new RecipeSerializer<>(RecordCodecBuilder.<RECIPE>mapCodec(instance -> instance.group(
                Recipe.CommonInfo.MAP_CODEC.forGetter(MekanismRecipe::commonInfo),
                MSBookInfo.MAP_CODEC.forGetter(MekanismRecipe::bookInfo),
                ItemStackIngredient.CODEC.fieldOf(SerializationConstants.ITEM_INPUT).forGetter(AdsorptionRecipe::getItemInput),
                FluidStackIngredient.CODEC.fieldOf(SerializationConstants.FLUID_INPUT).forGetter(AdsorptionRecipe::getFluidInput),
                ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf(SerializationConstants.EXPERIENCE, 0F).forGetter(MekanismRecipe::experience),
                ChemicalStackTemplate.CODEC.fieldOf(SerializationConstants.OUTPUT).forGetter(AdsorptionRecipe::getOutputRaw)
        ).apply(instance, factory::create)), StreamCodec.composite(
                Recipe.CommonInfo.STREAM_CODEC, MekanismRecipe::commonInfo,
                MSBookInfo.STREAM_CODEC, MekanismRecipe::bookInfo,
                ItemStackIngredient.STREAM_CODEC, AdsorptionRecipe::getItemInput,
                FluidStackIngredient.STREAM_CODEC, AdsorptionRecipe::getFluidInput,
                ByteBufCodecs.FLOAT, MekanismRecipe::experience,
                ChemicalStackTemplate.STREAM_CODEC, AdsorptionRecipe::getOutputRaw,
                factory::create
        ));
    }

    @FunctionalInterface
    public interface IFactory<RECIPE extends AdsorptionRecipe> {
        RECIPE create(Recipe.CommonInfo commonInfo, MSBookInfo bookInfo, ItemStackIngredient itemInput, FluidStackIngredient fluidInput, float experience, ChemicalStackTemplate output);
    }
}
