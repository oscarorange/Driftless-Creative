package io.github.oscarorange.driftlesscreative;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DriftlessCreative implements ModInitializer {
	public static final String MOD_ID = "driftless-creative";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.player == null)
				return;

			if (!client.player.getAbilities().flying)
				return;

			if (!(client.options.keyUp.isDown() || client.options.keyRight.isDown()
					|| client.options.keyDown.isDown() || client.options.keyLeft.isDown())) {
				client.player.setDeltaMovement(0, client.player.getDeltaMovement().y, 0);
			}

			if (!(client.options.keyJump.isDown() || client.options.keyShift.isDown())) {
				client.player.setDeltaMovement(client.player.getDeltaMovement().x, 0,
						client.player.getDeltaMovement().z);
			}
		});
	}
}