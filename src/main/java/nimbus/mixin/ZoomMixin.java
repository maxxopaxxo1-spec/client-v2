package nimbus.mixin;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import nimbus.Nimbus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(GameRenderer.class)
public class ZoomMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void nimbus$zoom(Camera c, float pt, boolean use, CallbackInfoReturnable<Float> cir) {
        if (use && Nimbus.on("Zoom") && Nimbus.zoomKey.isDown()) cir.setReturnValue(cir.getReturnValue() / 4f);
    }
}
