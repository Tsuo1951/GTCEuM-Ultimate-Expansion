package tsuo1951.gtmue;

import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import tsuo1951.gtmue.common.data.GTMUEMachines;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(GTMUltimateExpansion.MOD_ID)
public class GTMUltimateExpansion {

    public static final String MOD_ID = "gtmue";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);
    public static final GTRegistrate REGISTRATE = GTRegistrate.create(MOD_ID);

    public GTMUltimateExpansion() {
        FMLJavaModLoadingContext.get().getModEventBus().addGenericListener(
                MachineDefinition.class, event -> GTMUEMachines.register());
        REGISTRATE.registerRegistrate();

        LOGGER.info("GTCEuM Ultimate Expansion initialized!");
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
