package ca.fxco.moreculling.mixin.entities;

import ca.fxco.moreculling.utils.HideAnimalsUtils;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public class ClientLevel_hideAnimalsMixin {

    @Inject(method = "tickNonPassenger", at = @At("HEAD"), cancellable = true)
    private void moreculling$skipHiddenAnimals(Entity entity, CallbackInfo ci) {
        if (HideAnimalsUtils.shouldHide(entity)) {
            ci.cancel();
        }
    }
}
