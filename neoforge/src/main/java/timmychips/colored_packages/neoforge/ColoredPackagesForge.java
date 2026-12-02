package timmychips.colored_packages.neoforge;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import timmychips.colored_packages.AllDyedArmInteractionPointTypes;
import timmychips.colored_packages.ColoredPackages;
import timmychips.colored_packages.compat.VibrantVaultsCompat;
import timmychips.colored_packages.neoforge.compat.fluidlogistic.DyedPackagersPackagerAddress;

@Mod(ColoredPackages.MOD_ID)
public final class ColoredPackagesForge {
    public ColoredPackagesForge(IEventBus bus) {
        // Run our common setup.
        ColoredPackages.REGISTRATE.registerEventListeners(bus);
        ColoredPackages.init();
        AllDyedBlockEntityTypesForge.register();
        AllPackageEntityTypesForge.register();
        DyedPackagersPackagerAddress.register(); // Register DyedPackagers (and/or Vibrant Vaults) to FluidLogistics
        bus.addListener(AllPackageEntityTypesForge::registerEntityAttributes);
        bus.addListener(ModifyCreativeMenuForge::addTaggedPackagesForge);
        // Reload listener
        bus.addListener(AllCapabilitiesEvent::register);
        bus.addListener(ColoredPackagesForge::onRegister);
        //
        bus.addListener(ColoredPackagesForge::registerMisc);
        // Client bus listener
        bus.addListener(ColoredPackagesClientForge::init);
    }

    // After registering vanilla registries, initialize modded objects (so it doesn't freeze/crash)
    public static void onRegister(RegisterEvent event) {
        AllDyedArmInteractionPointTypes.init();
    }

    public static void registerMisc(FMLCommonSetupEvent event) {
        event.enqueueWork(VibrantVaultsCompat::setVibrantPackagerSet);
    }
}
