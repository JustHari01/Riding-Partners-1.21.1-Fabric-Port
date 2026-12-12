/*
 * Modified by JustHari01 on 2026-12-12 for the unofficial Minecraft 1.21.1 Fabric port.
 * Derived from Riding Partners; see README.md and LICENSE for attribution and terms.
 */
package mc.craig.software.horse.mixin;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Horse.class)
public class MixinHorse {

    @Inject(at = @At("HEAD"), method = "mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;", cancellable = true)
    public void mobInteract(Player player, InteractionHand interactionHand, CallbackInfoReturnable<InteractionResult> cir) {
        Horse horse = (Horse) (Object) this;
        if(horse.getPassengers().size() == 1){
            horse.doPlayerRide(player);
            player.startRiding(horse, true);
            cir.setReturnValue(InteractionResult.sidedSuccess(horse.level().isClientSide));
        }
    }

}
