package ai.universal.app

import android.os.Bundle
import androidx.compose.ui.platform.LocalContext
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { UniversalAIHome() } }
    }
}

@Composable
private fun UniversalAIHome() {
    val context = LocalContext.current
    val store = remember(context) { ConversationStore(context.applicationContext) }
    var input by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf<ChatMessage>().apply { addAll(store.load()) } }
    LaunchedEffect(messages.size) { store.save(messages.toList()) }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text("UniversalAI", style = MaterialTheme.typography.headlineMedium)
            Text("आपका All-in-One Personal AI Platform", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(8.dp))
            Text("स्थिति: AI Engine कनेक्शन अगला विकास चरण है", style = MaterialTheme.typography.labelSmall)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(onClick = { messages.clear(); store.clear() }, enabled = messages.isNotEmpty()) { Text("Clear history") }
            }
            Spacer(Modifier.height(8.dp))

            LazyColumn(modifier = Modifier.weight(1f).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(messages) { message ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (message.fromUser) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Text(message.text, modifier = Modifier.padding(12.dp))
                    }
                }
            }

            if (messages.isEmpty()) {
                Text("आपकी बातचीत इस डिवाइस पर सुरक्षित रूप से सेव होगी। अभी AI जवाब देने की सेवा कनेक्ट नहीं है।", style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(8.dp))
            }

            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("अपना सवाल लिखें…") },
                maxLines = 4
            )
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(onClick = {
                    val question = input.trim()
                    if (question.isNotEmpty()) {
                        messages.add(ChatMessage(question, true))
                        input = ""
                    }
                }) { Text("Send") }
            }
        }
    }
}
