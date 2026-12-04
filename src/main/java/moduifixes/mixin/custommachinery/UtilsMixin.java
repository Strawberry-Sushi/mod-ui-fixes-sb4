package moduifixes.mixin.custommachinery;

import fr.frinn.custommachinery.common.util.PartialBlockState;
import fr.frinn.custommachinery.common.util.Utils;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.ModList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = Utils.class, remap = false)
public abstract class UtilsMixin {
    @Redirect(method = "blockIngredientName",
            at = @At(value = "INVOKE", target = "Lfr/frinn/custommachinery/common/util/PartialBlockState;getName()Lnet/minecraft/network/chat/MutableComponent;"),
            require = 0)
    private static MutableComponent moduifixes$nameWithMod(PartialBlockState state) {
        MutableComponent name = state.getName();
        try {
            ResourceLocation id = BuiltInRegistries.BLOCK.getKey(state.getBlockState().getBlock());
            String ns = id.getNamespace();
            String mod = ModList.get().getModContainerById(ns)
                    .map(c -> c.getModInfo().getDisplayName())
                    .orElse(ns);
            return Component.empty().append(name)
                    .append(Component.literal(" (" + mod + ")").withStyle(ChatFormatting.GRAY));
        } catch (Throwable t) {
            return name;
        }
    }
}
