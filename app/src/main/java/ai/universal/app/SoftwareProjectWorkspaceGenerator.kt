package ai.universal.app

import java.io.File
import java.io.IOException

internal data class WorkspaceGenerationResult(
    val projectDirectory: File,
    val createdFiles: List<String>
)

/**
 * Creates a new starter-project directory only. It never overwrites an existing
 * project and never executes generated code. Callers must supply an app-private
 * workspace directory, not an arbitrary user path.
 */
internal object SoftwareProjectWorkspaceGenerator {
    fun createStarterProject(
        workspaceRoot: File,
        blueprint: SoftwareProjectBlueprint
    ): WorkspaceGenerationResult {
        val validation = SoftwareProjectBlueprintValidator.validate(blueprint)
        require(validation.isValid) {
            "Blueprint is invalid: " + validation.errors.joinToString("; ")
        }
        require(blueprint.files.isNotEmpty()) {
            "A non-empty file manifest is required before project creation."
        }

        if (!workspaceRoot.exists() && !workspaceRoot.mkdirs()) {
            throw IOException("Could not create workspace root.")
        }
        require(workspaceRoot.isDirectory) { "Workspace root must be a directory." }

        val canonicalRoot = workspaceRoot.canonicalFile
        val projectDirectory = File(canonicalRoot, blueprint.projectName)
        require(projectDirectory.canonicalFile.parentFile == canonicalRoot) {
            "Project directory must remain directly inside the workspace root."
        }
        check(!projectDirectory.exists()) {
            "Project already exists. Existing projects are never overwritten."
        }
        check(projectDirectory.mkdir()) { "Could not create a new project directory." }

        val created = mutableListOf<String>()
        try {
            blueprint.files.forEach { spec ->
                val destination = File(projectDirectory, spec.relativePath)
                val canonicalDestination = destination.canonicalFile
                require(canonicalDestination.path.startsWith(projectDirectory.canonicalPath + File.separator)) {
                    "File path escapes project workspace: " + spec.relativePath
                }
                val parent = canonicalDestination.parentFile
                    ?: throw IOException("Missing parent directory for " + spec.relativePath)
                if (!parent.exists() && !parent.mkdirs()) {
                    throw IOException("Could not create directory for " + spec.relativePath)
                }
                check(!canonicalDestination.exists()) {
                    "Duplicate or existing project file: " + spec.relativePath
                }
                canonicalDestination.writeText(renderStarterContent(blueprint, spec))
                created += spec.relativePath
            }
        } catch (failure: Exception) {
            projectDirectory.deleteRecursively()
            throw failure
        }

        return WorkspaceGenerationResult(projectDirectory, created)
    }

    private fun renderStarterContent(
        blueprint: SoftwareProjectBlueprint,
        file: SoftwareProjectFile
    ): String {
        return when {
            file.relativePath.equals("README.md", ignoreCase = true) -> buildString {
                appendLine("# " + blueprint.projectName)
                appendLine()
                appendLine(blueprint.goal)
                appendLine()
                appendLine("## Features")
                blueprint.features.forEach { appendLine("- " + it) }
                appendLine()
                appendLine("## Inputs")
                blueprint.inputs.forEach { appendLine("- " + it) }
                appendLine()
                appendLine("## Outputs")
                blueprint.outputs.forEach { appendLine("- " + it) }
                appendLine()
                appendLine("## Safety")
                appendLine("- Starter scaffold only; generated code has not been executed.")
                appendLine("- Review files and dependencies before building or installing.")
            }
            file.relativePath.equals("docs/REQUIREMENTS.md", ignoreCase = true) -> buildString {
                appendLine("# Requirements")
                appendLine()
                appendLine("## Original request")
                appendLine(blueprint.userRequest)
                appendLine()
                appendLine("## Acceptance criteria")
                blueprint.acceptanceCriteria.forEach { appendLine("- " + it) }
                appendLine()
                appendLine("## Constraints")
                blueprint.constraints.forEach { appendLine("- " + it) }
            }
            else -> buildString {
                appendLine("// Starter placeholder: " + file.purpose)
                appendLine("// Language: " + file.language)
                appendLine("// Project: " + blueprint.projectName)
                appendLine("// Implement and review this file before running any build.")
            }
        }
    }
}
