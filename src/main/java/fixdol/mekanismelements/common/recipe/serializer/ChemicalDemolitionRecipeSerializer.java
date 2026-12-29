package fixdol.mekanismelements.common.recipe.serializer;

import fixdol.mekanismelements.api.recipes.MSBookCategory.MSBookInfo;
import mekanism.api.recipes.MekanismRecipe;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.crafting.Recipe;

import com.mojang.serialization.codecs.RecordCodecBuilder;
import fixdol.mekanismelements.api.recipes.ChemicalDemolitionRecipe;
import mekanism.api.SerializationConstants;
import mekanism.api.recipes.ingredients.ChemicalStackIngredient;
import mekanism.api.recipes.ingredients.ItemStackIngredient;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.RecipeSerializer;

public final class ChemicalDemolitionRecipeSerializer {

    private ChemicalDemolitionRecipeSerializer() {
    }

    public static <RECIPE extends ChemicalDemolitionRecipe> RecipeSerializer<RECIPE> create(IFactory<RECIPE> factory) {
        return new RecipeSerializer<>(RecordCodecBuilder.<RECIPE>mapCodec(instance -> instance.group(
                Recipe.CommonInfo.MAP_CODEC.forGetter(MekanismRecipe::commonInfo),
                MSBookInfo.MAP_CODEC.forGetter(MekanismRecipe::bookInfo),
                ItemStackIngredient.CODEC.fieldOf(SerializationConstants.ITEM_INPUT).forGetter(ChemicalDemolitionRecipe::getItemInput),
                ChemicalStackIngredient.CODEC.fieldOf(SerializationConstants.CHEMICAL_INPUT).forGetter(ChemicalDemolitionRecipe::getChemicalInput),
                ExtraCodecs.NON_NEGATIVE_FLOAT.optionalFieldOf(SerializationConstants.EXPERIENCE, 0F).forGetter(MekanismRecipe::experience),
                ItemStackTemplate.CODEC.fieldOf(SerializationConstants.MAIN_OUTPUT).forGetter(ChemicalDemolitionRecipe::getFirstOutputRaw),
                ItemStackTemplate.CODEC.fieldOf(SerializationConstants.SECONDARY_OUTPUT).forGetter(ChemicalDemolitionRecipe::getSecondOutputRaw)
        ).apply(instance, factory::create)), StreamCodec.composite(
                Recipe.CommonInfo.STREAM_CODEC, MekanismRecipe::commonInfo,
                MSBookInfo.STREAM_CODEC, MekanismRecipe::bookInfo,
                ItemStackIngredient.STREAM_CODEC, ChemicalDemolitionRecipe::getItemInput,
                ChemicalStackIngredient.STREAM_CODEC, ChemicalDemolitionRecipe::getChemicalInput,
                ByteBufCodecs.FLOAT, MekanismRecipe::experience,
                ItemStackTemplate.STREAM_CODEC, ChemicalDemolitionRecipe::getFirstOutputRaw,
                ItemStackTemplate.STREAM_CODEC, ChemicalDemolitionRecipe::getSecondOutputRaw,
                factory::create
        ));
    }

    @FunctionalInterface
    public interface IFactory<RECIPE extends ChemicalDemolitionRecipe> {
        RECIPE create(Recipe.CommonInfo commonInfo, MSBookInfo bookInfo, ItemStackIngredient itemInput, ChemicalStackIngredient gasInput, float experience, ItemStackTemplate firstOutput, ItemStackTemplate secondOutput);
    }
}
