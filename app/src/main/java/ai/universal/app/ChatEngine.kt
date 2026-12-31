package ai.universal.app

import java.util.Locale

/**
 * Small offline fallback used until a remote/local language model is configured.
 * It deliberately supports only a few transparent operations; it does not pretend
 * to be a full AI assistant.
 */
class ChatEngine {
    fun reply(input: String): String {
        val text = input.trim()
        if (text.isEmpty()) return "कृपया अपना सवाल लिखें।"

        val normalized = text.lowercase(Locale.ROOT)
        if (normalized.matches(Regex("^(hi|hello|hey|namaste|नमस्ते|हाय)(\\\\s+.*)?$"))) {
            return "नमस्ते! मैं ठीक हूँ। आप कैसे हैं? 😊"
        }
        if (normalized.contains("kaise ho") || normalized.contains("कैसे हो")) {
            return "मैं ठीक हूँ! 😊 बताइए, आज मैं आपकी क्या मदद करूँ?"
        }

        val expression = text
            .replace("×", "*")
            .replace("÷", "/")
            .replace(Regex("(?i)\\\\s*(kitna|kya hoga|solve|calculate)\\\\s*"), " ")
            .trim()
        if (expression.matches(Regex("[0-9+*/().\\\\s-]+")) &&
            expression.any { it.isDigit() } &&
            expression.any { it in "+-*/" }
        ) {
            return try {
                val result = ArithmeticParser(expression).parse()
                "उत्तर: ${formatNumber(result)}"
            } catch (_: Exception) {
                "इस गणितीय सवाल को समझ नहीं पाया। कृपया इसे जैसे 2 + 2 लिखकर भेजें।"
            }
        }

        return "यह सवाल समझने के लिए अभी ऑनलाइन AI सेवा कनेक्ट करनी बाकी है। फिलहाल मैं अभिवादन और सामान्य गणित के कुछ सवाल ऑफलाइन हल कर सकता हूँ।"
    }

    private fun formatNumber(value: Double): String =
        if (value.isFinite() && value == value.toLong().toDouble()) value.toLong().toString()
        else String.format(Locale.ROOT, "%.6f", value).trimEnd('0').trimEnd('.')
}

private class ArithmeticParser(private val source: String) {
    private var position = 0

    fun parse(): Double {
        val value = expression()
        skipSpaces()
        require(position == source.length) { "Unexpected input" }
        require(value.isFinite()) { "Non-finite result" }
        return value
    }

    private fun expression(): Double {
        var value = term()
        while (true) {
            skipSpaces()
            value = when {
                consume('+') -> value + term()
                consume('-') -> value - term()
                else -> return value
            }
        }
    }

    private fun term(): Double {
        var value = factor()
        while (true) {
            skipSpaces()
            value = when {
                consume('*') -> value * factor()
                consume('/') -> {
                    val divisor = factor()
                    require(divisor != 0.0) { "Division by zero" }
                    value / divisor
                }
                else -> return value
            }
        }
    }

    private fun factor(): Double {
        skipSpaces()
        if (consume('+')) return factor()
        if (consume('-')) return -factor()
        if (consume('(')) {
            val value = expression()
            skipSpaces()
            require(consume(')')) { "Missing closing parenthesis" }
            return value
        }
        val start = position
        while (position < source.length &&
            (source[position].isDigit() || source[position] == '.')) position++
        require(position > start) { "Number expected" }
        return source.substring(start, position).toDouble()
    }

    private fun consume(char: Char): Boolean {
        if (position < source.length && source[position] == char) {
            position++
            return true
        }
        return false
    }

    private fun skipSpaces() {
        while (position < source.length && source[position].isWhitespace()) position++
    }
}
