/*
 * Shared logic across every project.
 *
 * Sets up loom, adds minecraft, and configures versions
 */
import org.gradle.accessors.dm.LibrariesForLibs

plugins {
    id("fabric-loom")
}

// https://github.com/gradle/gradle/issues/15383
val libs = the<LibrariesForLibs>()

if (project != rootProject) {
    // Root project configures reckon (only root project can do that)
    version = rootProject.version
}

group = rootProject.group

val minecraftVersionRange = rootProject.property("minecraft_version_range") as String

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

dependencies {
    minecraft(libs.minecraft)
}

tasks.processResources  {
    inputs.property("version", project.version.toString())
    filesMatching("fabric.mod.json") {
        expand(
          "version" to project.version.toString(),
          "loader_version" to (libs.versions.fabricLoader.get() as String),
          "fabric_version" to (libs.versions.fabric.get() as String),
          "minecraft_version" to minecraftVersionRange
        )
    }
    filesMatching("neoforge.mod.toml") {
        expand(
          "version" to project.version.toString(),
          "neo_version" to "[${libs.versions.neoforge.get()},)", // >=neoforgeVersion
          "minecraft_version" to convertToMavenVersionRange(minecraftVersionRange)
        )
    }
}

fun convertToMavenVersionRange(version : String) : String {
    val symbolLookup = mapOf(
        "<" to ")", "<=" to "]",
        ">" to "(", ">=" to "["
    )
    val symbolReg = "([<>]=?)(.+)".toRegex()
    return version.split(" ")
        .mapIndexed { index : Int, ver : String -> ver.split(symbolReg).filter{ it.length > 0 } }
        .map { if (it.get(0).contains("<")) it.reversed() else it }
        .map { segment : List<String> ->
            segment.map { symbolLookup.getOrDefault(it, it) }
        }
        .map { it.joinToString(separator = "") }
        .joinToString(separator = ",")
}
