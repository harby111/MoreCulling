package ca.fxco.moreculling.mixin.entities;

import ca.fxco.moreculling.utils.HideAnimalsUtils;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntity_hideAnimalsMixin {

    @Inject(method = "isPickable", at = @At("HEAD"), cancellable = true)
    private void moreculling$ignoreHiddenAnimals(CallbackInfoReturnable<Boolean> cir) {
        if (HideAnimalsUtils.shouldHide((LivingEntity) (Object) this)) {
            cir.setReturnValue(false);
        }
    }
}
