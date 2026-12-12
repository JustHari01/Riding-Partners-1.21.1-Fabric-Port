/*
 * Modified by JustHari01 on 2026-12-12 for the unofficial Minecraft 1.21.1 Fabric port.
 * Derived from Riding Partners; see README.md and LICENSE for attribution and terms.
 */
package mc.craig.software.horse;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class HorseRider {
    public static final String MOD_ID = "riding_partners";

    public static float getOffset() {
        return -0.6F;
    }

    public static void positionSecondRider(Horse horse, Entity rider, Entity.MoveFunction moveFunction) {
        if (!(rider instanceof Player)
            || horse.getPassengers().size() != 2
            || !(horse.getPassengers().get(0) instanceof Player)
            || horse.getPassengers().get(1) != rider) {
            return;
        }

        Vec3 rearOffset = new Vec3(0.0, 0.0, getOffset()).yRot(-horse.yBodyRot * 0.017453292F);
        moveFunction.accept(rider, rider.getX() + rearOffset.x, rider.getY(), rider.getZ() + rearOffset.z);
    }


}
