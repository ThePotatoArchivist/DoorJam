package archives.tater.doorjam.data;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;

import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;

import java.util.concurrent.CompletableFuture;

public class DoorJamAltBlockTagProvider extends DoorJamBlockTagProvider {
    public DoorJamAltBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        builder(DoorJamBlockTags.FULL_JAMMING_CHANCE).setReplace(true);

        builder(DoorJamBlockTags.MOST_JAMMING_CHANCE)
                .add(BlockItemIds.COPPER_DOOR.weathering().oxidized())
                .add(BlockItemIds.COPPER_TRAPDOOR.weathering().oxidized())
                .add(BlockItemIds.COPPER_CHEST.weathering().oxidized());

        COMPAT_LIST.forEach((modid, itemName) ->
                getOrCreateRawBuilder(DoorJamBlockTags.MOST_JAMMING_CHANCE).addOptionalElement(Identifier.fromNamespaceAndPath(modid, "oxidized_copper_" + itemName))
        );
    }
}
