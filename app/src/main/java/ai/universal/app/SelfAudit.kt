package ai.universal.app

import android.content.Context
import android.content.Intent
import android.speech.RecognizerIntent
import java.net.URL
import java.security.KeyStore

internal data class SelfAuditCheck(
    val title: String,
    val status: String,
    val detail: String
)

internal object SelfAudit {
    fun run(
        context: Context,
        provider: AiProviderConfig?,
        memoryContextEnabled: Boolean
    ): List<SelfAuditCheck> {
        val checks = mutableListOf<SelfAuditCheck>()

        if (provider == null) {
            checks += SelfAuditCheck(
                "AI Provider",
                "ACTION NEEDED",
                "अभी कोई AI Provider configure नहीं है। AI chat और remote improvement analysis उपलब्ध नहीं होंगे।"
            )
        } else {
            val validHttps = runCatching {
                val parsed = URL(provider.endpoint.trim())
                parsed.protocol.equals("https", ignoreCase = true) &&
                    parsed.host.isNotBlank() && parsed.userInfo == null &&
                    parsed.query == null && parsed.ref == null
            }.getOrDefault(false)
            checks += SelfAuditCheck(
                "AI Provider configuration",
                if (validHttps && provider.model.isNotBlank() && provider.apiKey.isNotBlank()) "PASS" else "CHECK",
                if (validHttps && provider.model.isNotBlank() && provider.apiKey.isNotBlank())
                    "HTTPS endpoint, model और API credential मौजूद हैं। Credential का मूल्य यहाँ नहीं दिखाया जाता।"
                else "Endpoint, model या credential configuration अधूरी/अमान्य है। API key को किसी के साथ साझा न करें।"
            )
        }

        val keystoreAvailable = runCatching {
            KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
            true
        }.getOrDefault(false)
        checks += SelfAuditCheck(
            "Android Keystore",
            if (keystoreAvailable) "PASS" else "FAIL",
            if (keystoreAvailable) "Android Keystore इस डिवाइस पर उपलब्ध है। यह जाँच मौजूदा encrypted files को decrypt करके सत्यापित नहीं करती।"
            else "Android Keystore उपलब्ध नहीं हुआ। Encrypted storage की जाँच आवश्यक है।"
        )

        val speechAvailable = runCatching {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
            context.packageManager.resolveActivity(intent, 0) != null
        }.getOrDefault(false)
        checks += SelfAuditCheck(
            "Voice input",
            if (speechAvailable) "AVAILABLE" else "CHECK",
            if (speechAvailable) "Speech recognition activity उपलब्ध दिखती है; वास्तविक microphone और language test अभी नहीं हुआ।"
            else "इस डिवाइस पर speech recognition activity नहीं मिली।"
        )

        checks += SelfAuditCheck(
            "Saved Memory sharing",
            if (memoryContextEnabled) "REVIEW" else "SAFE DEFAULT",
            if (memoryContextEnabled) "Memory AI ON है। Saved Memory remote provider को भेजने से पहले अलग consent आवश्यक है।"
            else "Memory AI OFF है; Saved Memory सामान्य chat request में शामिल नहीं होगी।"
        )

        checks += SelfAuditCheck(
            "Self-build capability",
            "NOT IMPLEMENTED",
            "ऐप अभी अपने source code को स्वयं edit, test या build नहीं करता। Self-improvement analysis केवल योजना तैयार करता है।"
        )

        checks += SelfAuditCheck(
            "Offline AI",
            "NOT IMPLEMENTED",
            "स्थानीय/offline language model अभी जोड़ा नहीं गया है।"
        )

        return checks
    }
}
