import androidx.room.gradle.RoomExtension
import com.android.build.gradle.LibraryExtension
import com.rk.conventon.ExtensionType
import com.rk.conventon.configureAndroidCompose
import com.rk.conventon.configureBuildTypes
import com.rk.conventon.configureKotlinAndroid
import com.rk.conventon.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.kotlin
import org.jetbrains.kotlin.gradle.targets.js.ir.Library



class AndroidRoomConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.run {
            pluginManager.run {
                apply("androidx.room")
                apply("com.google.devtools.ksp")
            }

            extensions.configure<RoomExtension>(){
                schemaDirectory("$projectDir/schemas")
            }

            dependencies {
                "implementation"(libs.findLibrary("room.runtime").get())
                "implementation"(libs.findLibrary("room.ktx").get())
                "ksp"(libs.findLibrary("room.compiler").get())
            }

            /*val extension = extensions.getByType<RoomExtension>()
            configureAndroidCompose(extension)*/
        }
    }
}