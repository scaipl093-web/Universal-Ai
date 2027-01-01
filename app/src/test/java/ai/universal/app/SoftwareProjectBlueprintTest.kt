package ai.universal.app

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SoftwareProjectBlueprintTest {
    private fun validBlueprint(
        files: List<SoftwareProjectFile> = listOf(
            SoftwareProjectFile("src/Main.kt", "Application entry point", "Kotlin")
        )
    ) = SoftwareProjectBlueprint(
        projectName = "TollAnalyzer",
        target = SoftwareProjectTarget.DATA_ANALYZER,
        userRequest = "Create a toll report analyzer",
        goal = "Import, filter and summarize toll reports",
        features = listOf("CSV import", "Lane-wise summary"),
        acceptanceCriteria = listOf("CSV import works", "Summary totals are correct"),
        files = files
    )

    @Test
    fun acceptsSafeReviewableBlueprint() {
        val result = SoftwareProjectBlueprintValidator.validate(validBlueprint())
        assertTrue(result.isValid)
        assertTrue(result.errors.isEmpty())
    }

    @Test
    fun rejectsPathTraversalAndAbsolutePaths() {
        val result = SoftwareProjectBlueprintValidator.validate(
            validBlueprint(
                listOf(
                    SoftwareProjectFile("../outside.txt", "Escape workspace", "Text"),
                    SoftwareProjectFile("/root.txt", "Absolute path", "Text")
                )
            )
        )
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("Unsafe relative file path") })
    }

    @Test
    fun rejectsDuplicatePathsIgnoringCase() {
        val result = SoftwareProjectBlueprintValidator.validate(
            validBlueprint(
                listOf(
                    SoftwareProjectFile("src/Main.kt", "Main", "Kotlin"),
                    SoftwareProjectFile("SRC/main.kt", "Duplicate", "Kotlin")
                )
            )
        )
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("Duplicate file path") })
    }

    @Test
    fun warnsWhenAcceptanceCriteriaOrFileManifestAreMissing() {
        val result = SoftwareProjectBlueprintValidator.validate(
            validBlueprint(files = emptyList()).copy(acceptanceCriteria = emptyList())
        )
        assertTrue(result.isValid)
        assertTrue(result.warnings.size >= 2)
    }

    @Test
    fun rejectsMissingGoalAndFeatures() {
        val result = SoftwareProjectBlueprintValidator.validate(
            validBlueprint().copy(goal = " ", features = emptyList())
        )
        assertFalse(result.isValid)
    }
}
