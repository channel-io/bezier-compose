package io.channel.bezier.gradle

import org.gradle.api.DefaultTask
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.tasks.CacheableTask
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.gradle.api.tasks.TaskAction

@CacheableTask
abstract class GenerateBezierIconsTask : DefaultTask() {

    @get:InputFiles
    @get:PathSensitive(PathSensitivity.NAME_ONLY)
    abstract val iconXmlFiles: ConfigurableFileCollection

    @get:OutputDirectory
    abstract val commonOutputDirectory: DirectoryProperty

    @get:OutputDirectory
    abstract val androidOutputDirectory: DirectoryProperty

    @TaskAction
    fun generate() {
        val packageDirectory = commonOutputDirectory.get().asFile.resolve("io/channel/bezier/icon")
        packageDirectory.deleteRecursively()
        packageDirectory.mkdirs()

        val iconNames = mutableMapOf<String, String>()
        iconXmlFiles.files.sortedBy { it.name }.forEach { xml ->
            val resourceName = xml.nameWithoutExtension
            val iconName = BezierIconCodegen.iconName(resourceName)
            iconNames.put(iconName, resourceName)?.let { other ->
                error("$resourceName and $other both generate BezierIcons.$iconName")
            }
            packageDirectory.resolve("$iconName.kt")
                    .writeText(BezierIconCodegen.generate(xml, resourceName, iconName))
        }

        val androidPackageDirectory = androidOutputDirectory.get().asFile.resolve("io/channel/bezier")
        androidPackageDirectory.deleteRecursively()
        androidPackageDirectory.mkdirs()
        androidPackageDirectory.resolve("BezierIconResourceIds.kt")
                .writeText(BezierIconCodegen.resourceIdLookup(iconNames.values.sorted()))
    }
}
