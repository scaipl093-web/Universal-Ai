package ai.universal.app

/**
 * A reviewable description of a software project. This model does not write files
 * or execute generated code; it is the validated planning boundary for the
 * future isolated Software Factory workspace.
 */
internal enum class SoftwareProjectTarget {
    ANDROID_APP,
    WINDOWS_DESKTOP,
    WEB_APP,
    DATA_ANALYZER,
    REPORT_AUTOMATION,
    DASHBOARD
}

internal data class SoftwareProjectFile(
    val relativePath: String,
    val purpose: String,
    val language: String
)

internal data class SoftwareProjectBlueprint(
    val projectName: String,
    val target: SoftwareProjectTarget,
    val userRequest: String,
    val goal: String,
    val features: List<String>,
    val inputs: List<String> = emptyList(),
    val outputs: List<String> = emptyList(),
    val constraints: List<String> = emptyList(),
    val acceptanceCriteria: List<String> = emptyList(),
    val files: List<SoftwareProjectFile> = emptyList()
)

internal data class BlueprintValidation(
    val errors: List<String>,
    val warnings: List<String>
) {
    val isValid: Boolean get() = errors.isEmpty()
}

internal object SoftwareProjectBlueprintValidator {
    private const val MAX_FILES = 200
    private const val MAX_FEATURES = 100
    private const val MAX_TEXT_LENGTH = 4_000

    fun validate(blueprint: SoftwareProjectBlueprint): BlueprintValidation {
        val errors = mutableListOf<String>()
        val warnings = mutableListOf<String>()

        if (!blueprint.projectName.matches(Regex("[A-Za-z][A-Za-z0-9_-]{1,49}"))) {
            errors += "Project name must be 2–50 characters and use letters, numbers, '_' or '-'."
        }
        if (blueprint.userRequest.isBlank()) errors += "Original user request is required."
        if (blueprint.goal.isBlank()) errors += "Project goal is required."
        if (blueprint.userRequest.length > MAX_TEXT_LENGTH || blueprint.goal.length > MAX_TEXT_LENGTH) {
            errors += "Request and goal must not exceed $MAX_TEXT_LENGTH characters."
        }
        if (blueprint.features.isEmpty()) errors += "At least one feature is required."
        if (blueprint.features.size > MAX_FEATURES) errors += "Too many features."
        if (blueprint.features.any { it.isBlank() }) errors += "Feature descriptions cannot be blank."
        if (blueprint.acceptanceCriteria.isEmpty()) {
            warnings += "Acceptance criteria are missing; the project brief needs review before generation."
        }
        if (blueprint.files.size > MAX_FILES) errors += "File manifest exceeds the $MAX_FILES-file limit."

        val seen = mutableSetOf<String>()
        blueprint.files.forEach { file ->
            val path = file.relativePath
            val segments = path.split('/')
            val unsafe = path.isBlank() ||
                path.startsWith('/') ||
                path.startsWith('\\\\') ||
                path.contains('\\\\') ||
                path.contains(':') ||
                segments.any { it.isBlank() || it == "." || it == ".." } ||
                path.any { it.code < 32 }
            if (unsafe) {
                errors += "Unsafe relative file path: $path"
            } else if (!seen.add(path.lowercase())) {
                errors += "Duplicate file path: $path"
            }
            if (file.purpose.isBlank()) errors += "File purpose is required for: $path"
            if (file.language.isBlank()) errors += "File language is required for: $path"
        }

        if (blueprint.files.isEmpty()) {
            warnings += "No file manifest supplied yet; source generation cannot start."
        }
        return BlueprintValidation(errors.distinct(), warnings.distinct())
    }
}
