package moduifixes.mixin.mcjty;

import java.util.List;

import mcjty.lib.gui.Window;
import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Window.class, remap = false)
public abstract class WindowMixin {
    @Inject(method = "getTooltips", at = @At("RETURN"), cancellable = true, require = 0)
    private void moduifixes$tooltips(CallbackInfoReturnable<List<String>> cir) {
        List<String> in = cir.getReturnValue();
        List<String> out = Lang.mcjtyLines(in);
        if (out != in) {
            cir.setReturnValue(out);
        }
    }
}
