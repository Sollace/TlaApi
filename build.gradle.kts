plugins {
    id("maven-publish")
    alias(libs.plugins.loom.neo) apply false
    //alias(libs.plugins.minotaur)
    alias(libs.plugins.reckon)
    id("minecraft-versions-range")
}

group = "dev.mattidragon"

reckon {
    scopeFromProp()
    stageFromProp("beta", "rc", "final", "mc" /*legacy tags. Do not use*/)
}

subprojects {
    repositories {
        flatDir({ dirs(File(rootDir, "build/remapdeps-cache")) })

        maven("https://api.modrinth.com/maven")
        maven("https://maven.shedaniel.me/")
        maven("https://maven.terraformersmc.com/")
        maven("https://maven.blamejared.com/")
    }
}
/*
TODO: Publishing
modrinth {
    token.set(System.getenv("MODRINTH_KEY"))
    projectId.set(property("modrinth_project_id") as String)
    //featured = true
    versionNumber.set(version.toString())
    versionName.set("${project.name}-${version}")
    changelog.set("[Changelog](https://github.com/MattiDragon/TlaApi/releases/tag/${version.toString()})")
    loaders.add("fabric")
    loaders.add("neoforge")
    uploadFile.set(tasks.remapJar)
    outlet.mcVersions().forEach{ver ->
        gameVersions.add(ver)
    }
    dependencies {
        required.project("P7dR8mSH") // Fabric API
    }
}

publishing {
    publications {
        register<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }

    repositories {
    }
}*/
