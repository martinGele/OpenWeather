plugins {
    alias(libs.plugins.openweather.android.library)
    alias(libs.plugins.openweather.android.hilt)
}

android {
    namespace = "com.sporty.openweather.core.network"
}

dependencies {
    api(libs.eithernet)                          // ApiResult — exposed to feature data modules
    implementation(libs.eithernet.retrofit)      // ApiResult call adapter + converter factories
    implementation(libs.retrofit.core)
    implementation(libs.retrofit.gson)           // shared Gson converter
    implementation(libs.gson)                    // @SerializedName on the shared error body
    implementation(libs.okhttp.core)
    implementation(libs.okhttp.logging.interceptor)
}
