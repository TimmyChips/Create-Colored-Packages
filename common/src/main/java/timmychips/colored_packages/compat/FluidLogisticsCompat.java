package timmychips.colored_packages.compat;

import dev.architectury.platform.Platform;

public class FluidLogisticsCompat {
    public static final String VIBRANT_VAULTS_ID = "fluidlogistics";
    public static boolean HAS_FLUID_LOGISTICS;

    static {
        HAS_FLUID_LOGISTICS = Platform.isModLoaded(VIBRANT_VAULTS_ID);
    }
}
