package com.kanayaya.languageinflectionmixin

import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent
import org.apache.logging.log4j.LogManager

@Mod(
    modid = LanguageInflectionMixin.MOD_ID,
    name = LanguageInflectionMixin.NAME,
    version = LanguageInflectionMixin.VERSION,
    dependencies = "required-after:forgelin_continuous;required-after:mixinbooter;required-after:gregtech@[2.8.10-beta,);required-after:codechickenlib@[3.2.3.358,)"
)
class LanguageInflectionMixin {
    @Mod.EventHandler
    fun preInit(event: FMLPreInitializationEvent) {
        LOGGER.info("Hello world from the {} Forge mod entry point", NAME)
    }

    companion object {
        const val MOD_ID = "languageinflectionmixin"
        const val NAME = "LanguageInflectionMixin"
        const val VERSION = "0.1.0"

        private val LOGGER = LogManager.getLogger(NAME)
    }
}
