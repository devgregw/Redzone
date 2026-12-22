package dev.gregwhatley.redzone.service.outlook

sealed class OutlookType private constructor(val path: String, val description: String) {
    companion object {
        val default = Convective.Categorical(1)
    }

    sealed class Convective private constructor(path: String, description: String): OutlookType("convective/${path}", description) {
        data class Categorical(val day: Int): Convective("$day/cat", "Categorical • Day $day")
        data class Wind(val day: Int): Convective("$day/wind", "Wind • Day $day")
        data class Hail(val day: Int): Convective("$day/hail", "Hail • Day $day")
        data class Tornado(val day: Int): Convective("$day/tornado", "Tornado • Day $day")
        data class Probabilistic(val day: Int): Convective("$day/prob", "Probabilistic • Day $day")

        val categorical: Categorical? = this as? Categorical
        val wind: Wind? = this as? Wind
        val hail: Hail? = this as? Hail
        val tornado: Tornado? = this as? Tornado
        val probabilistic: Probabilistic? = this as? Probabilistic
    }

    data class Fire(val day: Int): OutlookType("fire/$day", "Fire • Day $day")

    var convective: Convective? = this as? Convective
    var fire: Fire? = this as? Fire
}
