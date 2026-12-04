package moduifixes.mixin.custommachinery;

import fr.frinn.custommachinery.impl.util.Range;
import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = Range.class, remap = false)
public abstract class RangeMixin {
    @ModifyConstant(method = "toFormattedString", constant = @Constant(stringValue = " or "), require = 0)
    private String moduifixes$or(String original) {
        return Lang.getOr("moduifixes.custommachinery.range.or", original);
    }
}
