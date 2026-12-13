package net.entropyentertainment.client;

import net.entropyentertainment.client.events.PlayerMainHandChangeCallback;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.component.CustomData;

public class AnimationsApiClient implements ClientModInitializer {
	
	@Override
	public void onInitializeClient() {
		PlayerMainHandChangeCallback.EVENT.register((player, oldStack, newStack) -> {
			CustomData customData = newStack.get(DataComponents.CUSTOM_DATA);
			if(customData != null){
				CompoundTag tag = customData.copyTag();
				player.sendSystemMessage(Component.literal("id: " + tag.getStringOr("id", "")));
			}
		});
	}
}