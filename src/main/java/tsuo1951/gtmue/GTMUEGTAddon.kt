package tsuo1951.gtmue

import com.gregtechceu.gtceu.api.addon.GTAddon
import com.gregtechceu.gtceu.api.addon.IGTAddon
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate
import net.minecraft.data.recipes.FinishedRecipe
import java.util.function.Consumer

@GTAddon
class GTMUEGTAddon : IGTAddon {

    override fun addonModId(): String {
        return GTMUltimateExpansion.MOD_ID
    }

    override fun getRegistrate(): GTRegistrate {
        return GTMUltimateExpansion.REGISTRATE
    }

    override fun initializeAddon() {
        GTMUltimateExpansion.LOGGER.info(
            "GTCEuM Ultimate Expansion addon initialized!"
        )
    }

    override fun addRecipes(provider: Consumer<FinishedRecipe>) {
        
    }

    override fun requiresHighTier(): Boolean {
        return false
    }
}
