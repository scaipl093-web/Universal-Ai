package ai.universal.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SoftwareProjectTemplateCatalogTest {
    @Test
    fun catalogContainsInitialProjectTypes() {
        val ids = SoftwareProjectTemplateCatalog.all().map { it.id }.toSet()
        assertTrue(ids.contains("data-analyzer"))
        assertTrue(ids.contains("android-app"))
        assertTrue(ids.contains("windows-utility"))
        assertTrue(ids.contains("web-app"))
    }

    @Test
    fun findsTemplateIgnoringIdCaseAndWhitespace() {
        val template = SoftwareProjectTemplateCatalog.find(" DATA-ANALYZER ")
        assertNotNull(template)
        assertEquals(SoftwareProjectTarget.DATA_ANALYZER, template?.target)
    }

    @Test
    fun returnsOnlyTemplatesForRequestedTarget() {
        val templates = SoftwareProjectTemplateCatalog.forTarget(SoftwareProjectTarget.WINDOWS_DESKTOP)
        assertEquals(1, templates.size)
        assertEquals("windows-utility", templates.single().id)
    }

    @Test
    fun unknownTemplateReturnsNull() {
        assertNull(SoftwareProjectTemplateCatalog.find("not-a-template"))
    }

    @Test
    fun suggestedFilePathsPassBlueprintPathSafetyValidation() {
        SoftwareProjectTemplateCatalog.all().forEach { template ->
            val blueprint = SoftwareProjectBlueprint(
                projectName = "StarterProject",
                target = template.target,
                userRequest = "Create " + template.title,
                goal = template.description,
                features = template.defaultFeatures,
                inputs = template.expectedInputs,
                outputs = template.expectedOutputs,
                constraints = template.constraints,
                acceptanceCriteria = listOf("Starter project structure is reviewable"),
                files = template.suggestedFiles
            )
            val validation = SoftwareProjectBlueprintValidator.validate(blueprint)
            assertTrue(template.id + ": " + validation.errors, validation.isValid)
        }
    }
}
