# LanguageInflectionMixin

Minimal Kotlin Forge 1.12.2 addon skeleton with a Java Mixin. The mod ID is
`languageinflectionmixin`.

## Build and run

The Gradle wrapper is pinned to the installed Azul Zulu JDK 25 in
`gradle.properties` and provisions Azul Java 8 for Minecraft and compilation.
Change `org.gradle.java.home` if this project is opened on another machine.
RFG's source transformer also uses the local Azul JDK 21 listed in
`org.gradle.java.installations.paths`.

```sh
./gradlew build
./gradlew runClient
```

`build` creates a development jar and the normal reobfuscated Forge jar. Use the
unclassified `LanguageInflectionMixin-0.1.0.jar` for a normal mod installation,
not the `-dev.jar`.

The initial client logs hello-world messages from both entry points:

- the Kotlin Forge `preInit` handler;
- the Java Mixin injected after `Minecraft.init`.

## Chosen stack

| Component | Version | Why |
| --- | --- | --- |
| RetroFuturaGradle | 2.0.2 | Current maintained 1.12.2 tooling; supports modern macOS and Java 8 game toolchains |
| Gradle | 9.6.1 | Current ForgeDevEnv baseline for RFG 2.0.2 |
| Forge | 14.23.5.2847 | Standard Forge 1.12.2 development and reobfuscated output |
| MCP mappings | stable 39 | Final conventional 1.12.2 stable mappings used by GTCE projects |
| Kotlin | 2.2.21 | Modern compiler that still emits Java 8 bytecode |
| Forgelin Continuous | 2.2.21.0 | Supplies the matching Kotlin runtime as one shared Forge mod |
| MixinBooter | 11.12 | Current dedicated 1.12.2 Mixin loader; avoids a custom coremod/tweaker |
| GregTech CEu | 2.8.10-beta `dev` | MCP-named compile and development-runtime artifact |
| CodeChickenLib | 3.2.3.358 `dev` | MCP-named dependency required by GregTech |

The development runtime also includes Cleanroom's `osxnarratorblocker:1.0` to
prevent vanilla 1.12.2's x86-only narrator JNA from crashing on Apple Silicon.
It is `runtimeOnly` and is not bundled into the production mod.

RFG 2.0.2 requires JDK 25 to run Gradle. The Gradle host JDK is separate from the
Java 8 toolchain used to compile and launch Minecraft, so the output remains an
ordinary Java 8 Forge mod.

## Dependency variants

| Artifact form | Development configuration | Normal installation |
| --- | --- | --- |
| GTCEu Maven `:dev` | Use directly | Do not use |
| GTCEu Maven unclassified jar | Deobfuscate with RFG/ForgeGradle | Use directly |
| GTCEu Maven CCL `:dev` | Use directly | Do not use |
| Historical CCL `:deobf` | Use directly | Do not use |
| Historical CCL `:universal` | Deobfuscate for development | Use directly |

The historical exact CCL coordinate is
`codechicken:CodeChickenLib:1.12.2-3.2.3.358:deobf` from
`https://maven.covers1624.net`. GTCEu republishes the same development role as
`codechicken:codechickenlib:3.2.3.358:dev`; this project uses the latter so both
dependencies come from GTCEu's variant-aware Maven repository.

Never put development/deobfuscated and production/obfuscated variants of the
same mod on one classpath. They contain duplicate classes, mod IDs, core plugins,
and access transformers. It is valid to develop against either the publisher's
dev/deobf jar or a transformed production jar, but not both simultaneously.

Transitive dependencies are disabled for GregTech and CCL deliberately. This
keeps the requested test runtime to those two mods; GregTech's published Gradle
metadata otherwise adds optional integrations such as JEI, TOP, CraftTweaker,
AE2, CTM, ModularUI, and GroovyScript.

## Project references

- [CleanroomMC ForgeDevEnv](https://github.com/CleanroomMC/ForgeDevEnv): maintained RFG and MixinBooter 1.12.2 baseline.
- [CleanroomMC TemplateDevEnvKt](https://github.com/CleanroomMC/TemplateDevEnvKt): Kotlin, Java 8 toolchain, and Forgelin setup.
- [MixinBooter consumer test](https://github.com/CleanroomMC/MixinBooter/tree/master/consumer-test): current refmap and manifest integration.
- [ModernForgeKotlin-1.12](https://github.com/thennothinghappened/ModernForgeKotlin-1.12): modern Kotlin targeting Forge 1.12.2.
- [KAMI Blue](https://github.com/kami-blue/client): historical Kotlin mod with Java Mixins; useful pattern, obsolete build versions.
- [CubicChunks 1.12](https://github.com/OpenCubicChunks/CubicChunks/tree/MC_1.12): advanced Mixin/coremod example.
- [GTCEu v2.8.10](https://github.com/GregTechCEu/GregTech/tree/v2.8.10): source and build setup for the exact GregTech version.
- [GTCEu Maven GregTech metadata](https://maven.gtceu.com/gregtech/gregtech/2.8.10-beta/gregtech-2.8.10-beta.module): MCP dev and SRG production variants.
- [GTCEu Maven CCL metadata](https://maven.gtceu.com/codechicken/codechickenlib/3.2.3.358/codechickenlib-3.2.3.358.module): MCP dev and SRG production variants.
- [CodeChickenLib 1.12.x build](https://github.com/TheCBProject/CodeChickenLib/blob/1.12.x/build.gradle): historical `deobf` and `universal` classifier definitions.

Actual `@Mixin` classes stay in Java while Forge/addon code is Kotlin. Mixin's
annotation processor and refmap generation are javac-oriented; this split avoids
KAPT and Kotlin bytecode-shape pitfalls without giving up Kotlin for mod code.
