plugins {
    /*alias(libs.plugins.android.library)
    alias(libs.plugins.jetbrainsKotlinAndroid)*/

    alias(libs.plugins.runique.android.library)
    alias(libs.plugins.runique.android.room)
}

android {
    namespace = "com.rk.core.database"
}

dependencies {

    implementation(libs.org.mongodb.bson)

    implementation(projects.core.domain)
}