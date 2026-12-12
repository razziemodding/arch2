package com.architect.client.datagen;

import com.architect.ArchTrials;
import com.architect.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    public static final TagKey<Item> WEAPONS = TagKey.create(Registries.ITEM, ArchTrials.id("weapons"));

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(WEAPONS)
                .add(ModItems.getRK(ModItems.WEAPON_ENERGY))
                .add(ModItems.getRK(ModItems.WEAPON_ENTROPY))
                .add(ModItems.getRK(ModItems.WEAPON_SPACE))
                .add(ModItems.getRK(ModItems.WEAPON_TIME))
                .setReplace(true);
    }
}
