package ai.universal.app

import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

internal data class ImprovementProposal(
    val id: String = UUID.randomUUID().toString(),
    val sourceSuggestion: String,
    val title: String,
    val problem: String,
    val expectedBehavior: String,
    val scope: String,
    val affectedModules: List<String>,
    val risks: String,
    val testCases: String,
    val createdAt: Long = System.currentTimeMillis(),
    val status: String = "DRAFT"
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("sourceSuggestion", sourceSuggestion)
        .put("title", title)
        .put("problem", problem)
        .put("expectedBehavior", expectedBehavior)
        .put("scope", scope)
        .put("affectedModules", JSONArray(affectedModules))
        .put("risks", risks)
        .put("testCases", testCases)
        .put("createdAt", createdAt)
        .put("status", status)

    companion object {
        fun fromJson(json: JSONObject): ImprovementProposal = ImprovementProposal(
            id = json.optString("id").ifBlank { UUID.randomUUID().toString() },
            sourceSuggestion = json.optString("sourceSuggestion"),
            title = json.optString("title"),
            problem = json.optString("problem"),
            expectedBehavior = json.optString("expectedBehavior"),
            scope = json.optString("scope"),
            affectedModules = json.optJSONArray("affectedModules")?.let { array ->
                (0 until array.length()).map { array.optString(it) }.filter { it.isNotBlank() }
            } ?: emptyList(),
            risks = json.optString("risks"),
            testCases = json.optString("testCases"),
            createdAt = json.optLong("createdAt", System.currentTimeMillis()),
            status = json.optString("status", "DRAFT")
        )
    }
}
