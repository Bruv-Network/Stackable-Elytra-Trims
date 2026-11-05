package com.golem.stackableelytratrims.mixin;

//? if >=26.3 {
import com.golem.stackableelytratrims.client.ElytraTrimRenderHook;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kikugie.elytratrims.api.render.ETRenderParameters;
import dev.kikugie.elytratrims.render.ETRenderingActionsKt;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/** On 26.3 Elytra Trims resolves the trim texture here, with the private lookups of the vanilla renderer in reach. */
@Mixin(value = ETRenderingActionsKt.class, remap = false)
public abstract class ETBuildParametersMixin {

    @Inject(method = "buildParameters", at = @At("RETURN"))
    private static void stackableelytratrims$captureStackedTextures(
            EquipmentLayerRenderer renderer, EquipmentClientInfo.LayerType layerType, List<EquipmentClientInfo.Layer> layers,
            EquipmentClientInfo info, Model<Object> model, Object state, ItemStack stack, PoseStack matrices,
            Identifier texture, int light, int overlay, int outline, CallbackInfoReturnable<ETRenderParameters> cir) {
        ElytraTrimRenderHook.capture(stack, () -> ETRenderingActionsKt.buildParameters(
                renderer, layerType, layers, info, model, state, stack, matrices, texture, light, overlay, outline));
    }
}
//?}
