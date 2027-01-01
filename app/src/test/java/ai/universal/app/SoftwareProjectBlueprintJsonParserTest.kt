package ai.universal.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class SoftwareProjectBlueprintJsonParserTest {
    @Test
    fun parsesValidBlueprintAndFileManifest() {
        val blueprint = SoftwareProjectBlueprintJsonParser.parse(validJson())
        assertEquals("TollAnalyzer", blueprint.projectName)
        assertEquals(SoftwareProjectTarget.DATA_ANALYZER, blueprint.target)
        assertEquals(2, blueprint.features.size)
        assertEquals("src/Analyzer.kt", blueprint.files.single().relativePath)
    }

    @Test
    fun rejectsUnknownTarget() {
        assertThrows(IllegalArgumentException::class.java) {
            SoftwareProjectBlueprintJsonParser.parse(validJson().replace("DATA_ANALYZER", "MAGIC_APP"))
        }
    }

    @Test
    fun rejectsUnsafeFilePath() {
        assertThrows(IllegalArgumentException::class.java) {
            SoftwareProjectBlueprintJsonParser.parse(validJson().replace("src/Analyzer.kt", "../escape.kt"))
        }
    }

    @Test
    fun rejectsNonStringFeatureValues() {
        assertThrows(IllegalArgumentException::class.java) {
            SoftwareProjectBlueprintJsonParser.parse(validJson().replace("\"CSV import\"", "42"))
        }
    }

    @Test
    fun rejectsMissingRequiredFields() {
        assertThrows(IllegalArgumentException::class.java) {
            SoftwareProjectBlueprintJsonParser.parse(validJson().replace("\"goal\":\"Import and summarize toll reports\",", ""))
        }
    }

    private fun validJson() = """
        {
          "projectName":"TollAnalyzer",
          "target":"DATA_ANALYZER",
          "userRequest":"Create a toll report analyzer",
          "goal":"Import and summarize toll reports",
          "features":["CSV import","Lane-wise totals"],
          "inputs":["CSV/XLSX files"],
          "outputs":["Excel summary"],
          "constraints":["Never overwrite source files"],
          "acceptanceCriteria":["Totals match source data"],
          "files":[
            {"relativePath":"src/Analyzer.kt","purpose":"Analysis logic","language":"Kotlin"}
          ]
        }
    """.trimIndent()
}
