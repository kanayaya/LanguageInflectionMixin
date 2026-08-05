package com.kanayaya.languageinflectionmixin.language

import company.evo.jmorphy2.MorphAnalyzer
import company.evo.jmorphy2.ResourceFileLoader

class CategoryApplier {
    fun apply(categories: List<Category>, words: String): String {
        val analyzer = MorphAnalyzer.Builder()
            .fileLoader(ResourceFileLoader("/jmorphy_dicts_ru"))
            .build()

        val grammemes = categories.map { analyzer.getGrammeme(it.grammemeKey) }

        val parsedWords = analyzer.parse(words)

        if (!parsedWords.isEmpty()) {
            val parsed = parsedWords[0]

            val inflectedVariants = parsed.inflect(grammemes)

            if (inflectedVariants != null && !inflectedVariants.isEmpty()) {
                val accusativeWord = inflectedVariants[0]!!.word

                println("Original: $words")
                println("Accusative: $accusativeWord")
                return accusativeWord
            } else {
                println("Could not inflect the word.")
            }
        } else {
            println("Word not found in dictionary.")
        }
        throw Exception()
    }
}