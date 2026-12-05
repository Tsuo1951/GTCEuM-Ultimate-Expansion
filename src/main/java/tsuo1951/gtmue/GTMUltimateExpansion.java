package tsuo1951.gtmue;

import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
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
        REGISTRATE.registerRegistrate();

        LOGGER.info("GTCEuM Ultimate Expansion initialized!");
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
