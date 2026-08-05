package com.kanayaya.languageinflectionmixin.language

import gregtech.api.unification.material.Material
import gregtech.api.util.LocalizationUtils

const val INFLECTION_PREFIX = "inflection."

class LanguageInflector {
    fun tryLocalize(material: Material, prefixKey: String): String? {
        val prefixInflectionKey = INFLECTION_PREFIX + prefixKey
        if (!LocalizationUtils.hasKey(prefixInflectionKey)) {
            return null
        }
        val prefix = InflectionPrefix(LocalizationUtils.format(prefixInflectionKey))
        val inflectedMaterial = CategoryApplier().apply(prefix.categories, material.localizedName)
        return LocalizationUtils.format(prefix.stringToFormat, inflectedMaterial)
    }
}