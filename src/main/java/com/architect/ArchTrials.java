package com.architect;

import com.architect.attribute.ModAttachments;
import com.architect.entity.ModEntities;
import com.architect.event.TimeBasicServerboundPayload;
import com.architect.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArchTrials implements ModInitializer {
	/*todo:
	   KILL RUBY
	   end rod particles around timeshade
	*/

	public static final String MOD_ID = "arch2";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final int ULT_CD = secondsToTicks(5);
	public static final int BASIC_CD = secondsToTicks(5);

	public static final int TIME_SHADE_LIFETIME = secondsToTicks(5);

	@Override
	public void onInitialize() {
		LOGGER.info("The Architect has returned.");

		//class registry
		ModItems.regItems();
		ModAttachments.regAttachments();
		ModEntities.regModEntities();

		//packet registry
		PayloadTypeRegistry.serverboundPlay().register(TimeBasicServerboundPayload.TYPE, TimeBasicServerboundPayload.CODEC);

		//time basic ability
		ServerPlayNetworking.registerGlobalReceiver(TimeBasicServerboundPayload.TYPE, ((payload, context) -> {
			ServerLevel level = context.player().level();
			Entity player = level.getEntity(payload.entityId());

			ArchTrials.LOGGER.info("hello");

			BlockPos spawnLoc = new BlockPos(player.getBlockX(), player.getBlockY(), player.getBlockZ());

			Entity shade = ModEntities.TIMESHADE.spawn(level, spawnLoc, EntitySpawnReason.EVENT);

			level.addFreshEntity(shade);

		}));
	}

	//called whenever i need an identifier
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	//in the name
	public static int secondsToTicks(int sec) {return sec*20;}
}
