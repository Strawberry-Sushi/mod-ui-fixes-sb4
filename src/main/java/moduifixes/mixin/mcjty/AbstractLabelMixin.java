package moduifixes.mixin.mcjty;

import mcjty.lib.gui.widgets.AbstractLabel;
import moduifixes.Lang;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = AbstractLabel.class, remap = false)
public abstract class AbstractLabelMixin {
    @Redirect(method = {"getDesiredWidth", "drawOffset", "calculateHorizontalOffset"},
            at = @At(value = "FIELD", target = "Lmcjty/lib/gui/widgets/AbstractLabel;text:Ljava/lang/String;", opcode = Opcodes.GETFIELD),
            require = 0)
    private String moduifixes$text(AbstractLabel<?> label) {
        return Lang.mcjty(label.getText());
    }
}
