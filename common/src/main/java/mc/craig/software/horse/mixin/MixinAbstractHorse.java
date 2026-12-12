package mc.craig.software.horse.mixin;

import mc.craig.software.horse.HorseRider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.animal.horse.Horse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractHorse.class)
public class MixinAbstractHorse {

    @Inject(at = @At("RETURN"), method = "positionRider(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity$MoveFunction;)V")
    private void ridingPartners$positionSecondRider(Entity rider, Entity.MoveFunction moveFunction, CallbackInfo ci) {
        AbstractHorse abstractHorse = (AbstractHorse) (Object) this;
        if (abstractHorse instanceof Horse horse) {
            HorseRider.positionSecondRider(horse, rider, moveFunction);
        }
    }

}
