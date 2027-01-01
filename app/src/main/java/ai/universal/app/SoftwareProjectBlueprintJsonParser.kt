package ai.universal.app

import org.json.JSONArray
import org.json.JSONObject

/**
 * Converts a reviewed JSON project brief into the app's validated blueprint model.
 * Parsing is deliberately strict: malformed or unknown target values are rejected.
 */
internal object SoftwareProjectBlueprintJsonParser {
    fun parse(jsonText: String): SoftwareProjectBlueprint {
        require(jsonText.isNotBlank()) { "Project brief JSON is empty." }
        require(jsonText.length <= 256_000) { "Project brief JSON is too large." }
        val root = JSONObject(jsonText)
        val targetName = root.requiredString("target")
        val target = runCatching { SoftwareProjectTarget.valueOf(targetName.trim().uppercase()) }
            .getOrElse { throw IllegalArgumentException("Unsupported project target: $targetName") }

        val filesJson = root.optJSONArray("files") ?: JSONArray()
        val files = buildList {
            for (index in 0 until filesJson.length()) {
                val item = filesJson.optJSONObject(index)
                    ?: throw IllegalArgumentException("File entry at index $index must be an object.")
                add(
                    SoftwareProjectFile(
                        relativePath = item.requiredString("relativePath"),
                        purpose = item.requiredString("purpose"),
                        language = item.requiredString("language")
                    )
                )
            }
        }

        val blueprint = SoftwareProjectBlueprint(
            projectName = root.requiredString("projectName"),
            target = target,
            userRequest = root.requiredString("userRequest"),
            goal = root.requiredString("goal"),
            features = root.stringArray("features"),
            inputs = root.stringArray("inputs"),
            outputs = root.stringArray("outputs"),
            constraints = root.stringArray("constraints"),
            acceptanceCriteria = root.stringArray("acceptanceCriteria"),
            files = files
        )
        val validation = SoftwareProjectBlueprintValidator.validate(blueprint)
        require(validation.isValid) {
            "Project brief is invalid: " + validation.errors.joinToString("; ")
        }
        return blueprint
    }

    private fun JSONObject.requiredString(key: String): String {
        require(has(key) && !isNull(key)) { "Required field '$key' is missing." }
        val value = optString(key, "").trim()
        require(value.isNotEmpty()) { "Required field '$key' is blank." }
        return value
    }

    private fun JSONObject.stringArray(key: String): List<String> {
        val array = optJSONArray(key) ?: return emptyList()
        return buildList {
            for (index in 0 until array.length()) {
                val value = array.opt(index)
                require(value is String) { "Field '$key' must contain only strings." }
                add(value.trim())
            }
        }
    }
}
