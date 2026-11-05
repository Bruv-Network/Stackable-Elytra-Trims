package com.golem.stackableelytratrims.mixin;

//? if >=1.21.2 && <1.21.5 {
/*import com.golem.stackableelytratrims.StackedTrims;
import dev.kikugie.elytratrims.render.ETRenderParameters;
import dev.kikugie.elytratrims.render.ETTrimsRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/^* The 4.0 alpha, the only Elytra Trims for 1.21.4, predates the rendering API: wrap its trim renderer directly. ^/
@Mixin(value = ETTrimsRenderer.class, remap = false)
public abstract class ETAlphaTrimsRendererMixin {

    @Unique
    private static boolean stackableelytratrims$reentered;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void stackableelytratrims$renderEach(ETRenderParameters parameters, CallbackInfoReturnable<Boolean> cir) {
        if (stackableelytratrims$reentered) return;
        ItemStack stack = parameters.getStack();
        List<ArmorTrim> trims = StackedTrims.of(stack);
        if (trims.size() <= 1) return;

        ArmorTrim vanilla = stack.get(DataComponents.TRIM);
        boolean rendered = false;
        stackableelytratrims$reentered = true;
        try {
            for (ArmorTrim trim : trims) {
                stack.set(DataComponents.TRIM, trim);
                rendered = ETTrimsRenderer.INSTANCE.render(parameters) || rendered;
            }
        } finally {
            stackableelytratrims$reentered = false;
            if (vanilla != null) {
                stack.set(DataComponents.TRIM, vanilla);
            } else {
                stack.remove(DataComponents.TRIM);
            }
        }
        cir.setReturnValue(rendered);
    }
}
*///?}
