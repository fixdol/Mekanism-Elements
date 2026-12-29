package fixdol.mekanismelements.common.recipe.serializer;

import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;
import mekanism.api.recipes.MekanismRecipe;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.crafting.Recipe;

import com.mojang.serialization.codecs.RecordCodecBuilder;
import fixdol.mekanismelements.api.recipes.InfinityOreReprocessingRecipe;
import mekanism.api.SerializationConstants;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.RecipeSerializer;

public final class InfinityOreReprocessingRecipeSerializer {

    private InfinityOreReprocessingRecipeSerializer() {
    }

    public static <RECIPE extends InfinityOreReprocessingRecipe> RecipeSerializer<RECIPE> create(IFactory<RECIPE> factory) {
        return new RecipeSerializer<>(RecordCodecBuilder.<RECIPE>mapCodec(instance -> instance.group(
                Recipe.CommonInfo.MAP_CODEC.forGetter(MekanismRecipe::commonInfo),
                MSBookInfo.MAP_CODEC.forGetter(MekanismRecipe::bookInfo),
                ItemStackIngredient.CODEC.fieldOf(SerializationConstants.ITEM_INPUT).forGetter(InfinityOreReprocessingRecipe::getItemInput),
                ChemicalStackIngredient.CODEC.fieldOf(SerializationConstants.CHEMICAL_INPUT).forGetter(InfinityOreReprocessingRecipe::getChemicalInput),
                ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf(SerializationConstants.EXPERIENCE, 0F).forGetter(MekanismRecipe::experience),
                ItemStackTemplate.CODEC.fieldOf(SerializationConstants.OUTPUT).forGetter(InfinityOreReprocessingRecipe::getOutputRaw)
        ).apply(instance, factory::create)), StreamCodec.composite(
                Recipe.CommonInfo.STREAM_CODEC, MekanismRecipe::commonInfo,
                MSBookInfo.STREAM_CODEC, MekanismRecipe::bookInfo,
                ItemStackIngredient.STREAM_CODEC, InfinityOreReprocessingRecipe::getItemInput,
                ChemicalStackIngredient.STREAM_CODEC, InfinityOreReprocessingRecipe::getChemicalInput,
                ByteBufCodecs.FLOAT, MekanismRecipe::experience,
                ItemStackTemplate.STREAM_CODEC, InfinityOreReprocessingRecipe::getOutputRaw,
                factory::create
        ));
    }

    @FunctionalInterface
    public interface IFactory<RECIPE extends InfinityOreReprocessingRecipe> {
        RECIPE create(Recipe.CommonInfo commonInfo, MSBookInfo bookInfo, ItemStackIngredient itemInput, ChemicalStackIngredient chemicalInput, float experience, ItemStackTemplate output);
    }
}
