plugins {
    /*alias(libs.plugins.android.library)
    alias(libs.plugins.jetbrainsKotlinAndroid)*/

    alias(libs.plugins.runique.android.library)
}

android {
    namespace = "com.rk.run.network"
}

dependencies {

    implementation(projects.core.domain)
    implementation(projects.core.data)

}