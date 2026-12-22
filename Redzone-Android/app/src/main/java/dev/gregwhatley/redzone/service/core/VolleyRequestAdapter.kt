package dev.gregwhatley.redzone.service.core

import android.content.Context
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.firebase.Firebase
import com.google.firebase.appcheck.AppCheckToken
import com.google.firebase.appcheck.appCheck
import com.google.firebase.appcheck.component1
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.suspendCancellableCoroutine
import java.net.URL
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class VolleyRequestAdapter(val context: Context): RequestAdaptable {
    private val queue = Volley.newRequestQueue(context)

    private suspend fun getAppCheckToken(): AppCheckToken = suspendCancellableCoroutine { continuation ->
        Firebase.appCheck.getAppCheckToken(false).apply {
            addOnFailureListener {
                continuation.resumeWithException(it)
            }
            addOnSuccessListener {
                continuation.resume(it)
            }
            addOnCanceledListener {
                continuation.resumeWithException(CancellationException("App Check token task cancelled"))
            }
        }
    }

    override suspend fun data(url: URL): String {
        val token = getAppCheckToken().component1()
        return suspendCancellableCoroutine { continuation ->
            val request = object : StringRequest(
                Method.GET,
                url.toString(),
                { response ->
                    continuation.resume(response)
                },
                { error ->
                    continuation.resumeWithException(error)
                }
            ) {
                init {
                    setShouldCache(false)
                }

                override fun getHeaders(): Map<String?, String?> = mapOf("X-Firebase-AppCheck" to token)
            }

            continuation.invokeOnCancellation {
                request.cancel()
            }

            queue.add(request)
        }
    }
}
