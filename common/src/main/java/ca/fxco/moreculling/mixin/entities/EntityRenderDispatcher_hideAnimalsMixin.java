package ca.fxco.moreculling.mixin.entities;

import ca.fxco.moreculling.utils.HideAnimalsUtils;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcher_hideAnimalsMixin {

    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void moreculling$hideAnimals(Entity entity, Frustum frustum, double camX, double camY, double camZ,
                                         CallbackInfoReturnable<Boolean> cir) {
        if (HideAnimalsUtils.shouldHide(entity)) {
            cir.setReturnValue(false);
        }
    }
}
