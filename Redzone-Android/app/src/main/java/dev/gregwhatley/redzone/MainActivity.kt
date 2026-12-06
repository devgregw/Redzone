package dev.gregwhatley.redzone

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.LifecycleCoroutineScope
import dev.gregwhatley.redzone.service.core.VolleyRequestAdapter
import dev.gregwhatley.redzone.service.outlook.OutlookType
import dev.gregwhatley.redzone.service.outlook.OutlookService
import dev.gregwhatley.redzone.ui.theme.RedzoneTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlin.coroutines.coroutineContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RedzoneTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        Button(onClick = {
                            CoroutineScope(Dispatchers.IO).launch {
                                try {
                                    Log.i("Redzone", OutlookService(VolleyRequestAdapter(this@MainActivity))
                                        .fetchOutlook(OutlookType.Convective.Categorical(1)))
                                } catch (ex: Throwable) {
                                    Log.e("Redzone", "Request failed: $ex\n${ex.stackTraceToString()}", ex)
                                }
                            }
                        }, content = { Text("Test") })
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RedzoneTheme {
        Greeting("Android")
    }
}