package repro

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.ExtensionAware
import org.gradle.api.plugins.ExtensionContainer

@Deprecated("Use the replacement instead.", level = DeprecationLevel.ERROR)
open class DeprecatedExtension : ExtensionAware {
  internal lateinit var container: ExtensionContainer

  override fun getExtensions(): ExtensionContainer {
    return container
  }
}

class BrokenPlugin : Plugin<Project> {
  override fun apply(project: Project) {
    @Suppress("DEPRECATION_ERROR")
    val extension = project.extensions.create("deprecated", DeprecatedExtension::class.java)

    val tasks = project.tasks as ExtensionAware

    extension.container = tasks.extensions
  }
}
