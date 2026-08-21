import org.gradle.api.tasks.Delete

plugins {
    id("com.android.application") version "9.3.0" apply false
    id("com.google.devtools.ksp") version "2.3.4" apply false
}

tasks.register<Delete>("clean") {
    delete(layout.buildDirectory)
}
