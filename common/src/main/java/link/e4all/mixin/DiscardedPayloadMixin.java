package link.e4all.mixin;

import link.e4all.voice.VoiceControlPayload;
import net.minecraft.network.FriendlyByteBuf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.network.protocol.common.custom.DiscardedPayload")
public class DiscardedPayloadMixin {

    @Inject(method = "lambda$codec$1", at = @At("HEAD"), require = 0, remap = false)
    private static void e4all$captureVoicePayload(int maxSize, @Coerce Object id, FriendlyByteBuf buf,
                                                  CallbackInfoReturnable<Object> cir) {
        try {
            VoiceControlPayload.beginCapture(id, buf);
        } catch (Throwable ignored) {
        }
    }

    @Inject(method = "lambda$codec$1", at = @At("RETURN"), require = 0, remap = false)
    private static void e4all$finishCaptureVoicePayload(int maxSize, @Coerce Object id, FriendlyByteBuf buf,
                                                        CallbackInfoReturnable<Object> cir) {
        try {
            VoiceControlPayload.finishCapture(cir.getReturnValue());
        } catch (Throwable ignored) {
        }
    }
}
