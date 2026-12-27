package ca.fxco.moreculling.utils;

import ca.fxco.moreculling.MoreCulling;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;

public final class HideAnimalsUtils {

    private HideAnimalsUtils() {}

    /**
     * Client-side only. Animals carrying passengers stay visible so that riding still works.
     */
    public static boolean shouldHide(Entity entity) {
        return entity instanceof Animal
                && entity.level().isClientSide()
                && MoreCulling.CONFIG.hideAnimals
                && !entity.isVehicle();
    }
}
