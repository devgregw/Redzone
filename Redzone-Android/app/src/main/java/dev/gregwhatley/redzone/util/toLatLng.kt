package dev.gregwhatley.redzone.util

import com.google.android.gms.maps.model.LatLng
import io.github.elcolto.geokjson.geojson.Position

fun Position.toLatLng() = LatLng(latitude, longitude)