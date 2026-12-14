package com.architect.entity.custom;

import com.architect.ArchTrials;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class TimeShadeEntity extends Entity {
    private int lifetime = ArchTrials.TIME_SHADE_LIFETIME;

    public TimeShadeEntity(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {

    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {

    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {

    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() && lifetime == 0)
            this.kill((ServerLevel) this.level()); //kill the shade once its lifetime runs out

        lifetime--; //decrease lifetime every tick (lifetime in ticks)
    }

    public int getLifetime() {
        return lifetime;
    }

    public void setLifetime(int lifetime) {
        this.lifetime = lifetime;
    }
}
