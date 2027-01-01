package ai.universal.app

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import org.json.JSONArray
import org.json.JSONObject
import java.security.KeyStore
import java.util.UUID
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

internal data class UserMemory(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = createdAt
)

internal class UserMemoryStore(context: Context) {
    private val preferences = context.getSharedPreferences("universal_ai_user_memories", Context.MODE_PRIVATE)
    private val alias = "universal_ai_user_memory_key"
    private var loadFailed = false

    fun load(): List<UserMemory> {
        loadFailed = false
        return try {
            val encoded = preferences.getString("memories", null) ?: return emptyList()
            val bytes = Base64.decode(encoded, Base64.NO_WRAP)
            require(bytes.size > 12) { "Invalid encrypted memory data" }
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.DECRYPT_MODE, secretKey(), GCMParameterSpec(128, bytes.copyOfRange(0, 12)))
            val array = JSONArray(String(cipher.doFinal(bytes.copyOfRange(12, bytes.size)), Charsets.UTF_8))
            (0 until array.length()).map { index ->
                val item = array.getJSONObject(index)
                UserMemory(
                    id = item.getString("id"),
                    text = item.getString("text"),
                    createdAt = item.optLong("createdAt"),
                    updatedAt = item.optLong("updatedAt")
                )
            }
        } catch (_: Exception) {
            loadFailed = true
            emptyList()
        }
    }

    fun save(memories: List<UserMemory>) {
        if (loadFailed && preferences.contains("memories")) return
        val array = JSONArray()
        memories.forEach { memory ->
            array.put(JSONObject()
                .put("id", memory.id)
                .put("text", memory.text)
                .put("createdAt", memory.createdAt)
                .put("updatedAt", memory.updatedAt))
        }
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, secretKey())
        val encrypted = cipher.iv + cipher.doFinal(array.toString().toByteArray(Charsets.UTF_8))
        preferences.edit().putString("memories", Base64.encodeToString(encrypted, Base64.NO_WRAP)).apply()
    }

    private fun secretKey(): SecretKey {
        val keyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (keyStore.getKey(alias, null) as? SecretKey)?.let { return it }
        val generator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        generator.init(KeyGenParameterSpec.Builder(
            alias, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        ).setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setRandomizedEncryptionRequired(true)
            .build())
        return generator.generateKey()
    }
}
