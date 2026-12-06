package dev.gregwhatley.redzone.service.core

import java.net.URL

interface RequestAdaptable {
    suspend fun data(url: URL): String
}