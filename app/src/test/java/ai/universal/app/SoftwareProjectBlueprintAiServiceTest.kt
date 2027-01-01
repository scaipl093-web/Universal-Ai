package ai.universal.app

import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class SoftwareProjectBlueprintAiServiceTest {
    @Test
    fun promptIncludesTargetSchemaAndSafetyRules() {
        val template = SoftwareProjectTemplateCatalog.find("data-analyzer")!!
        val prompt = SoftwareProjectBlueprintAiService.buildPrompt(
            "Create a toll report analyzer with lane and shift filters",
            template
        )
        assertTrue(prompt.contains("\"target\":\"DATA_ANALYZER\""))
        assertTrue(prompt.contains("acceptanceCriteria"))
        assertTrue(prompt.contains("must not contain '..'"))
        assertTrue(prompt.contains("Create a toll report analyzer"))
    }

    @Test
    fun rejectsBlankOrOversizedRequests() {
        val template = SoftwareProjectTemplateCatalog.find("data-analyzer")!!
        assertThrows(IllegalArgumentException::class.java) {
            SoftwareProjectBlueprintAiService.buildPrompt("  ", template)
        }
        assertThrows(IllegalArgumentException::class.java) {
            SoftwareProjectBlueprintAiService.buildPrompt("x".repeat(4_001), template)
        }
    }

    @Test
    fun templateTargetIsFixedInPrompt() {
        val template = SoftwareProjectTemplateCatalog.find("windows-utility")!!
        val prompt = SoftwareProjectBlueprintAiService.buildPrompt("Make a small utility", template)
        assertTrue(prompt.contains("Use this fixed target: WINDOWS_DESKTOP."))
        assertFalse(prompt.contains("Use this fixed target: WEB_APP."))
    }
}
