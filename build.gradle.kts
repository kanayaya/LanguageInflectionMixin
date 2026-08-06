import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `java-library`
    kotlin("jvm") version "2.2.21"
    id("com.gtnewhorizons.retrofuturagradle") version "2.0.2"
}

group = "com.kanayaya.languageinflectionmixin"
version = "0.1.0"

base {
    archivesName.set("LanguageInflectionMixin")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(8))
        // Azul supplies Java 8 builds for Apple Silicon.
        vendor.set(JvmVendorSpec.AZUL)
    }
    withSourcesJar()
}

kotlin {
    jvmToolchain(8)
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_1_8)
    }
}

minecraft {
    mcVersion.set("1.12.2")
    mcpMappingChannel.set("stable")
    mcpMappingVersion.set("39")
    username.set("Developer")
    useDependencyAccessTransformers.set(true)
    extraRunJvmArguments.addAll(
        "-Dmixin.hotSwap=true",
        "-Dmixin.checks.interfaces=true",
        "-Dmixin.debug.export=true"
    )
}

repositories {
    mavenCentral()
    maven {
        name = "CleanroomMC"
        url = uri("https://maven.cleanroommc.com")
    }
    maven {
        name = "GTCEu"
        url = uri("https://maven.gtceu.com")
    }
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-stdlib")
    // Vanilla's 1.12.2 narrator JNA is x86-only and crashes on Apple Silicon.
    runtimeOnly("com.cleanroommc:osxnarratorblocker:1.0")

    implementation("io.github.chaosunity.forgelin:Forgelin-Continuous:2.2.21.0") {
        exclude(group = "net.minecraftforge")
    }

    val mixinBooter = modUtils.enableMixins(
        "zone.rong:mixinbooter:11.12",
        "mixins.languageinflectionmixin.refmap.json"
    ) as String
    api(mixinBooter) {
        isTransitive = false
    }
    annotationProcessor("org.ow2.asm:asm-debug-all:5.2")
    annotationProcessor("com.google.guava:guava:32.1.2-jre")
    annotationProcessor("com.google.code.gson:gson:2.8.9")
    annotationProcessor("com.cleanroommc:cleanmix:0.7.0")
    annotationProcessor(mixinBooter) {
        isTransitive = false
    }

    // These MCP-named development artifacts belong on both compile and runClient classpaths.
    implementation("gregtech:gregtech:2.8.10-beta:dev") {
        isTransitive = false
    }
    implementation("gregtech:gregtech:2.8.10-beta:sources") {
        isTransitive = false
    }
    implementation("codechicken:codechickenlib:3.2.3.358:dev") {
        isTransitive = false
    }
    implementation("codechicken:codechickenlib:3.2.3.358:sources") {
        isTransitive = false
    }
    implementation("commons-io:commons-io:2.4")
    implementation("org.noggit:noggit:0.8")
    implementation(files("libs/jmorphy2-core-0.2.3.jar"))
    implementation(files("libs/dawg-0.2.3.jar"))

    testImplementation()
}

tasks.processResources {
    inputs.property("version", project.version)
    filesMatching("mcmod.info") {
        expand("version" to project.version)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.named("compilePatchedMcKotlin") {
    dependsOn("decompressDecompiledSources")
}

tasks.named("compileInjectedTagsKotlin") {
    dependsOn("injectTags")
}

tasks.named("compileMcLauncherKotlin") {
    dependsOn("createMcLauncherFiles")
}

tasks.withType<Jar>().configureEach {
    manifest {
        attributes(
            "MixinConfigs" to "mixins.languageinflectionmixin.json",
            "Specification-Title" to "LanguageInflectionMixin",
            "Specification-Vendor" to "kanayaya",
            "Specification-Version" to "1",
            "Implementation-Title" to project.name,
            "Implementation-Version" to project.version
        )
    }
}
