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

internal data class ChatMessage(val text: String, val fromUser: Boolean)

internal class ConversationStore(context: Context) {
    private val preferences = context.getSharedPreferences("universal_ai_secure_history", Context.MODE_PRIVATE)
    private val alias = "universal_ai_conversation_key"
    private var loadFailed = false

    fun load(): List<ChatMessage> {
        loadFailed = false
        return try {
            val encoded = preferences.getString("messages", null) ?: return emptyList()
            val combined = Base64.decode(encoded, Base64.NO_WRAP)
            require(combined.size > 12) { "Invalid encrypted history" }
            val iv = combined.copyOfRange(0, 12)
            val encrypted = combined.copyOfRange(12, combined.size)
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.DECRYPT_MODE, getOrCreateKey(), GCMParameterSpec(128, iv))
            val array = JSONArray(String(cipher.doFinal(encrypted), Charsets.UTF_8))
            (0 until array.length()).map { index ->
                val item = array.getJSONObject(index)
                ChatMessage(item.getString("text"), item.getBoolean("fromUser"))
            }
        } catch (_: Exception) {
            loadFailed = true
            emptyList()
        }
    }

    fun save(messages: List<ChatMessage>) {
        if (loadFailed && preferences.contains("messages")) return
        val array = JSONArray()
        messages.forEach { message ->
            array.put(JSONObject().put("text", message.text).put("fromUser", message.fromUser))
        }
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, getOrCreateKey())
        val encrypted = cipher.iv + cipher.doFinal(array.toString().toByteArray(Charsets.UTF_8))
        preferences.edit().putString("messages", Base64.encodeToString(encrypted, Base64.NO_WRAP)).apply()
    }

    fun clear() {
        preferences.edit().remove("messages").apply()
        loadFailed = false
    }

    private fun getOrCreateKey(): SecretKey {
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
