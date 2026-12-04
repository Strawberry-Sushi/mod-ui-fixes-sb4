package moduifixes.mixin.refinedtypes;

import java.util.Locale;

import com.ultramega.refinedtypes.type.Type;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Type.class, remap = false)
public abstract class TypeMixin {
    @Shadow
    @Final
    private String name;

    @Inject(method = "getDisplayName", at = @At("HEAD"), cancellable = true, require = 0)
    private void moduifixes$translatable(CallbackInfoReturnable<Component> cir) {
        if (name != null) {
            cir.setReturnValue(Component.translatableWithFallback(
                    "misc.refinedtypes.resource_type." + name.toLowerCase(Locale.ROOT), name));
        }
    }
}
