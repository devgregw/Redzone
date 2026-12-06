package dev.gregwhatley.redzone.service.outlook

sealed class OutlookType private constructor(val path: String, val description: String) {
    sealed class Convective private constructor(path: String, description: String): OutlookType("convective/${path}", description) {
        data class Categorical(val day: Int): Convective("$day/cat", "Categorical • Day $day")
        data class Wind(val day: Int): Convective("$day/wind", "Wind • Day $day")
        data class Hail(val day: Int): Convective("$day/hail", "Hail • Day $day")
        data class Tornado(val day: Int): Convective("$day/tornado", "Tornado • Day $day")
        data class Probabilistic(val day: Int): Convective("$day/prob", "Probabilistic • Day $day")
    }

    data class Fire(val day: Int): OutlookType("fire/$day", "Fire • Day $day")
}
