package com.lowdragmc.lowdraglib2.gui.ui.rendering.batch;

import com.mojang.blaze3d.platform.GlStateManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
final class GlStateBackup {
    boolean blendEnabled;
    int blendSrcRgb, blendDestRgb, blendSrcAlpha, blendDestAlpha;
    boolean depthEnabled, depthMask;
    int depthFunc;
    boolean cullEnabled;
    boolean polyOffsetFillEnabled, polyOffsetLineEnabled;
    float polyOffsetFactor, polyOffsetUnits;
    boolean colorLogicEnabled;
    int colorLogicOp;
    int stencilFuncFunc, stencilFuncRef, stencilFuncMask, stencilMask;
    int stencilFail, stencilZFail, stencilZPass;
    boolean scissorEnabled;
    boolean colorMaskRed, colorMaskGreen, colorMaskBlue, colorMaskAlpha;

    void capture() {
        blendEnabled = GlStateManager.BLEND.mode.enabled;
        blendSrcRgb = GlStateManager.BLEND.srcRgb;
        blendDestRgb = GlStateManager.BLEND.dstRgb;
        blendSrcAlpha = GlStateManager.BLEND.srcAlpha;
        blendDestAlpha = GlStateManager.BLEND.dstAlpha;
        depthEnabled = GlStateManager.DEPTH.mode.enabled;
        depthMask = GlStateManager.DEPTH.mask;
        depthFunc = GlStateManager.DEPTH.func;
        cullEnabled = GlStateManager.CULL.enable.enabled;
        polyOffsetFillEnabled = GlStateManager.POLY_OFFSET.fill.enabled;
        polyOffsetLineEnabled = GlStateManager.POLY_OFFSET.line.enabled;
        polyOffsetFactor = GlStateManager.POLY_OFFSET.factor;
        polyOffsetUnits = GlStateManager.POLY_OFFSET.units;
        colorLogicEnabled = GlStateManager.COLOR_LOGIC.enable.enabled;
        colorLogicOp = GlStateManager.COLOR_LOGIC.op;
        stencilFuncFunc = GlStateManager.STENCIL.func.func;
        stencilFuncRef = GlStateManager.STENCIL.func.ref;
        stencilFuncMask = GlStateManager.STENCIL.func.mask;
        stencilMask = GlStateManager.STENCIL.mask;
        stencilFail = GlStateManager.STENCIL.fail;
        stencilZFail = GlStateManager.STENCIL.zfail;
        stencilZPass = GlStateManager.STENCIL.zpass;
        scissorEnabled = GlStateManager.SCISSOR.mode.enabled;
        colorMaskRed = GlStateManager.COLOR_MASK.red;
        colorMaskGreen = GlStateManager.COLOR_MASK.green;
        colorMaskBlue = GlStateManager.COLOR_MASK.blue;
        colorMaskAlpha = GlStateManager.COLOR_MASK.alpha;
    }

    void restore() {
        GlStateManager.BLEND.mode.setEnabled(blendEnabled);
        GlStateManager._blendFuncSeparate(blendSrcRgb, blendDestRgb, blendSrcAlpha, blendDestAlpha);
        GlStateManager.DEPTH.mode.setEnabled(depthEnabled);
        GlStateManager._depthMask(depthMask);
        GlStateManager._depthFunc(depthFunc);
        GlStateManager.CULL.enable.setEnabled(cullEnabled);
        GlStateManager.POLY_OFFSET.fill.setEnabled(polyOffsetFillEnabled);
        GlStateManager.POLY_OFFSET.line.setEnabled(polyOffsetLineEnabled);
        GlStateManager._polygonOffset(polyOffsetFactor, polyOffsetUnits);
        GlStateManager.COLOR_LOGIC.enable.setEnabled(colorLogicEnabled);
        GlStateManager._logicOp(colorLogicOp);
        var func = GlStateManager.STENCIL.func;
        if (func.func != stencilFuncFunc || func.ref != stencilFuncRef || func.mask != stencilFuncMask) {
            GlStateManager._stencilFunc(stencilFuncFunc, stencilFuncRef, stencilFuncMask);
        }
        GlStateManager._stencilMask(stencilMask);
        GlStateManager._stencilOp(stencilFail, stencilZFail, stencilZPass);
        GlStateManager.SCISSOR.mode.setEnabled(scissorEnabled);
        GlStateManager._colorMask(colorMaskRed, colorMaskGreen, colorMaskBlue, colorMaskAlpha);
    }
}
