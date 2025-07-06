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



class AndroidLibraryComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.run {
            pluginManager.run {
                apply("runique.android.library")
                apply("org.jetbrains.kotlin.plugin.compose")
            }

            val extension = extensions.getByType<LibraryExtension>()

            configureAndroidCompose(extension)
        }
    }
}