plugins {
    // This is necessary to avoid the plugins being loaded multiple times in each subproject's classloader
    kotlin("android") version "1.9.20" apply false
    id("com.android.application") version "8.1.2" apply false
}

tasks.register("clean", Delete::class) {
    delete(layout.buildDirectory)
}
