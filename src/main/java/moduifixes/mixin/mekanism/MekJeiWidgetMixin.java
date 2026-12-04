package moduifixes.mixin.mekanism;

import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.gauge.GuiTankGauge;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "mekanism.client.recipe_viewer.jei.MekJeiWidget", remap = false)
public abstract class MekJeiWidgetMixin {
    @Shadow
    @Final
    private GuiElement element;

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true, require = 0)
    private void moduifixes$passGaugeClick(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
        if (element instanceof GuiTankGauge<?, ?>) {
            cir.setReturnValue(false);
        }
    }
}
