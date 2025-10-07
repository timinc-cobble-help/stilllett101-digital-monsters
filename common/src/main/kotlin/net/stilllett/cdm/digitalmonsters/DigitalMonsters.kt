package net.stilllett.cdm.digitalmonsters

import us.timinc.mc.cobblemon.timcore.AbstractConfig
import us.timinc.mc.cobblemon.timcore.AbstractMod

const val MOD_ID: String = "digital_monsters"

object DigitalMonsters : AbstractMod<DigitalMonsters.DigitalMonstersConfig>(MOD_ID, DigitalMonstersConfig::class.java) {

    class DigitalMonstersConfig : AbstractConfig() {
    }

    init {
        DigitalMonstersBlocks
        DigitalMonstersItems
    }
}