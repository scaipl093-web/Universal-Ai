package ai.universal.app

import java.nio.file.Files
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SoftwareProjectWorkspaceGeneratorTest {
    private fun blueprint() = SoftwareProjectBlueprint(
        projectName = "TollAnalyzer",
        target = SoftwareProjectTarget.DATA_ANALYZER,
        userRequest = "Create a toll report analyzer",
        goal = "Import, filter and summarize toll reports",
        features = listOf("CSV import", "Lane-wise summary"),
        inputs = listOf("CSV files"),
        outputs = listOf("Summary report"),
        constraints = listOf("Keep original files unchanged"),
        acceptanceCriteria = listOf("CSV import works", "Totals are correct"),
        files = listOf(
            SoftwareProjectFile("README.md", "Project overview", "Markdown"),
            SoftwareProjectFile("docs/REQUIREMENTS.md", "Requirements", "Markdown"),
            SoftwareProjectFile("src/Analyzer.kt", "Analysis logic placeholder", "Kotlin")
        )
    )

    @Test
    fun createsStarterProjectInNewWorkspace() {
        val root = Files.createTempDirectory("universalai-workspace").toFile()
        try {
            val result = SoftwareProjectWorkspaceGenerator.createStarterProject(root, blueprint())
            assertTrue(result.projectDirectory.isDirectory)
            assertEquals(3, result.createdFiles.size)
            assertTrue(FileTest.exists(result.projectDirectory, "README.md"))
            assertTrue(FileTest.exists(result.projectDirectory, "docs/REQUIREMENTS.md"))
            assertTrue(FileTest.exists(result.projectDirectory, "src/Analyzer.kt"))
            assertTrue(FileTest.read(result.projectDirectory, "README.md").contains("TollAnalyzer"))
        } finally {
            root.deleteRecursively()
        }
    }

    @Test
    fun refusesToOverwriteExistingProject() {
        val root = Files.createTempDirectory("universalai-existing").toFile()
        try {
            val existing = java.io.File(root, "TollAnalyzer")
            assertTrue(existing.mkdir())
            val marker = java.io.File(existing, "keep.txt")
            marker.writeText("keep")
            try {
                SoftwareProjectWorkspaceGenerator.createStarterProject(root, blueprint())
                throw AssertionError("Expected existing project to be rejected")
            } catch (_: IllegalStateException) {
                assertTrue(marker.exists())
                assertEquals("keep", marker.readText())
            }
        } finally {
            root.deleteRecursively()
        }
    }

    @Test
    fun rejectsUnsafeBlueprintBeforeCreatingWorkspace() {
        val root = Files.createTempDirectory("universalai-unsafe").toFile()
        try {
            val unsafe = blueprint().copy(
                files = listOf(SoftwareProjectFile("../escape.txt", "Unsafe", "Text"))
            )
            try {
                SoftwareProjectWorkspaceGenerator.createStarterProject(root, unsafe)
                throw AssertionError("Expected unsafe path to be rejected")
            } catch (_: IllegalArgumentException) {
                assertFalse(java.io.File(root, "TollAnalyzer").exists())
            }
        } finally {
            root.deleteRecursively()
        }
    }
}

private object FileTest {
    fun exists(root: java.io.File, path: String): Boolean = java.io.File(root, path).isFile
    fun read(root: java.io.File, path: String): String = java.io.File(root, path).readText()
}
