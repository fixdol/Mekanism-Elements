package fixdol.mekanismelements.api.recipes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import io.netty.buffer.ByteBuf;
import java.util.function.IntFunction;
import mekanism.api.recipes.book.MekanismBookCategory;
import net.minecraft.core.HolderGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * The single recipe book category shared by the recipe types of this addon.
 */
public enum MSBookCategory implements MekanismBookCategory {
    MISC("misc");

    public static final Identifier BOOK_ID = Identifier.fromNamespaceAndPath("mekanismelements", "machines");
    public static final Codec<MSBookCategory> CODEC = StringRepresentable.fromEnum(MSBookCategory::values);
    public static final IntFunction<MSBookCategory> BY_ID = ByIdMap.continuous(MSBookCategory::ordinal, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    public static final StreamCodec<ByteBuf, MSBookCategory> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, MSBookCategory::ordinal);

    private final String name;

    MSBookCategory(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }

    @Override
    public RecipeBookCategory toRecipeBookCategory() {
        return DeferredHolder.create(net.minecraft.core.registries.Registries.RECIPE_BOOK_CATEGORY, BOOK_ID.withSuffix("_" + name)).value();
    }

    @Override
    public Object getPrimaryIcon(HolderGetter.Provider holderLookup) {
        return new ItemStack(Items.IRON_INGOT);
    }

    public record MSBookInfo(MSBookCategory category, String group) implements Recipe.BookInfo<MSBookCategory> {

        public static final MSBookInfo DEFAULT = new MSBookInfo(MISC, "");
        public static final MapCodec<MSBookInfo> MAP_CODEC = Recipe.BookInfo.mapCodec(CODEC, MISC, MSBookInfo::new);
        public static final StreamCodec<RegistryFriendlyByteBuf, MSBookInfo> STREAM_CODEC = Recipe.BookInfo.streamCodec(MSBookCategory.STREAM_CODEC, MSBookInfo::new);
    }
}
