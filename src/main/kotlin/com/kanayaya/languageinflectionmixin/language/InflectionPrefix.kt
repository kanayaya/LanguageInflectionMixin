package com.kanayaya.languageinflectionmixin.language

private val regex = Regex("\\{(.+)}")

class InflectionPrefix(prefixValue: String) {
    val categories: List<Category> = regex.let {
        val found = it.find(prefixValue)
        found!!.groups[1]!!.value.split(';').map { ALL_GRAMMATICAL_CATEGORIES_MAP[it]!! }
    }
    val stringToFormat: String = prefixValue.replace(regex, "%s")
}