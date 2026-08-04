package com.kanayaya.languageinflectionmixin.mixin;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.Minecraft;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    @Unique
    private static final Logger languageInflectionMixin$logger =
        LogManager.getLogger("LanguageInflectionMixin/Mixin");

    @Inject(method = "init()V", at = @At("RETURN"))
    private void languageInflectionMixin$afterInit(CallbackInfo callbackInfo) {
        languageInflectionMixin$logger.info("Hello world from the Minecraft mixin entry point");
    }
}
