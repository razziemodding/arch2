package com.architect.entity;

import com.architect.ArchTrials;
import com.architect.entity.custom.TimeShadeEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> TIMESHADE_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            ArchTrials.id("timeshade")
    );

    public static final EntityType<TimeShadeEntity> TIMESHADE = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            ArchTrials.id("timeshade"),
            EntityType.Builder.of(TimeShadeEntity::new, MobCategory.MISC).sized(1f, 1f).build(TIMESHADE_KEY));

    public static void regModEntities() {
        ArchTrials.LOGGER.info("The Architect gives you company.");
    }
}
