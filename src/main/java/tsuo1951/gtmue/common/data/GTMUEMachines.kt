package tsuo1951.gtmue.common.data

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.data.RotationState
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern
import com.gregtechceu.gtceu.api.pattern.Predicates
import com.gregtechceu.gtceu.common.data.GTBlocks
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers
import com.gregtechceu.gtceu.common.data.GTRecipeTypes
import net.minecraft.network.chat.Component
import tsuo1951.gtmue.GTMUltimateExpansion

object GTMUEMachines {

    lateinit var SUPER_DISTILLUS: MultiblockMachineDefinition
        private set

    @JvmStatic
    fun register() {
        SUPER_DISTILLUS = GTMUltimateExpansion.REGISTRATE
            .multiblock("super_distillus") { holder ->
                WorkableElectricMultiblockMachine(holder)
            }
            .langValue("Super Distillus")
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeType(GTRecipeTypes.DISTILLATION_RECIPES)
            .recipeModifiers(
                GTRecipeModifiers.PARALLEL_HATCH,
                GTRecipeModifiers.OC_PERFECT,
                GTRecipeModifiers.BATCH_MODE
            )
            .appearanceBlock(GTBlocks.CASING_TITANIUM_STABLE)
            .tooltips(
                Component.translatable("gtmue.machine.super_distillus.parallel"),
                Component.translatable("gtmue.machine.super_distillus.overclock"),
                Component.translatable("gtmue.machine.super_distillus.outputs")
            )
            .pattern { definition ->
                FactoryBlockPattern.start()
                    .aisle("XXX", "XXX", "XXX", "XXX", "XSX")
                    .aisle("XXX", "X#X", "X#X", "X#X", "XXX")
                    .aisle("XXX", "XXX", "XXX", "XXX", "XXX")
                    .where('S', Predicates.controller(Predicates.blocks(definition.block)))
                    .where(
                        'X',
                        Predicates.blocks(GTBlocks.CASING_TITANIUM_STABLE.get())
                            .setMinGlobalLimited(24)
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMinGlobalLimited(1).setMaxGlobalLimited(2))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS).setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS).setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setMaxGlobalLimited(1))
                            .or(Predicates.autoAbilities(true, false, true))
                    )
                    .where('#', Predicates.air())
                    .build()
            }
            .allowExtendedFacing(false)
            .workableCasingModel(
                GTCEu.id("block/casings/solid/machine_casing_stable_titanium"),
                GTCEu.id("block/multiblock/distillation_tower")
            )
            .register()
    }
}
