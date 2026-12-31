pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/") {
            name = "Fabric"
        }
        maven("https://repo.codemc.io/repository/relativitymc/") {
            name = "RelativityMC"
        }
        mavenCentral()
        gradlePluginPortal()
    }

    includeBuild("build-src")
}

fun getProp(name: String): String {
    return extra.properties[name] as String? ?: throw IllegalStateException("Cannot find property $name")
}

rootProject.name = "TlaApi"
includeBuild("build-src")
include(":core", ":testmod")
include(":fabric", ":neoforge")
include(getProp("recipe_mod_modules").split(" ").map{ module -> "implementations:${module}" })
