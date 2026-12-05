// Transitive build-tooling dependencies, pinned to patched versions.
// AGP, the Kotlin plugin and friends pull old versions of these
// libraries onto the buildscript classpath, and Dependabot flags
// them (guava, Bouncy Castle, jose4j, JDOM, Commons Lang,
// HttpClient). Declaring the patched versions here as direct
// buildscript dependencies raises the resolved version by Gradle's
// highest-wins conflict resolution. None of these ships in the AAR.
// Remove a line once the tool that pulls it in ships a fixed version.
buildscript {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    dependencies {
        classpath("com.google.guava:guava:33.7.2-jre")
        classpath("org.bouncycastle:bcprov-jdk18on:1.85")
        classpath("org.bouncycastle:bcpkix-jdk18on:1.85")
        classpath("org.bitbucket.b_c:jose4j:0.9.6")
        classpath("org.jdom:jdom2:2.0.6.1")
        classpath("org.apache.commons:commons-lang3:3.18.0")
        classpath("org.apache.httpcomponents:httpclient:4.5.14")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.ktlint) apply false
}
