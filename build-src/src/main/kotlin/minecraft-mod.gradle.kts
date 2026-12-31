/*
 * Shared logic across every project that uses Fabric API.
 *
 * Every Minecraft Mod is a:
 *  - Minecraft Library
 * 
 * Depends On:
 *  - fabric-loader, fabric-api, yarn
 */
import org.gradle.accessors.dm.LibrariesForLibs

plugins {
    id("minecraft-library")
}

// https://github.com/gradle/gradle/issues/15383
val libs = the<LibrariesForLibs>()

dependencies {
    mappings(variantOf(libs.fabric.yarn) { classifier("v2") })
    modImplementation(libs.fabric.loader)
    modImplementation(libs.fabric.api)

    implementation(project(":core", "namedElements"))
}

configurations.all {
    resolutionStrategy {
        force(libs.fabric.loader)
        force(libs.fabric.api)
    }
}
