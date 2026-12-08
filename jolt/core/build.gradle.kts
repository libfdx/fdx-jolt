plugins {
    `java-library`
    `maven-publish`
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
    withJavadocJar()
}

base { archivesName.set("jolt_ext") }

dependencies {
    compileOnlyApi(libs.jjolt.core)
    api(libs.libfdx.graphics)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "jolt_ext"
            from(components["java"])
        }
    }
}
