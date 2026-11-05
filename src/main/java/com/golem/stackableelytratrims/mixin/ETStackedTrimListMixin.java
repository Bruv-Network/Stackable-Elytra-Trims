package com.golem.stackableelytratrims.mixin;

//? if <1.21.2 {
/*import com.golem.stackableelytratrims.StackedTrims;
import dev.kikugie.elytratrims.common.compat.StackedArmorTrimsCompat;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/^* Elytra Trims 3 already draws a whole list of trims, and asks this class for it. Hand it the stacked ones. ^/
@Mixin(value = StackedArmorTrimsCompat.class, remap = false)
public abstract class ETStackedTrimListMixin {

    @Inject(method = "getTrimList", at = @At("HEAD"), cancellable = true)
    private void stackableelytratrims$stackedTrims(RegistryAccess registries, ItemStack stack, CallbackInfoReturnable<List<ArmorTrim>> cir) {
        //? if >=1.20.5 {
        /^List<ArmorTrim> trims = StackedTrims.of(stack);
        ^///?} else {
        List<ArmorTrim> trims = StackedTrims.of(registries, stack);
        //?}
        if (trims.size() > 1) cir.setReturnValue(trims);
    }
}
*///?}
