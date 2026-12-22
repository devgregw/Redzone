package dev.gregwhatley.redzone.service.preferences

import android.util.Log
import dev.gregwhatley.redzone.service.outlook.OutlookType

fun OutlookType.Companion.fromPath(path: String): OutlookType? {
    val components = path.lowercase().split("/")
    if (components.count() < 2) {
        Log.w("Preferences", "Not enough components of '$path'.")
        return null
    }
    val day = components[1].toInt()
    return when(components[0]) {
        "convective" -> when(components[2]) {
            "cat" -> OutlookType.Convective.Categorical(day)
            "wind" -> OutlookType.Convective.Wind(day)
            "hail" -> OutlookType.Convective.Hail(day)
            "tornado" -> OutlookType.Convective.Tornado(day)
            "prob" -> OutlookType.Convective.Probabilistic(day)
            else -> {
                Log.e("Preferences", "'$path' did not match a valid outlook type.")
                null
            }
        }
        "fire" -> OutlookType.Fire(day)
        else -> {
            Log.e("Preferences", "'$path' did not match a valid outlook type.")
            null
        }
    }
}
