package moduifixes.mixin.mcjty;

import mcjty.lib.builder.TooltipBuilder;
import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = TooltipBuilder.class, remap = false)
public abstract class TooltipBuilderMixin {
    @ModifyArg(method = "lambda$addLines$0",
            at = @At(value = "INVOKE", target = "Lmcjty/lib/varia/ComponentFactory;literal(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;"),
            require = 0)
    private static String moduifixes$repeating(String text) {
        return Lang.mcjtyParam(text);
    }

    @ModifyArg(method = "addLines",
            at = @At(value = "INVOKE", target = "Lmcjty/lib/varia/ComponentFactory;literal(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;"),
            require = 0)
    private String moduifixes$parameter(String text) {
        return Lang.mcjtyParam(text);
    }
}
