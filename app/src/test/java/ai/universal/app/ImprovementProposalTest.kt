package ai.universal.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class ImprovementProposalTest {
    @Test
    fun proposal_roundTripsAllFieldsThroughJson() {
        val original = ImprovementProposal(
            id = "test-id",
            sourceSuggestion = "Add Gujarati response mode",
            title = "Gujarati response mode",
            problem = "Gujarati input is translated to Hindi",
            expectedBehavior = "Reply in Gujarati",
            scope = "Language handling",
            affectedModules = listOf("MainActivity", "AiProvider"),
            risks = "Incorrect language detection",
            testCases = "Gujarati prompt returns Gujarati",
            createdAt = 123456789L,
            status = "ANALYZED"
        )

        val restored = ImprovementProposal.fromJson(original.toJson())

        assertEquals(original.id, restored.id)
        assertEquals(original.sourceSuggestion, restored.sourceSuggestion)
        assertEquals(original.title, restored.title)
        assertEquals(original.problem, restored.problem)
        assertEquals(original.expectedBehavior, restored.expectedBehavior)
        assertEquals(original.scope, restored.scope)
        assertEquals(original.affectedModules, restored.affectedModules)
        assertEquals(original.risks, restored.risks)
        assertEquals(original.testCases, restored.testCases)
        assertEquals(original.createdAt, restored.createdAt)
        assertEquals(original.status, restored.status)
    }

    @Test
    fun missingIdGetsGeneratedAndMissingStatusDefaultsToDraft() {
        val restored = ImprovementProposal.fromJson(
            org.json.JSONObject()
                .put("sourceSuggestion", "Improve offline mode")
                .put("title", "Offline mode")
        )

        assertNotEquals("", restored.id)
        assertEquals("DRAFT", restored.status)
        assertEquals("Improve offline mode", restored.sourceSuggestion)
    }
}
