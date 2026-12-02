import java.util.zip.ZipFile

plugins {
    id("fabric-loom") version "1.10.5"
}

version = property("mod_version") as String
group = property("maven_group") as String
base { archivesName = property("archives_base_name") as String }

repositories {
    fun mavenProviding(url: String, vararg groups: String) {
        exclusiveContent {
            forRepositories(maven(url)).filter { groups.forEach { includeGroupAndSubgroups(it) } }
        }
    }
    mavenProviding("https://maven.parchmentmc.org", "org.parchmentmc.data")
    mavenProviding("https://maven.createmod.net", "net.createmod", "dev.engine-room")
    mavenProviding("https://mvn.devos.one/snapshots", "com.simibubi.create", "com.tterrag.registrate_fabric", "io.github.tropheusj")
    mavenProviding("https://mvn.devos.one/releases", "io.github.fabricators_of_create.Porting-Lib")
    mavenProviding("https://raw.githubusercontent.com/Fuzss/modresources/main/maven", "fuzs.forgeconfigapiport")
    mavenProviding("https://maven.jamieswhiteshirt.com/libs-release", "com.jamieswhiteshirt")
    mavenProviding("https://maven.blamejared.com", "mezz.jei")
}

configurations.configureEach {
    exclude(group = "dev.engine-room.flywheel", module = "flywheel-fabric-api-1.20.1")
}

dependencies {
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    mappings(loom.layered {
        officialMojangMappings { nameSyntheticMembers = false }
        parchment("org.parchmentmc.data:parchment-${property("minecraft_version")}:${property("parchment_version")}@zip")
    })
    modImplementation("net.fabricmc:fabric-loader:${property("fabric_loader_version")}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${property("fabric_api_version")}")
    modImplementation("com.simibubi.create:create-fabric:${property("create_fabric_version")}") {
        exclude(group = "com.simibubi.create", module = "create-fabric-sources")
    }
    modCompileOnly("mezz.jei:jei-${property("minecraft_version")}-fabric:${property("jei_version")}") { isTransitive = false }
}

sourceSets.main {
    resources.srcDir("src/generated/resources")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
    withSourcesJar()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release = 17
}

tasks.withType<AbstractArchiveTask>().configureEach {
    isPreserveFileTimestamps = false
    isReproducibleFileOrder = true
}

tasks.processResources {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    exclude(".cache/**")
    exclude("data/forge/loot_modifiers/**", "data/create_aquatic_ambitions/loot_modifiers/**")
    val props = mapOf(
        "version" to project.version,
        "fabric_loader_version" to project.property("fabric_loader_version"),
        "create_version_range" to project.property("create_version_range"),
        "mod_id" to project.property("mod_id")
    )
    inputs.properties(props)
    filesMatching(listOf("fabric.mod.json", "pack.mcmeta")) { expand(props) }
}

tasks.jar {
    from("LICENSE")
    from("NOTICE")
}

tasks.named<Jar>("sourcesJar") {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    exclude(".cache/**")
    from("LICENSE")
    from("NOTICE")
}

val containmentPrefixes = listOf("net/davio/aquaticambitions/")

val checkJarContainment = tasks.register("checkJarContainment") {
    description = "Fails if the remapped jar or sources jar carries a class, source or nested jar outside the mod's own package, or lacks the licence files."
    group = "verification"
    val archives = files(
        tasks.named<AbstractArchiveTask>("remapJar").flatMap { it.archiveFile },
        tasks.named<AbstractArchiveTask>("remapSourcesJar").flatMap { it.archiveFile }
    )
    dependsOn("remapJar", "remapSourcesJar")
    inputs.files(archives)
    val prefixes = containmentPrefixes
    doLast {
        val offenders = mutableListOf<String>()
        archives.forEach { archive ->
            ZipFile(archive).use { zip ->
                val names = zip.entries().toList().map { it.name }
                names.forEach { name ->
                    val code = name.endsWith(".class") || name.endsWith(".java")
                    val nested = name.startsWith("META-INF/jars/")
                    if ((code && prefixes.none { name.startsWith(it) }) || (nested && name.endsWith(".jar"))) {
                        offenders += archive.name + " -> " + name
                    }
                }
                listOf("LICENSE", "NOTICE").filter { it !in names }.forEach { offenders += archive.name + " lacks " + it }
            }
        }
        if (offenders.isNotEmpty()) {
            throw GradleException("foreign or missing entries:\n" + offenders.joinToString("\n") { "  $it" })
        }
    }
}

tasks.named("build") { dependsOn(checkJarContainment) }

loom {
    runs {
        named("server") { runDir("run/server") }
    }
}
