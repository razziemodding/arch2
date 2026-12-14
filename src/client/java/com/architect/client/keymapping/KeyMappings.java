package com.architect.client.keymapping;

import com.architect.ArchTrials;
import com.architect.client.datagen.ModItemTagProvider;
import com.architect.attribute.ModAttachments;
import com.architect.event.TimeBasicServerboundPayload;
import com.architect.item.ModItems;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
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
            if (client.player != null && client.player.getAttachedOrCreate(ModAttachments.COOLDOWN_BASIC) > 0) { //check if basic on cooldown
                client.player.setAttached(ModAttachments.COOLDOWN_BASIC, client.player.getAttachedOrCreate(ModAttachments.COOLDOWN_BASIC) - 1); //lower cd
            }
            if (client.player != null && client.player.getAttachedOrCreate(ModAttachments.COOLDOWN_ULT) > 0) { //check ult cd
                client.player.setAttached(ModAttachments.COOLDOWN_ULT, client.player.getAttachedOrCreate(ModAttachments.COOLDOWN_ULT) - 1); //lower if on cd
            }

            KeyMapping keyUsed = null;

            if (client.player != null && client.player.getActiveItem().is(ModItemTagProvider.WEAPONS)) { //player exist & holding an arch wep?
                if (this.ultUse.consumeClick() && client.player.getAttachedOrCreate(ModAttachments.COOLDOWN_ULT) == 0) //used ult and not on cd?
                    keyUsed = ultUse;
                else if (this.ultUse.consumeClick() && client.player.getAttachedOrCreate(ModAttachments.COOLDOWN_ULT) > 0) //on cd?
                    client.player.sendSystemMessage(Component.literal("ult on cd: " + client.player.getAttachedOrCreate(ModAttachments.COOLDOWN_ULT)));

                if (this.abilityUse.consumeClick() && client.player.getAttachedOrCreate(ModAttachments.COOLDOWN_BASIC) == 0) //used basic and no cd?
                    keyUsed = abilityUse;
                else if (this.abilityUse.consumeClick() && client.player.getAttachedOrCreate(ModAttachments.COOLDOWN_BASIC) > 0) //on cd?
                    client.player.sendSystemMessage(Component.literal("basic on cd: " + client.player.getAttachedOrCreate(ModAttachments.COOLDOWN_BASIC)));
            }
            if (keyUsed != null) { //ability successfully used?
                Item useItem = client.player.getActiveItem().getItem(); //get wep

                if (keyUsed.equals(ultUse)) { //ult used
                    if (useItem == ModItems.WEAPON_ENERGY) {
                        client.player.sendSystemMessage(Component.literal("energy ult"));
                    } else if (useItem == ModItems.WEAPON_ENTROPY) {
                        client.player.sendSystemMessage(Component.literal("entropy ult"));
                    } else if (useItem == ModItems.WEAPON_SPACE) {
                        client.player.sendSystemMessage(Component.literal("space ult"));
                    } else if (useItem == ModItems.WEAPON_TIME) {
                        client.player.sendSystemMessage(Component.literal("time ult"));
                    }

                    client.player.setAttached(ModAttachments.COOLDOWN_ULT, ArchTrials.ULT_CD); //set ult cd
                } else if (keyUsed.equals(abilityUse)) { //basic used
                    if (useItem == ModItems.WEAPON_ENERGY) {
                        client.player.sendSystemMessage(Component.literal("energy ability"));
                    } else if (useItem == ModItems.WEAPON_ENTROPY) {
                        client.player.sendSystemMessage(Component.literal("entropy ability"));
                    } else if (useItem == ModItems.WEAPON_SPACE) {
                        client.player.sendSystemMessage(Component.literal("space ability"));
                    } else if (useItem == ModItems.WEAPON_TIME) {
                        client.player.sendSystemMessage(Component.literal("time ability"));
                        TimeBasicServerboundPayload payload = new TimeBasicServerboundPayload(client.player.getId());
                        ClientPlayNetworking.send(payload);
                    }

                    client.player.setAttached(ModAttachments.COOLDOWN_BASIC, ArchTrials.BASIC_CD); //set basic cd
                }
            }
        });
    }
}
