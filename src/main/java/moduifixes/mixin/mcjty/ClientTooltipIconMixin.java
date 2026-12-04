package moduifixes.mixin.mcjty;

import java.util.List;

import mcjty.lib.tooltips.ClientTooltipIcon;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ClientTooltipIcon.class, remap = false)
public abstract class ClientTooltipIconMixin {
    @Shadow
    protected List<Pair<ItemStack, Integer>> itemStack;

    @Shadow
    protected int itemsPerLine;

    @Shadow
    private static void renderItemCount(Font font, int x, int y, int count, int extra) {
        throw new AssertionError();
    }

    @Inject(method = "getHeight", at = @At("HEAD"), cancellable = true, require = 0)
    private void moduifixes$height(CallbackInfoReturnable<Integer> cir) {
        if (itemsPerLine <= 0) {
            return;
        }
        int rows = (itemStack.size() + itemsPerLine - 1) / itemsPerLine;
        cir.setReturnValue(Math.max(1, rows * 20 + 2));
    }

    @Inject(method = "renderImage", at = @At("HEAD"), cancellable = true, require = 0)
    private void moduifixes$render(Font font, int x, int y, GuiGraphics graphics, CallbackInfo ci) {
        if (itemsPerLine <= 0) {
            return;
        }
        int i = 0;
        for (Pair<ItemStack, Integer> pair : itemStack) {
            int ix = x + Math.floorMod(i, itemsPerLine) * 21;
            int iy = y + 2 + Math.floorDiv(i, itemsPerLine) * 20;
            graphics.renderItem(pair.getLeft(), ix, iy, ix * iy * 31);
            graphics.renderItemDecorations(Minecraft.getInstance().font, pair.getLeft(), ix, iy, "");
            renderItemCount(font, ix, iy + 20, pair.getLeft().getCount(), pair.getRight());
            i++;
        }
        ci.cancel();
    }
}
