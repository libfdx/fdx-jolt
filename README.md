# fdx-jolt

Debug rendering and math conversions for jJolt applications using libFDX. The adapter depends on [libFDX](https://github.com/libfdx/libfdx) and [jJolt](https://github.com/xpenatan/jJolt). The [version catalog](gradle/libs.versions.toml) records the compatible versions. Select the matching jJolt runtime for each application platform.

## Use a snapshot

A successful [Snapshot workflow](https://github.com/libfdx/fdx-jolt/actions/workflows/snapshot.yml) publishes `io.github.libfdx:jolt_ext:<commit>-SNAPSHOT` on Sonatype. Replace `<commit>` with the first seven characters of the fdx-jolt commit from that run.

```kotlin
repositories {
    mavenCentral()
    maven("https://central.sonatype.com/repository/maven-snapshots/")
}

dependencies {
    implementation("com.github.xpenatan.jJolt:core:<binding-version>")
    implementation("io.github.libfdx:jolt_ext:<commit>-SNAPSHOT")
}
```
