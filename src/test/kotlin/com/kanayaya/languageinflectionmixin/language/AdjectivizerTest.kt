package com.kanayaya.languageinflectionmixin.language

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class AdjectivizerTest {

    // -------------------------------------------------------------------------
    // 1. Cyrillic validation — non-cyrillic or digits must return null
    // -------------------------------------------------------------------------

    @Test fun `latin string returns null`() =
        assertNull(adjectivizeRu("forest"))

    @Test fun `latin string mixed with cyrillic returns null`() =
        assertNull(adjectivizeRu("lesной"))

    @Test fun `digits-only string returns null`() =
        assertNull(adjectivizeRu("12345"))

    @Test fun `string with digit inside returns null`() =
        assertNull(adjectivizeRu("лес2"))

    @Test fun `empty string returns null`() =
        assertNull(adjectivizeRu(""))

    @Test fun `blank whitespace string returns null`() =
        assertNull(adjectivizeRu("   "))

    // -------------------------------------------------------------------------
    // 2. Happy path — simple rule-based cases
    // -------------------------------------------------------------------------

    // --- Hard-consonant stems → -ный ----------------------------------------

    /** лес (stem лес-) → лесной */
    @Test fun `лес → лесной`() =
        assertEquals("лесной", adjectivizeRu("лес"))

    /** хлеб (stem хлеб-) → хлебный */
    @Test fun `хлеб → хлебный`() =
        assertEquals("хлебный", adjectivizeRu("хлеб"))

    /** луна (stem лун-) → лунный */
    @Test fun `луна → лунный`() =
        assertEquals("лунный", adjectivizeRu("луна"))

    /** трава (stem трав-) → травяной */
    @Test fun `трава → травяной`() =
        assertEquals("травяной", adjectivizeRu("трава"))

    // --- Hard-consonant stems → -овый ----------------------------------------

    /** дуб (stem дуб-) → дубовый */
    @Test fun `дуб → дубовый`() =
        assertEquals("дубовый", adjectivizeRu("дуб"))

    /** кедр (stem кедр-) → кедровый */
    @Test fun `кедр → кедровый`() =
        assertEquals("кедровый", adjectivizeRu("кедр"))

    /** сосна (stem сосн-) → сосновый */
    @Test fun `сосна → сосновый`() =
        assertEquals("сосновый", adjectivizeRu("сосна"))

    /** берёза (stem берёз-) → берёзовый */
    @Test fun `берёза → берёзовый`() =
        assertEquals("берёзовый", adjectivizeRu("берёза"))

    // --- Sibilant stems (ж/ш/ч/щ) → -евый / -ной ----------------------------

    /** груша (stem груш-) → грушевый  (after ш: -ев-) */
    @Test fun `груша → грушевый`() =
        assertEquals("грушевый", adjectivizeRu("груша"))

    /** ключ (stem ключ-) → ключевой  (after ч: -ев-) */
    @Test fun `ключ → ключевой`() =
        assertEquals("ключевой", adjectivizeRu("ключ"))

    /** ёж (stem еж-, fleeting е) → ежовый  (stressed suffix → -ов-) */
    @Test fun `ёж → ежовый`() =
        assertEquals("ежовый", adjectivizeRu("ёж"))

    /** ночь (stem ноч-) → ночной */
    @Test fun `ночь → ночной`() =
        assertEquals("ночной", adjectivizeRu("ночь"))

    // --- Stem ending in -ц → ч mutation before -н- ---------------------------

    /** улица (stem улиц-) → уличный  (ц→ч) */
    @Test fun `улица → уличный`() =
        assertEquals("уличный", adjectivizeRu("улица"))

    /** кузнец (stem кузнец-) → кузнечный  (ц→ч) */
    @Test fun `кузнец → кузнечный`() =
        assertEquals("кузнечный", adjectivizeRu("кузнец"))

    /** месяц (stem месяц-) → месячный  (ц→ч) */
    @Test fun `месяц → месячный`() =
        assertEquals("месячный", adjectivizeRu("месяц"))

    /** конец (stem конц-) → конечный  (fleeting е drops, ц→ч) */
    @Test fun `конец → конечный`() =
        assertEquals("конечный", adjectivizeRu("конец"))

    // --- Nouns ending in -ость → drop -ость, root + -н- ---------------------

    /** скорость → скоростной */
    @Test fun `скорость → скоростной`() =
        assertEquals("скоростной", adjectivizeRu("скорость"))

    /** радость (stem рад-) → радостный */
    @Test fun `радость → радостный`() =
        assertEquals("радостный", adjectivizeRu("радость"))

    /** горесть → горестный */
    @Test fun `горесть → горестный`() =
        assertEquals("горестный", adjectivizeRu("горесть"))

    // --- Nouns ending in -ие (neuter) → -ийный / -ционный -------------------

    /** революция (stem революци-) → революционный */
    @Test fun `революция → революционный`() =
        assertEquals("революционный", adjectivizeRu("революция"))

    /** нация → национальный */
    @Test fun `нация → национальный`() =
        assertEquals("национальный", adjectivizeRu("нация"))

    /** операция → операционный */
    @Test fun `операция → операционный`() =
        assertEquals("операционный", adjectivizeRu("операция"))

    // --- Nouns ending in -ий (masc.) — -ский or -альный ----------------------

    /** пролетарий → пролетарский */
    @Test fun `пролетарий → пролетарский`() =
        assertEquals("пролетарский", adjectivizeRu("пролетарий"))

    /** планетарий → планетарный */
    @Test fun `планетарий → планетарный`() =
        assertEquals("планетарный", adjectivizeRu("планетарий"))

    // --- Nouns ending in -ство → -енный / -овый ------------------------------

    /** государство → государственный */
    @Test fun `государство → государственный`() =
        assertEquals("государственный", adjectivizeRu("государство"))

    /** общество → общественный */
    @Test fun `общество → общественный`() =
        assertEquals("общественный", adjectivizeRu("общество"))

    /** производство → производственный */
    @Test fun `производство → производственный`() =
        assertEquals("производственный", adjectivizeRu("производство"))

    // --- Temporal nouns → soft adjective -ний --------------------------------

    /** зима → зимний */
    @Test fun `зима → зимний`() =
        assertEquals("зимний", adjectivizeRu("зима"))

    /** осень → осенний  (осен- + -н- with doubled н) */
    @Test fun `осень → осенний`() =
        assertEquals("осенний", adjectivizeRu("осень"))

    /** вечер → вечерний */
    @Test fun `вечер → вечерний`() =
        assertEquals("вечерний", adjectivizeRu("вечер"))

    /** лето → летний */
    @Test fun `лето → летний`() =
        assertEquals("летний", adjectivizeRu("лето"))

    // --- Epenthetic vowel -ен- insertion before -н- --------------------------

    /** весна → весенний  (-ен- inserted) */
    @Test fun `весна → весенний`() =
        assertEquals("весенний", adjectivizeRu("весна"))

    /** утро → утренний  (-ен- inserted) */
    @Test fun `утро → утренний`() =
        assertEquals("утренний", adjectivizeRu("утро"))

    // --- -ский for professions, institutions, nationalities ------------------

    /** море → морской */
    @Test fun `море → морской`() =
        assertEquals("морской", adjectivizeRu("море"))

    /** матрос → матросский  (doubled с) */
    @Test fun `матрос → матросский`() =
        assertEquals("матросский", adjectivizeRu("матрос"))

    /** армия → армейский  (армия → арм- + ей- + ск-) */
    @Test fun `армия → армейский`() =
        assertEquals("армейский", adjectivizeRu("армия"))

    /** флот → флотский */
    @Test fun `флот → флотский`() =
        assertEquals("флотский", adjectivizeRu("флот"))

    // --- -альный for Graeco-Latin roots with vowel-ending stems --------------

    /** горизонт → горизонтальный */
    @Test fun `горизонт → горизонтальный`() =
        assertEquals("горизонтальный", adjectivizeRu("горизонт"))

    // -------------------------------------------------------------------------
    // 3. Exceptions — irregular / suppletive / historically frozen forms
    // -------------------------------------------------------------------------

    /** гений → гениальный  (NOT гениевый / NOT гениский) */
    @Test fun `гений → гениальный`() =
        assertEquals("гениальный", adjectivizeRu("гений"))

    /** дом → домашний  (suppletive stem домаш-) */
    @Test fun `дом → домашний`() =
        assertEquals("домашний", adjectivizeRu("дом"))

    /**
     * дерево → деревянный
     * Exception: -ян- suffix but doubled н (one of three memorised exceptions:
     * дерево, стекло, олово)
     */
    @Test fun `дерево → деревянный`() =
        assertEquals("деревянный", adjectivizeRu("дерево"))

    /**
     * стекло → стеклянный
     * Exception: -ян- + doubled н
     */
    @Test fun `стекло → стеклянный`() =
        assertEquals("стеклянный", adjectivizeRu("стекло"))

    /**
     * олово → оловянный
     * Exception: -ян- + doubled н
     */
    @Test fun `олово → оловянный`() =
        assertEquals("оловянный", adjectivizeRu("олово"))

    /**
     * кожа → кожаный  (single н — NOT кожанный; common spelling mistake)
     */
    @Test fun `кожа → кожаный`() =
        assertEquals("кожаный", adjectivizeRu("кожа"))

    /** серебро → серебряный  (-ян- suffix, single н) */
    @Test fun `серебро → серебряный`() =
        assertEquals("серебряный", adjectivizeRu("серебро"))

    /** золото → золотой  (zero suffix — adjective = noun stem + -ой) */
    @Test fun `золото → золотой`() =
        assertEquals("золотой", adjectivizeRu("золото"))

    /**
     * человек → человеческий
     * Consonant mutation к→ч in the stem (человек → человеч-)
     */
    @Test fun `человек → человеческий`() =
        assertEquals("человеческий", adjectivizeRu("человек"))

    /**
     * сердце → сердечный
     * Consonant mutation ц→ч plus the fleeting vowel and epenthesis
     */
    @Test fun `сердце → сердечный`() =
        assertEquals("сердечный", adjectivizeRu("сердце"))

    /**
     * лицо → личный
     * Stem alternation лиц- → лич- (ц→ч), NOT лицовый
     */
    @Test fun `лицо → личный`() =
        assertEquals("личный", adjectivizeRu("лицо"))

    /**
     * птица → птичий
     * Possessive-type adjective; stem alternation ц→ч
     */
    @Test fun `птица → птичий`() =
        assertEquals("птичий", adjectivizeRu("птица"))

    /**
     * дочь → дочерний
     * Extended stem (дочер-) + -н-; not *дочный
     */
    @Test fun `дочь → дочерний`() =
        assertEquals("дочерний", adjectivizeRu("дочь"))

    /**
     * мать → материнский
     * Extended stem матер- + -инск-
     */
    @Test fun `мать → материнский`() =
        assertEquals("материнский", adjectivizeRu("мать"))

    /**
     * король → королевский
     * Soft stem: корол- + -ев- + -ск- (not королёвский)
     */
    @Test fun `король → королевский`() =
        assertEquals("королевский", adjectivizeRu("король"))

    /**
     * огонь → огненный
     * Stem огн- (fleeting о drops) + -ен- + -н- → double н; not *огневой in this sense
     */
    @Test fun `огонь → огненный`() =
        assertEquals("огненный", adjectivizeRu("огонь"))

    /**
     * камень → каменный
     * Stem камен- + -н- → double н
     */
    @Test fun `камень → каменный`() =
        assertEquals("каменный", adjectivizeRu("камень"))

    /**
     * Россия → российский  (geopolitical sense)
     * Note: русский (language/ethnicity) is suppletive and NOT derived from «Россия»
     */
    @Test fun `Россия → российский`() =
        assertEquals("российский", adjectivizeRu("Россия"))

    /**
     * Москва → московский
     * Vowel drop: Москв- → Моск- before -ов-ск-
     */
    @Test fun `Москва → московский`() =
        assertEquals("московский", adjectivizeRu("Москва"))

    /**
     * соль → соляной  (relative: соляная кислота — hydrochloric acid)
     * Note: солёный is a quality adjective (salty), соляной is the relative one
     */
    @Test fun `соль → соляной`() =
        assertEquals("соляной", adjectivizeRu("соль"))

    /**
     * вода → водный  (primary relative adjective: водный спорт)
     */
    @Test fun `вода → водный`() =
        assertEquals("водный", adjectivizeRu("вода"))

    /**
     * земля → земной  (of the Earth)
     */
    @Test fun `земля → земной`() =
        assertEquals("земной", adjectivizeRu("земля"))

    /**
     * рука → ручной
     * Stem alternation рук- → руч- (к→ч) + -н-
     */
    @Test fun `рука → ручной`() =
        assertEquals("ручной", adjectivizeRu("рука"))

    /**
     * немец → немецкий
     * Stem немц- (fleeting е) + -к- → consonant cluster simplification → немецкий
     */
    @Test fun `немец → немецкий`() =
        assertEquals("немецкий", adjectivizeRu("немец"))

    // =========================================================================
    // 4. г / га → ж alternation
    //    Broad pattern: noun stem ending in г/га forms adjective with ж.
    //    Phonoaesthetic: consonant cluster гн/гный sounds harsh; ж softens it.
    // =========================================================================

    /**
     * книга → книжный  (NOT книгный — гн cluster is avoided)
     * The suffix -н- triggers г→ж mutation.
     */
    @Test fun `книга → книжный`() =
        assertEquals("книжный", adjectivizeRu("книга"))

    /**
     * бумага → бумажный  (г→ж before -н-)
     */
    @Test fun `бумага → бумажный`() =
        assertEquals("бумажный", adjectivizeRu("бумага"))

    /**
     * влага → влажный  (г→ж)
     */
    @Test fun `влага → влажный`() =
        assertEquals("влажный", adjectivizeRu("влага"))

    /**
     * бог → божий  (г→ж; possessive-type suffix -ий)
     */
    @Test fun `бог → божий`() =
        assertEquals("божий", adjectivizeRu("бог"))

    /**
     * вьюга → вьюжный  (г→ж before -н-)
     */
    @Test fun `вьюга → вьюжный`() =
        assertEquals("вьюжный", adjectivizeRu("вьюга"))

    /**
     * снег → снежный  (г→ж)
     */
    @Test fun `снег → снежный`() =
        assertEquals("снежный", adjectivizeRu("снег"))

    /**
     * берег → береговой  (г survives when -ов- suffix is used — alternation is
     * specific to the -н- suffix context)
     */
    @Test fun `берег → береговой`() =
        assertEquals("береговой", adjectivizeRu("берег"))

    // =========================================================================
    // 5. Suffix semantics — animate possession  (-ин-, -й-/-ий-)
    //    Adjectives meaning "belonging to an animate entity".
    // =========================================================================

    /**
     * мама → мамин  (suffix -ин-, 1st-decl animate noun)
     */
    @Test fun `мама → мамин`() =
        assertEquals("мамин", adjectivizeRu("мама"))

    /**
     * утка → утиный  (suffix -ин- with к→ removal and vowel shift; animate bird)
     */
    @Test fun `утка → утиный`() =
        assertEquals("утиный", adjectivizeRu("утка"))

    /**
     * тигр → тигровый  (suffix -ов- for animate non-domestic animate nouns)
     */
    @Test fun `тигр → тигровый`() =
        assertEquals("тигровый", adjectivizeRu("тигр"))

    /**
     * медведь → медвежий
     * Animate animate animate + possessive suffix -ий; stem alternation дь→дж→ж:
     * медведь → медвеж- + -ий
     */
    @Test fun `медведь → медвежий`() =
        assertEquals("медвежий", adjectivizeRu("медведь"))

    /**
     * волк → волчий  (к→ч mutation + possessive suffix -ий)
     */
    @Test fun `волк → волчий`() =
        assertEquals("волчий", adjectivizeRu("волк"))

    /**
     * кошка → кошачий  (animate possessive; к→ч, stem extension -ач-)
     */
    @Test fun `кошка → кошачий`() =
        assertEquals("кошачий", adjectivizeRu("кошка"))

    /**
     * лиса → лисий  (animate; suffix -ий directly on consonant stem лис-)
     */
    @Test fun `лиса → лисий`() =
        assertEquals("лисий", adjectivizeRu("лиса"))

    /**
     * овца → овечий  (animate; ц→ч mutation + possessive -ий; stem: овч- → овеч-)
     */
    @Test fun `овца → овечий`() =
        assertEquals("овечий", adjectivizeRu("овца"))
}
