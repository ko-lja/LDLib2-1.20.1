package com.lowdragmc.lowdraglib2.core.mixins.uitest;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.lowdragmc.lowdraglib2.uitest.record.VideoClock;
import net.minecraft.Util;
import net.minecraft.client.Timer;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Advances partial ticks by the exact time between two video frames while a take records. Vanilla counts whole
 * milliseconds, which at a tenth of the speed makes consecutive frames advance by 1 ms and 2 ms in turn: motion
 * visibly stutters.
 */
@Mixin(Timer.class)
public class TimerMixin {

    @Shadow
    @Final
    private float msPerTick;

    @Unique
    private long ldlib2$lastNanos;

    @WrapOperation(method = "advanceTime(J)I", at = @At(value = "FIELD", opcode = Opcodes.PUTFIELD,
            target = "Lnet/minecraft/client/Timer;tickDelta:F"))
    private void ldlib2$exactTime(Timer timer, float ticks, Operation<Void> original) {
        long now = Util.getNanos();
        original.call(timer, VideoClock.isStepping() && ldlib2$lastNanos != 0 ? (now - ldlib2$lastNanos) / 1e6f / msPerTick : ticks);
        ldlib2$lastNanos = now;
    }
}
