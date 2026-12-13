package net.entropyentertainment.client.events;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

@FunctionalInterface
public interface PlayerMainHandChangeCallback {
    Event<PlayerMainHandChangeCallback> EVENT = EventFactory.createArrayBacked(PlayerMainHandChangeCallback.class, 
        (listeners) -> (player, oldStack, newStack) -> {
            for(PlayerMainHandChangeCallback listener : listeners ){
                listener.onChange(player, oldStack, newStack);
            }   
        });

        void onChange(Player player, ItemStack oldStack, ItemStack newStack);
}