package com.kanayaya.languageinflectionmixin.language

interface Category {
    val displayName: String
    val grammemeKey: String
}

enum class GrammaticalGender(override val displayName: String, override val grammemeKey: String) : Category {
    MASCULINE("Masculine", "masc"),
    FEMININE("Feminine", "femn"),
    NEUTER("Neutral", "neut"),
    COMMON("Common", "ms-f");
}

enum class GrammaticalNumber(override val displayName: String, override val grammemeKey: String) : Category {
    SINGULAR("Singular", "sing"),
    PLURAL("Plural", "plur");
}

enum class GrammaticalCase(override val displayName: String, override val grammemeKey: String) : Category {
    NOMINATIVE("Nominative", "nomn"),
    GENITIVE("Genitive", "gent"),
    DATIVE("Dative", "datv"),
    ACCUSATIVE("Accusative", "accs"),
    INSTRUMENTAL("Instrumental", "ablt"),
    PREPOSITIONAL("Prepositional", "loct");
}

enum class Animacy(override val displayName: String, override val grammemeKey: String) : Category {
    ANIMATE("Animate", "anim"),
    INANIMATE("Inanimate", "inan");
}

enum class Tense(override val displayName: String, override val grammemeKey: String) : Category {
    PAST("Past", "past"),
    PRESENT("Present", "pres"),
    FUTURE("Future", "futr");
}

enum class Person(override val displayName: String, override val grammemeKey: String) : Category {
    FIRST("First", "1per"),
    SECOND("Second", "2per"),
    THIRD("Third", "3per");
}

enum class Mood(override val displayName: String, override val grammemeKey: String) : Category {
    INDICATIVE("Indicative", "indc"),
    IMPERATIVE("Imperative", "impr"),
    CONDITIONAL("Conditional", "");
}

enum class Aspect(override val displayName: String, override val grammemeKey: String) : Category {
    PERFECTIVE("Perfective", "perf"),
    IMPERFECTIVE("Imperfective", "impf");
}

enum class Voice(override val displayName: String, override val grammemeKey: String) : Category {
    ACTIVE("Active", "actv"),
    PASSIVE("Passive", "pssv");
}

enum class Derivation(override val displayName: String, override val grammemeKey: String) : Category {
    ADJECTIVATION("Adjectivation", "ADJF"),
    VERBALIZATION("Verbalization", ""),
    ADVERBIALIZATION("Adverbialization", ""),
    PREPOSITIONALIZATION("Prepositionalization", ""),
    SUBSTANTIVATION("Substantivation", ""),
    AFFIXATION("Affixation", ""),
    DENOMINAL_DERIVATION("Denominal Derivation", "");
}

val ALL_GRAMMATICAL_CATEGORIES: List<Category> =
    GrammaticalGender.entries +
            GrammaticalNumber.entries +
            GrammaticalCase.entries +
            Animacy.entries +
            Tense.entries +
            Person.entries +
            Mood.entries +
            Aspect.entries +
            Voice.entries +
            Derivation.entries

val ALL_GRAMMATICAL_CATEGORIES_MAP = ALL_GRAMMATICAL_CATEGORIES.associateBy { it.displayName }