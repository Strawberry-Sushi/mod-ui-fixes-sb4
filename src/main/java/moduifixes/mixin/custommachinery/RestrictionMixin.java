package moduifixes.mixin.custommachinery;

import fr.frinn.custommachinery.impl.util.Restriction;
import moduifixes.Lang;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Restriction.class, remap = false)
public abstract class RestrictionMixin {
    private static final String KEY = "moduifixes.custommachinery.range.";

    @Inject(method = "toFormattedString", at = @At("HEAD"), cancellable = true, require = 0)
    private void moduifixes$translate(CallbackInfoReturnable<String> cir) {
        if (Lang.get(KEY + "greater") == null) {
            return;
        }
        try {
            Restriction<?> self = (Restriction<?>) (Object) this;
            Object lo = self.lowerBound();
            Object hi = self.upperBound();
            String text;
            if (lo == null && hi == null) {
                text = Lang.getOr(KEY + "any", "Any");
            } else if (hi == null) {
                text = moduifixes$lower(lo, self.lowerBoundInclusive());
            } else if (lo == null) {
                text = moduifixes$upper(hi, self.upperBoundInclusive());
            } else if (lo.equals(hi)) {
                text = moduifixes$format("only", lo);
            } else {
                text = String.format(Lang.getOr(KEY + "between", "%s %s"),
                        moduifixes$lower(lo, self.lowerBoundInclusive()),
                        moduifixes$upper(hi, self.upperBoundInclusive()));
            }
            cir.setReturnValue(text);
        } catch (Throwable ignored) {
        }
    }

    private static String moduifixes$lower(Object value, boolean inclusive) {
        return moduifixes$format(inclusive ? "from" : "greater", value);
    }

    private static String moduifixes$upper(Object value, boolean inclusive) {
        return moduifixes$format(inclusive ? "up_to" : "less", value);
    }

    private static String moduifixes$format(String name, Object value) {
        return String.format(Lang.getOr(KEY + name, "%s"), value);
    }
}
