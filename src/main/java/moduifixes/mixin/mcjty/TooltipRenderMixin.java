package moduifixes.mixin.mcjty;

import java.util.List;

import mcjty.lib.tooltips.ITooltipExtras;
import mcjty.lib.tooltips.TooltipRender;
import moduifixes.Lang;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TooltipRender.class, remap = false)
public abstract class TooltipRenderMixin {
    @Inject(method = "onMakeTooltip", at = @At("HEAD"), cancellable = true, require = 0)
    private void moduifixes$noPadding(ItemTooltipEvent event, CallbackInfo ci) {
        ci.cancel();
    }

    @ModifyArg(method = "onItemTooltipEvent",
            at = @At(value = "INVOKE", target = "Lmcjty/lib/varia/ComponentFactory;literal(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;"),
            require = 0)
    private String moduifixes$helpHint(String text) {
        return Lang.mcjty(text);
    }

    @Inject(method = "onTooltipAddIcons", at = @At("HEAD"), cancellable = true, require = 0)
    private void moduifixes$skipEmpty(RenderTooltipEvent.GatherComponents event, CallbackInfo ci) {
        ItemStack stack = event.getItemStack();
        if (stack.getItem() instanceof ITooltipExtras extras) {
            List<?> items = extras.getItems(stack);
            if (items == null || items.isEmpty()) {
                ci.cancel();
            }
        }
    }
}
