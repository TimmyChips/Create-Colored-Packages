package timmychips.colored_packages.neoforge.mixin.compat.fluidlogistic;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.yision.fluidlogistics.content.equipment.handPointer.PackagerTargetHelper;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import timmychips.colored_packages.content.logistics.DyedPackagerBlockEntity;
import timmychips.colored_packages.neoforge.content.logistics.packager.DyedPackagerBlockForge;

@Mixin(PackagerTargetHelper.class)
public class PackagerTargetHelperMixin {
    @ModifyReturnValue(method = "isToggleTarget", at = @At(value = "RETURN"))
    private static boolean isDyedToggleTarget(boolean original, BlockEntity blockEntity, BlockState state) {

        if (blockEntity instanceof DyedPackagerBlockEntity
                && state.getBlock() instanceof DyedPackagerBlockForge
                && state.hasProperty(DyedPackagerBlockForge.POWERED)) {
            return true;
        }

        else return original;
    }
}
