package dev.gregwhatley.redzone.util

import io.github.elcolto.geokjson.geojson.Feature
import io.github.elcolto.geokjson.geojson.Geometry

inline fun <reified R: Geometry> Feature<Geometry>.castGeometryOrNull(type: Class<R> = R::class.java) =
    (geometry as? R)?.let { Feature(it, properties, id, bbox, foreignMembers) }