package dev.gregwhatley.redzone.service.outlook

sealed class OutlookSeverity(val comparableValue: Int): Comparable<OutlookSeverity> {
    companion object {
        @Suppress("SpellCheckingInspection")
        fun fromID(id: String) = id.toFloatOrNull()?.let { Percentage(it) } ?: when (id) {
            "TSTM" -> GeneralThunder()
            "MRGL" -> Marginal()
            "SLGT" -> Slight()
            "ENH" -> Enhanced()
            "MDT" -> Moderate()
            "HIGH" -> High()
            "CIG1" -> CIG1()
            "CIG2" -> CIG2()
            "CIG3" -> CIG3()
            "SIGN" -> Significant()
            "SIGPROB" -> SigProbabilistic()
            "ELEV" -> FireWindRHElevated()
            "CRIT" -> FireWindRHCritical()
            "EXTM" -> FireWindRHExtreme()
            "IDRT" -> FireIsolatedDryT()
            "SDRT" -> FireScatteredDryT()
            else -> Unknown()
        }
    }

    override fun compareTo(other: OutlookSeverity) = comparableValue.compareTo(other.comparableValue)

    class GeneralThunder: OutlookSeverity(0)
    class Marginal: OutlookSeverity(1)
    class Slight: OutlookSeverity(2)
    class Enhanced: OutlookSeverity(3)
    class Moderate: OutlookSeverity(4)
    class High: OutlookSeverity(5)
    class Significant: OutlookSeverity(10)
    class SigProbabilistic: OutlookSeverity(10)
    class CIG1: OutlookSeverity(10)
    class CIG2: OutlookSeverity(11)
    class CIG3: OutlookSeverity(12)
    class FireWindRHElevated: OutlookSeverity(1)
    class FireWindRHCritical: OutlookSeverity(2)
    class FireWindRHExtreme: OutlookSeverity(3)
    class FireIsolatedDryT: OutlookSeverity(4)
    class FireScatteredDryT: OutlookSeverity(5)
    class Percentage(val value: Float): OutlookSeverity((value * 100).toInt())
    class Unknown: OutlookSeverity(-1)

    val isCIG = this is CIG1 || this is CIG2 || this is CIG3
    val cigLevel = when (this) {
        is CIG1 -> 1
        is CIG2 -> 2
        is CIG3 -> 3
        else -> null
    }
}