package com.architect.item.custom;

import dev.chocoboy.cascade.Vfx;
import dev.chocoboy.cascade.engine.emitter.ShapeSpec;
import dev.chocoboy.cascade.engine.tween.Easings;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class TestItem extends Item {
    public TestItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide()) {
            Vfx.emitter()
                    .shape(ShapeSpec.sphere(0.5f))
                    .count(200).lifetime(40).speed(0.8f)
                    .size(0.25f, 0f, Easings.EASE_OUT_QUAD)
                    .gradient(Easings.LINEAR, 0xFFCC33, 0xFF3300)
                    .play((ServerLevel) level, player.getClientPosition());

            Vfx.light((ServerLevel) level, player.getClientPosition(), 0x5500FF, 1, 50);
            Vfx.beam().play((ServerLevel) level, player.getLookAngle(), new Vec3(player.xOld + 10, player.yOld, player.zOld));
        }
        return super.use(level, player, hand);
    }
}
