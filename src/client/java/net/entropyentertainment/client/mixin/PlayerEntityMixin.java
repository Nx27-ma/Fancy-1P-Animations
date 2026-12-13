package net.entropyentertainment.client.mixin;

import net.entropyentertainment.client.events.PlayerMainHandChangeCallback;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.item.ItemStack;

@Mixin(Player.class)
public abstract class PlayerEntityMixin {
    @Unique private ItemStack lastMainHand = ItemStack.EMPTY;

    @Inject(method = "tick", at = @At("TAIL"))
    private void checkMainHand(CallbackInfo ci) {
        Player self = (Player)(Object)this;
        ItemStack current = self.getMainHandItem();
        if (!ItemStack.isSameItem(current, lastMainHand)) {
            PlayerMainHandChangeCallback.EVENT.invoker().onChange(self, lastMainHand, current);
            lastMainHand = current.copy();
        }
    }
}