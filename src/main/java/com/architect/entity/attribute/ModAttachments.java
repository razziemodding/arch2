package com.architect.entity.attribute;

import com.architect.ArchTrials;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.codec.ByteBufCodecs;

public class ModAttachments {
    public static final AttachmentType<Integer> COOLDOWN_BASIC = AttachmentRegistry.create(
            ArchTrials.id("cd_basic"), integerBuilder -> integerBuilder.initializer(() -> 0)
                    .persistent(Codec.INT)
                    .copyOnDeath()
                    .syncWith(ByteBufCodecs.VAR_INT, AttachmentSyncPredicate.targetOnly())
    );

    public static final AttachmentType<Integer> COOLDOWN_ULT = AttachmentRegistry.create(
            ArchTrials.id("cd_ult"), integerBuilder -> integerBuilder.initializer(() -> 0)
                    .persistent(Codec.INT)
                    .copyOnDeath()
                    .syncWith(ByteBufCodecs.VAR_INT, AttachmentSyncPredicate.targetOnly())
    );

    public static void regAttachments() {
        ArchTrials.LOGGER.info("The Architect gives you essence.");
    }
}
