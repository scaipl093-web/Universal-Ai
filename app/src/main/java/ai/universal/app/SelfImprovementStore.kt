package ai.universal.app

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import org.json.JSONArray
import org.json.JSONObject
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/**
 * Stores improvement suggestions and their AI analyses locally with Android Keystore AES-GCM.
 * It never generates, executes, or applies code changes.
 */
internal class SelfImprovementStore(context: Context) {
    private val preferences = context.getSharedPreferences("universal_ai_improvement_ideas", Context.MODE_PRIVATE)
    private val alias = "universal_ai_improvement_key"

    fun load(): List<String> = try {
        val array = JSONArray(decrypt("ideas") ?: return emptyList())
        (0 until array.length()).map { array.getString(it) }
    } catch (_: Exception) {
        emptyList()
    }

    fun save(ideas: List<String>) {
        val array = JSONArray()
        ideas.forEach { array.put(it) }
        encrypt("ideas", array.toString())
    }

    fun loadAnalyses(): Map<String, String> = try {
        val json = JSONObject(decrypt("analyses") ?: return emptyMap())
        json.keys().asSequence().associateWith { json.getString(it) }
    } catch (_: Exception) {
        emptyMap()
    }

    fun saveAnalyses(analyses: Map<String, String>) {
        val json = JSONObject()
        analyses.forEach { (suggestion, analysis) -> json.put(suggestion, analysis) }
        encrypt("analyses", json.toString())
    }

    fun loadProposals(): List<ImprovementProposal> = try {
        val array = JSONArray(decrypt("proposals") ?: return emptyList())
        (0 until array.length()).mapNotNull { index ->
            runCatching { ImprovementProposal.fromJson(array.getJSONObject(index)) }.getOrNull()
        }
    } catch (_: Exception) {
        emptyList()
    }

    fun saveProposals(proposals: List<ImprovementProposal>) {
        val array = JSONArray()
        proposals.forEach { array.put(it.toJson()) }
        encrypt("proposals", array.toString())
    }

    private fun encrypt(key: String, value: String) {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, secretKey())
        val encrypted = cipher.iv + cipher.doFinal(value.toByteArray(Charsets.UTF_8))
        preferences.edit().putString(key, Base64.encodeToString(encrypted, Base64.NO_WRAP)).apply()
    }

    private fun decrypt(key: String): String? {
        val encoded = preferences.getString(key, null) ?: return null
        val bytes = Base64.decode(encoded, Base64.NO_WRAP)
        require(bytes.size > 12)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, secretKey(), GCMParameterSpec(128, bytes.copyOfRange(0, 12)))
        return String(cipher.doFinal(bytes.copyOfRange(12, bytes.size)), Charsets.UTF_8)
    }

    private fun secretKey(): SecretKey {
        val keyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (keyStore.getKey(alias, null) as? SecretKey)?.let { return it }
        val generator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        generator.init(
            KeyGenParameterSpec.Builder(
                alias,
                KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
            ).setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setRandomizedEncryptionRequired(true)
                .build()
        )
        return generator.generateKey()
    }
}
