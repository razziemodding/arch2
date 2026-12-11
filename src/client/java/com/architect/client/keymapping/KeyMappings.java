package com.architect.client.keymapping;

import com.architect.ArchTrials;
import com.architect.datagen.ModItemTagProvider;
import com.architect.item.ModItems;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
public class KeyMappings implements ClientModInitializer {
    KeyMapping.Category ARCH2 = KeyMapping.Category.register(
            ArchTrials.id("arch2_keys")
    );

    KeyMapping abilityUse = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                    "key.ability_use",
                    InputConstants.Type.KEYBOARD,
                    InputConstants.KEY_Z,
                    this.ARCH2
            )
    );

    KeyMapping ultUse = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                    "key.ult_use",
                    InputConstants.Type.KEYBOARD,
                    InputConstants.KEY_X,
                    this.ARCH2
            )
    );

    @Override
    public void onInitializeClient() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (this.abilityUse.consumeClick() && client.player.getActiveItem().is(ModItemTagProvider.WEAPONS)) {
                Item useItem = client.player.getActiveItem().getItem();

                if (useItem == ModItems.WEAPON_ENERGY) {
                    client.player.sendSystemMessage(Component.literal("energy ability"));
                } else if (useItem == ModItems.WEAPON_ENTROPY) {
                    client.player.sendSystemMessage(Component.literal("entropy ability"));
                } else if (useItem == ModItems.WEAPON_SPACE) {
                    client.player.sendSystemMessage(Component.literal("space ability"));
                } else if (useItem == ModItems.WEAPON_TIME) {
                    client.player.sendSystemMessage(Component.literal("time ability"));
                }
            } else if (this.ultUse.consumeClick() && client.player.getActiveItem().is(ModItemTagProvider.WEAPONS)) {
                Item useItem = client.player.getActiveItem().getItem();

                if (useItem == ModItems.WEAPON_ENERGY) {
                    client.player.sendSystemMessage(Component.literal("energy ult"));
                } else if (useItem == ModItems.WEAPON_ENTROPY) {
                    client.player.sendSystemMessage(Component.literal("entropy ult"));
                } else if (useItem == ModItems.WEAPON_SPACE) {
                    client.player.sendSystemMessage(Component.literal("space ult"));
                } else if (useItem == ModItems.WEAPON_TIME) {
                    client.player.sendSystemMessage(Component.literal("time ult"));
                }
            }
        });
    }

    public static void registerKeys() {
        ArchTrials.LOGGER.info("The Architect gives you flexibility.");
    }
}
