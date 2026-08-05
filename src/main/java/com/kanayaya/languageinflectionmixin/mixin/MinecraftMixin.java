package com.kanayaya.languageinflectionmixin.mixin;

import com.kanayaya.languageinflectionmixin.language.LanguageInflector;
import gregtech.api.unification.material.Material;
import gregtech.api.unification.ore.OrePrefix;
import gregtech.api.util.LocalizationUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = OrePrefix.class, remap = false)
public abstract class MinecraftMixin {
    @Unique
    private final LanguageInflector languageInflector = new LanguageInflector();
    @Shadow
    public abstract String name();
    @Shadow
    protected abstract String findUnlocalizedName(Material material);

    @Unique
    private static final Logger languageInflectionMixin$logger =
        LogManager.getLogger("LanguageInflectionMixin/Mixin");

    @Inject(method = "getLocalNameForItem(Lgregtech/api/unification/material/Material;)Ljava/lang/String;", at = @At("HEAD"), cancellable = true)
    private void onGetUnlocalizedName(Material material, CallbackInfoReturnable<String> cir) {
        String specifiedUnlocalized = "item." + material.getUnlocalizedName() + "." + this.name();
        if (LocalizationUtils.hasKey(specifiedUnlocalized)) {
            cir.setReturnValue(LocalizationUtils.format(specifiedUnlocalized));
            return;
        }
        String unlocalized = findUnlocalizedName(material);
        String inflected = languageInflector.tryLocalize(material, unlocalized);
        if (inflected != null) {
            cir.setReturnValue(inflected);
            return;
        }
        String matLocalized = material.getLocalizedName();
        String formatted = LocalizationUtils.format(unlocalized, matLocalized);
        cir.setReturnValue(formatted);
    }
}
