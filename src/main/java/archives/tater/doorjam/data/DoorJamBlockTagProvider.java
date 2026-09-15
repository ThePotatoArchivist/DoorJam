package archives.tater.doorjam.data;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;

import com.google.common.collect.ImmutableMap;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class DoorJamBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {

    public DoorJamBlockTagProvider(FabricPackOutput output, CompletableFuture<Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    protected static final Map<String, String> COMPAT_LIST = ImmutableMap.of(
            "shutter", "shutter",
            "metalfences", "fence_gate"
    );

    @Override
    protected void addTags(Provider wrapperLookup) {
        builder(DoorJamBlockTags.SLIGHT_JAMMING_CHANCE).add(
                BlockItemIds.COPPER_DOOR.weathering().exposed(),
                BlockItemIds.COPPER_TRAPDOOR.weathering().exposed(),
                BlockItemIds.COPPER_CHEST.weathering().exposed()
        );

        builder(DoorJamBlockTags.HALF_JAMMING_CHANCE).add(
                BlockItemIds.COPPER_DOOR.weathering().weathered(),
                BlockItemIds.COPPER_TRAPDOOR.weathering().weathered(),
                BlockItemIds.COPPER_CHEST.weathering().weathered()
        );

        builder(DoorJamBlockTags.FULL_JAMMING_CHANCE).add(
                BlockItemIds.COPPER_DOOR.weathering().oxidized(),
                BlockItemIds.COPPER_TRAPDOOR.weathering().oxidized(),
                BlockItemIds.COPPER_CHEST.weathering().oxidized()
        );

        COMPAT_LIST.forEach((modid, itemName) -> {
            getOrCreateRawBuilder(DoorJamBlockTags.SLIGHT_JAMMING_CHANCE).addOptionalElement(Identifier.fromNamespaceAndPath(modid, "exposed_copper_" + itemName));
            getOrCreateRawBuilder(DoorJamBlockTags.HALF_JAMMING_CHANCE).addOptionalElement(Identifier.fromNamespaceAndPath(modid, "weathered_copper_" + itemName));
            getOrCreateRawBuilder(DoorJamBlockTags.FULL_JAMMING_CHANCE).addOptionalElement(Identifier.fromNamespaceAndPath(modid, "oxidized_copper_" + itemName));
        });
    }
}
