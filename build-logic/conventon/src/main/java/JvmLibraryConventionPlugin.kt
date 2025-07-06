import com.android.build.gradle.LibraryExtension
import com.rk.conventon.ExtensionType
import com.rk.conventon.configureBuildTypes
import com.rk.conventon.configureKotlinAndroid
import com.rk.conventon.configureKotlinJvm
import com.rk.conventon.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.kotlin


// We can copy from domain - build.gradle.kts
class JvmLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.run {
            pluginManager.apply("org.jetbrains.kotlin.jvm")
            configureKotlinJvm()
        }
    }
}