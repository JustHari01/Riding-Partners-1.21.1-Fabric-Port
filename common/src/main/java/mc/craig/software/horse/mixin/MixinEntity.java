/*
 * Modified by JustHari01 on 2026-12-12 for the unofficial Minecraft 1.21.1 Fabric port.
 * Derived from Riding Partners; see README.md and LICENSE for attribution and terms.
 */
package mc.craig.software.horse.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class MixinEntity {

    @Inject(at = @At("HEAD"), method = "canAddPassenger(Lnet/minecraft/world/entity/Entity;)Z", cancellable = true)
    protected void canAddPassenger(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        Entity vehicle = (Entity) (Object) this;
        if (vehicle instanceof Horse horse
            && entity instanceof Player incomingPlayer
            && horse.getPassengers().size() == 1
            && horse.getPassengers().get(0) instanceof Player firstPlayer
            && firstPlayer != incomingPlayer) {
            cir.setReturnValue(true);
        }
    }

}
