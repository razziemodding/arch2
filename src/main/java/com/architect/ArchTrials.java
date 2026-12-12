package com.architect;

import com.architect.entity.attribute.ModAttachments;
import com.architect.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArchTrials implements ModInitializer {
	/*todo:
	   KILL RUBY
	*/

	public static final String MOD_ID = "arch2";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final int ULT_CD = secondsToTicks(5);
	public static final int BASIC_CD = secondsToTicks(5);

	@Override
	public void onInitialize() {
		LOGGER.info("The Architect has returned.");

		ModItems.regItems();
		ModAttachments.regAttachments();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static int secondsToTicks(int sec) {return sec*20;}
}
