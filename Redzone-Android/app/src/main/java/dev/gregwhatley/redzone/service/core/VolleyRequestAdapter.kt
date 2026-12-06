package dev.gregwhatley.redzone.service.core

import android.content.Context
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import kotlinx.coroutines.suspendCancellableCoroutine
import java.net.URL
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class VolleyRequestAdapter(val context: Context): RequestAdaptable {
    override suspend fun data(url: URL): String = suspendCancellableCoroutine { continuation ->
        val queue = Volley.newRequestQueue(context)

        val request = StringRequest(
            Request.Method.GET,
            url.toString(),
            { response ->
                continuation.resume(response)
            },
            { error ->
                continuation.resumeWithException(error)
            }
        )

        continuation.invokeOnCancellation {
            request.cancel()
        }

        queue.add(request)
    }
}
