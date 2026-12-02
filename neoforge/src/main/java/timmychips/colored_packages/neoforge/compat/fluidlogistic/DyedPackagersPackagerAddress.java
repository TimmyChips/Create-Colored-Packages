package timmychips.colored_packages.neoforge.compat.fluidlogistic;

import com.tterrag.registrate.util.entry.BlockEntry;
import com.yision.fluidlogistics.api.handpointer.PackagerAddresses;
import net.zlt.create_vibrant_vaults.block.ModBlocks;
import net.zlt.create_vibrant_vaults.block.VibrantPackagerBlock;
import timmychips.colored_packages.AllDyedBlocks;
import timmychips.colored_packages.compat.FluidLogisticsCompat;
import timmychips.colored_packages.compat.VibrantVaultsCompat;
import timmychips.colored_packages.content.logistics.packager.IPackagerConverter;
import timmychips.colored_packages.neoforge.compat.vibrantvaults.VibrantVaultsPackagerConverter;

public class DyedPackagersPackagerAddress {

    /**
     * Register Dyed Packagers to FluidLogistic's PackagerAddresses for the clipboard
     */
    public static void register() {
        if (FluidLogisticsCompat.HAS_FLUID_LOGISTICS) {
            PackagerAddresses.register(AllDyedBlocks.DYED_PACKAGER);
            PackagerAddresses.register(AllDyedBlocks.DYED_REPACKAGER);

            // Vibrant Vaults Packagers
            if (VibrantVaultsCompat.HAS_VIBRANT_VAULTS) {
                for (BlockEntry<VibrantPackagerBlock> vibrantPackager : ModBlocks.VIBRANT_PACKAGERS) {
                    PackagerAddresses.register(vibrantPackager);
                }
            }
        }
    }
}
