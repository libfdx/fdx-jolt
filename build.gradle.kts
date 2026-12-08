plugins {
    alias(libs.plugins.easyPublishing)
}

val checkoutSnapshot = providers.exec {
    workingDir(rootDir)
    commandLine("git", "rev-parse", "HEAD")
}.standardOutput.asText.map { "${it.trim().take(7)}-SNAPSHOT" }

easyPublishing {
    modules(":jolt:core")
    groupId.set("io.github.libfdx")
    releaseVersion.set(libs.versions.extensionRelease)
    snapshotVersion.set(providers.gradleProperty("extensionSnapshot").orElse(checkoutSnapshot))
    snapshotRepositoryUrl.set("https://central.sonatype.com/repository/maven-snapshots/")
    releaseRepositoryUrl.set("https://central.sonatype.com")
    username.set(providers.environmentVariable("CENTRAL_PORTAL_USERNAME"))
    password.set(providers.environmentVariable("CENTRAL_PORTAL_PASSWORD"))
    signingKey.set(providers.environmentVariable("SIGNING_KEY"))
    signingPassword.set(providers.environmentVariable("SIGNING_PASSWORD"))

    pomName.set("fdx-jolt")
    pomDescription.set("Debug rendering and math conversions for jJolt applications using libFDX.")
    projectUrl.set("https://github.com/libfdx/fdx-jolt")
    developerId.set("Xpe")
    developerName.set("Natan")
    scmUrl.set("https://github.com/libfdx/fdx-jolt")
    scmConnection.set("scm:git:https://github.com/libfdx/fdx-jolt.git")
    scmDeveloperConnection.set("scm:git:ssh://git@github.com/libfdx/fdx-jolt.git")
}

val releaseDependencies = mapOf("libFDX" to libs.versions.libfdx.get(), "jJolt" to libs.versions.jjolt.get())
val verifyReleaseDependencies by tasks.registering {
    group = "verification"
    description = "Checks that a release uses released libFDX and jJolt versions."
    inputs.properties(releaseDependencies)
    doLast {
        val snapshots = releaseDependencies.filterValues { it.endsWith("-SNAPSHOT", ignoreCase = true) }
        check(snapshots.isEmpty()) { "Release dependencies still use snapshots: $snapshots" }
    }
}

tasks.matching { it.name == "prepareRelease" || it.name == "publishRelease" }.configureEach {
    dependsOn(verifyReleaseDependencies)
}
