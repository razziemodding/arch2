package com.architect.event;

import com.architect.ArchTrials;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record TimeBasicServerboundPayload(int entityId) implements CustomPacketPayload {
    public static final Identifier TIME_BASIC_PAYLOAD_ID = ArchTrials.id("time_basic");
    public static final CustomPacketPayload.Type<TimeBasicServerboundPayload> TYPE = new CustomPacketPayload.Type<>(TIME_BASIC_PAYLOAD_ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, TimeBasicServerboundPayload> CODEC = StreamCodec.composite(ByteBufCodecs.INT, TimeBasicServerboundPayload::entityId, TimeBasicServerboundPayload::new);


    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
