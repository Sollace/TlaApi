plugins {
    `java-gradle-plugin`
    `kotlin-dsl`
}

repositories {
    mavenCentral()
    gradlePluginPortal()
    maven("https://maven.fabricmc.net/") {
        name = "Fabric"
    }
    maven("https://repo.codemc.io/repository/relativitymc/") {
        name = "RelativityMC"
    }
}

dependencies {
    implementation(libs.gson)
    implementation(plugin(libs.plugins.loom.fabric))
    implementation(plugin(libs.plugins.loom.neo))
    implementation(plugin(libs.plugins.reckon))
    implementation(plugin(libs.plugins.outlet))

    // Required for conventional plugins to use the version catalogue
    // https://github.com/gradle/gradle/issues/15383
    implementation(files(libs.javaClass.superclass.protectionDomain.codeSource.location))
}

fun DependencyHandlerScope.plugin(plugin: Provider<PluginDependency>) =
    plugin.map { "${it.pluginId}:${it.pluginId}.gradle.plugin:${it.version}" }
