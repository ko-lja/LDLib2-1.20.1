package com.lowdragmc.lowdraglib2.core.mixins.ui.render;

import com.lowdragmc.lowdraglib2.gui.ui.rendering.UIRenderProfiler;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.VertexSorting;
import net.minecraft.client.renderer.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderType.class)
public abstract class RenderTypeMixin {

    @Inject(method = "end", at = @At("HEAD"))
    private void ldlib2$enterDraw(BufferBuilder bufferBuilder, VertexSorting quadSorting, CallbackInfo ci) {
        if (!bufferBuilder.building()) return;
        UIRenderProfiler.onRenderTypeDraw((RenderType) (Object) this);
    }

    @Inject(method = "end", at = @At("RETURN"))
    private void ldlib2$exitDraw(BufferBuilder bufferBuilder, VertexSorting quadSorting, CallbackInfo ci) {
        UIRenderProfiler.onRenderTypeDrawEnd();
    }
}
