package com.architect.client.datagen;

import com.architect.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput out) {
        super(out);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators bGen) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators iGen) {
        iGen.generateFlatItem(ModItems.WEAPON_TIME, ModelTemplates.FLAT_HANDHELD_ITEM);
        iGen.generateFlatItem(ModItems.WEAPON_ENTROPY, ModelTemplates.FLAT_HANDHELD_ITEM);
    }
}
