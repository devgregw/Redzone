package dev.gregwhatley.redzone.util

import io.github.elcolto.geokjson.geojson.MultiPolygon
import io.github.elcolto.geokjson.geojson.Position
import io.github.elcolto.geokjson.turf.ExperimentalTurfApi
import io.github.elcolto.geokjson.turf.booleans.pointInPolygon

@OptIn(ExperimentalTurfApi::class)
fun pointInMultiPolygon(position: Position, multiPolygon: MultiPolygon, ignoreBoundary: Boolean = false) =
    multiPolygon.polygons.any { pointInPolygon(position, it, ignoreBoundary) }