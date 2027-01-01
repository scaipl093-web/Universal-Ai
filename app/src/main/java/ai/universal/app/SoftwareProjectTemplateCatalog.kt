package ai.universal.app

/** Curated starter blueprints; these templates do not generate or execute source code. */
internal data class SoftwareProjectTemplate(
    val id: String,
    val target: SoftwareProjectTarget,
    val title: String,
    val description: String,
    val defaultFeatures: List<String>,
    val expectedInputs: List<String>,
    val expectedOutputs: List<String>,
    val constraints: List<String>,
    val suggestedFiles: List<SoftwareProjectFile>
)

internal object SoftwareProjectTemplateCatalog {
    private val templates = listOf(
        SoftwareProjectTemplate(
            id = "data-analyzer",
            target = SoftwareProjectTarget.DATA_ANALYZER,
            title = "Data Analyzer",
            description = "Import structured files, validate rows, filter records and calculate summaries.",
            defaultFeatures = listOf("CSV/XLSX import planning", "Column mapping", "Search and filters", "Summary calculations", "Export planning"),
            expectedInputs = listOf("CSV or XLSX files", "Column mapping", "User-selected filters"),
            expectedOutputs = listOf("Filtered records", "Summary totals", "Exportable report"),
            constraints = listOf("Preserve source files", "Validate input before processing", "Report malformed rows"),
            suggestedFiles = listOf(
                SoftwareProjectFile("README.md", "Project instructions", "Markdown"),
                SoftwareProjectFile("docs/REQUIREMENTS.md", "Requirements and acceptance criteria", "Markdown"),
                SoftwareProjectFile("src/Analyzer.kt", "Analysis logic placeholder", "Kotlin"),
                SoftwareProjectFile("src/ImportMapping.kt", "Input mapping placeholder", "Kotlin"),
                SoftwareProjectFile("src/AnalyzerTest.kt", "Analysis test plan placeholder", "Kotlin")
            )
        ),
        SoftwareProjectTemplate(
            id = "android-app",
            target = SoftwareProjectTarget.ANDROID_APP,
            title = "Android App",
            description = "Plan an Android application with screens, local data and permission boundaries.",
            defaultFeatures = listOf("Screen flow", "Input validation", "Local storage plan", "Accessibility review", "Automated test plan"),
            expectedInputs = listOf("User actions", "App settings", "Optional imported data"),
            expectedOutputs = listOf("Android application project", "Test report", "APK when build environment is available"),
            constraints = listOf("Ask before permissions", "Do not install silently", "Protect user data"),
            suggestedFiles = listOf(
                SoftwareProjectFile("README.md", "Project instructions", "Markdown"),
                SoftwareProjectFile("docs/REQUIREMENTS.md", "Requirements", "Markdown"),
                SoftwareProjectFile("app/src/main/AndroidManifest.xml", "Android manifest placeholder", "XML"),
                SoftwareProjectFile("app/src/main/java/AppEntry.kt", "Application entry placeholder", "Kotlin"),
                SoftwareProjectFile("app/src/test/java/AppEntryTest.kt", "Unit test placeholder", "Kotlin")
            )
        ),
        SoftwareProjectTemplate(
            id = "windows-utility",
            target = SoftwareProjectTarget.WINDOWS_DESKTOP,
            title = "Windows Utility",
            description = "Plan a lightweight Windows desktop utility with a reviewable build workflow.",
            defaultFeatures = listOf("Desktop workflow", "Local settings", "Import/export", "Error handling", "Build and test plan"),
            expectedInputs = listOf("User actions", "Local files selected by the user"),
            expectedOutputs = listOf("Windows project source", "Test report", "EXE when a supported builder is available"),
            constraints = listOf("Never overwrite existing files without approval", "No silent installation", "Keep dependencies minimal"),
            suggestedFiles = listOf(
                SoftwareProjectFile("README.md", "Project instructions", "Markdown"),
                SoftwareProjectFile("docs/REQUIREMENTS.md", "Requirements", "Markdown"),
                SoftwareProjectFile("src/AppEntry.cs", "Desktop entry placeholder", "C#"),
                SoftwareProjectFile("tests/AppEntryTests.cs", "Unit test placeholder", "C#")
            )
        ),
        SoftwareProjectTemplate(
            id = "web-app",
            target = SoftwareProjectTarget.WEB_APP,
            title = "Web App",
            description = "Plan a browser-based application with clear API and data boundaries.",
            defaultFeatures = listOf("Responsive screens", "Form validation", "API boundary", "Error states", "Browser test plan"),
            expectedInputs = listOf("User actions", "Form data", "Optional API responses"),
            expectedOutputs = listOf("Web project source", "Build report", "Deployable bundle when supported"),
            constraints = listOf("No secrets in client code", "Validate untrusted input", "Ask before deployment"),
            suggestedFiles = listOf(
                SoftwareProjectFile("README.md", "Project instructions", "Markdown"),
                SoftwareProjectFile("docs/REQUIREMENTS.md", "Requirements", "Markdown"),
                SoftwareProjectFile("src/App.tsx", "Web application placeholder", "TypeScript"),
                SoftwareProjectFile("src/App.test.tsx", "UI test placeholder", "TypeScript")
            )
        )
    )

    fun all(): List<SoftwareProjectTemplate> = templates

    fun find(id: String): SoftwareProjectTemplate? =
        templates.firstOrNull { it.id.equals(id.trim(), ignoreCase = true) }

    fun forTarget(target: SoftwareProjectTarget): List<SoftwareProjectTemplate> =
        templates.filter { it.target == target }
}
