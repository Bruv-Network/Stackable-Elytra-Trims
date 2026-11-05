package com.golem.stackableelytratrims.client;

//? if >=1.21.5 {
import com.golem.stackableelytratrims.StackedTrims;
import dev.kikugie.elytratrims.api.render.ETRenderParameters;
import dev.kikugie.elytratrims.api.render.ETRenderingAPI;
import dev.kikugie.elytratrims.render.impl.ETTrimsRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.trim.ArmorTrim;

import java.util.List;
//? if >=26.3 {
import net.minecraft.client.resources.palette.PalettedTextureManager;

import java.util.ArrayList;
import java.util.function.Supplier;
//?}
//? if <26.1
/*import java.util.function.Function;*/

/**
 * Draws one Elytra Trims trim layer per stacked trim. Elytra Trims only looks at vanilla's trim slot, so each trim takes
 * a turn in that slot while it is drawn, and the slot is put back afterwards. What each turn has to redo depends on when
 * the Elytra Trims version resolves the trim's texture:
 * <ul>
 *   <li>before 4.9: in {@code prepare}, ahead of the wrapped call</li>
 *   <li>4.9 on 26.1 and 26.2: inside {@code render}, ahead of the wrapped call, so the renderer is re-entered</li>
 *   <li>4.9 on 26.3: in {@code buildParameters}, before the renderer runs at all, so ETBuildParametersMixin resolves
 *   every trim's texture there</li>
 * </ul>
 */
public final class ElytraTrimRenderHook {

    private ElytraTrimRenderHook() {}

    //? if >=26.1 {
    private static boolean reentered;
    //?}
    //? if >=26.3 {
    private static boolean capturing;
    private static ItemStack capturedStack;
    private static List<PalettedTextureManager.Handle> capturedHandles = List.of();

    /** Resolves every stacked trim's texture while Elytra Trims' parameters are being built for this stack. */
    public static void capture(ItemStack stack, Supplier<ETRenderParameters> build) {
        if (capturing) return;
        capturedStack = null;
        List<ArmorTrim> trims = StackedTrims.of(stack);
        if (trims.size() <= 1) return;

        ArmorTrim vanilla = stack.get(DataComponents.TRIM);
        List<PalettedTextureManager.Handle> handles = new ArrayList<>(trims.size());
        capturing = true;
        try {
            for (ArmorTrim trim : trims) {
                stack.set(DataComponents.TRIM, trim);
                ETRenderParameters built = build.get();
                if (built != null && built.trimTextureHandle != null) handles.add(built.trimTextureHandle);
            }
        } finally {
            capturing = false;
            restore(stack, vanilla);
        }
        capturedStack = stack;
        capturedHandles = handles;
    }
    //?}

    public static void register() {
        // getType() rather than the field behind it: the field was renamed in 4.9, which crashed the game on startup.
        //? if >=26.3 {
        ETRenderingAPI.wrapRenderCall(ETTrimsRenderer.INSTANCE.getType(), (parameters, collector, original) -> {
            if (reentered || parameters.stack != capturedStack) return original.apply(parameters, collector);

            boolean rendered = false;
            reentered = true;
            try {
                for (PalettedTextureManager.Handle handle : capturedHandles) {
                    ETRenderParameters layer = parameters.clone();
                    layer.trimTextureHandle = handle;
                    rendered = ETTrimsRenderer.INSTANCE.render(layer, collector) || rendered;
                }
            } finally {
                reentered = false;
            }
            return rendered;
        });
        //?} else if >=26.1 {
        /*ETRenderingAPI.wrapRenderCall(ETTrimsRenderer.INSTANCE.getType(), (parameters, collector, original) -> {
            if (reentered) return original.apply(parameters, collector);
            ItemStack stack = parameters.stack;
            List<ArmorTrim> trims = StackedTrims.of(stack);
            if (trims.size() <= 1) return original.apply(parameters, collector);

            ArmorTrim vanilla = stack.get(DataComponents.TRIM);
            boolean rendered = false;
            reentered = true;
            try {
                for (ArmorTrim trim : trims) {
                    stack.set(DataComponents.TRIM, trim);
                    rendered = ETTrimsRenderer.INSTANCE.render(parameters, collector) || rendered;
                }
            } finally {
                reentered = false;
                restore(stack, vanilla);
            }
            return rendered;
        });
        *///?} else if >=1.21.6 {
        /*ETRenderingAPI.wrapRenderCall(ETTrimsRenderer.INSTANCE.getType(), (parameters, target, original) ->
                renderEach(parameters, layer -> original.apply(layer, target)));
        *///?} else {
        /*ETRenderingAPI.wrapRenderCall(ETTrimsRenderer.INSTANCE.getType(), (parameters, original) ->
                renderEach(parameters, original));
        *///?}
    }

    //? if <26.1 {
    /*private static boolean renderEach(ETRenderParameters parameters, Function<ETRenderParameters, Boolean> draw) {
        ItemStack stack = parameters.stack();
        List<ArmorTrim> trims = StackedTrims.of(stack);
        if (trims.size() <= 1) return draw.apply(parameters);

        ArmorTrim vanilla = stack.get(DataComponents.TRIM);
        boolean rendered = false;
        try {
            for (ArmorTrim trim : trims) {
                stack.set(DataComponents.TRIM, trim);
                rendered = draw.apply(ETTrimsRenderer.INSTANCE.prepare(parameters)) || rendered;
            }
        } finally {
            restore(stack, vanilla);
        }
        return rendered;
    }
    *///?}

    private static void restore(ItemStack stack, ArmorTrim vanilla) {
        if (vanilla != null) {
            stack.set(DataComponents.TRIM, vanilla);
        } else {
            stack.remove(DataComponents.TRIM);
        }
    }
}
//?}
