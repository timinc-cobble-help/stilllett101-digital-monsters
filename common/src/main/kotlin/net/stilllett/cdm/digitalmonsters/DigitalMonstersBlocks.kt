package net.stilllett.cdm.digitalmonsters

import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.stilllett.cdm.digitalmonsters.DigitalMonsters.registerBlock
import us.timinc.mc.cobblemon.timcore.BlockContainer

object DigitalMonstersBlocks {
    val DIGI_EGG_OF_COURAGE = registerBlock(
        "digi_egg_of_courage", BlockContainer.Basic(createDigiEggProps())
    )

    val DIGI_EGG_OF_FRIENDSHIP = registerBlock(
        "digi_egg_of_friendship", BlockContainer.Basic(createDigiEggProps())
    )

    val DIGI_EGG_OF_LOVE = registerBlock(
        "digi_egg_of_love", BlockContainer.Basic(createDigiEggProps())
    )

    val DIGI_EGG_OF_SINCERITY = registerBlock(
        "digi_egg_of_sincerity", BlockContainer.Basic(createDigiEggProps())
    )

    val DIGI_EGG_OF_KNOWLEDGE = registerBlock(
        "digi_egg_of_knowledge", BlockContainer.Basic(createDigiEggProps())
    )

    val DIGI_EGG_OF_RELIABILITY = registerBlock(
        "digi_egg_of_reliability", BlockContainer.Basic(createDigiEggProps())
    )

    val DIGI_EGG_OF_HOPE = registerBlock(
        "digi_egg_of_hope", BlockContainer.Basic(createDigiEggProps())
    )

    val DIGI_EGG_OF_LIGHT = registerBlock(
        "digi_egg_of_light", BlockContainer.Basic(createDigiEggProps())
    )

    val DIGI_EGG_OF_KINDNESS = registerBlock(
        "digi_egg_of_kindness", BlockContainer.Basic(createDigiEggProps())
    )

    val DIGI_EGG_OF_MIRACLES = registerBlock(
        "digi_egg_of_miracles", BlockContainer.Basic(createDigiEggProps())
    )

    val DIGI_EGG_OF_DESTINY = registerBlock(
        "digi_egg_of_destiny", BlockContainer.Basic(createDigiEggProps())
    )

    fun createDigiEggProps() =
        BlockBehaviour.Properties.of().strength(50F, 1200F).requiresCorrectToolForDrops().sound(SoundType.METAL)
            .noOcclusion()
}