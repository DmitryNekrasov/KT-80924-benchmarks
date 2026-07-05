@file:Suppress("unused")

package benchmark.instant

import kotlinx.benchmark.*
import kotlin.time.Instant

@State(Scope.Benchmark)
open class InstantSuccessfulBenchmark {
    @Param(
        "iso_basic",
        "iso_frac_2",
        "iso_frac_9",
        "iso_offset_hh",
        "iso_offset_hhmm",
        "iso_offset_hhmmss",
        "iso_big_year",
        "iso_lowercase",
        "iso_min",
        "iso_max"
    )
    lateinit var caseId: String

    val input: String
        get() = when (caseId) {
            "iso_basic" -> "2020-08-30T18:43:00Z"
            "iso_frac_2" -> "2020-08-30T18:43:00.50Z"
            "iso_frac_9" -> "2020-08-30T18:43:00.123456789Z"
            "iso_offset_hh" -> "2020-08-30T18:40:00+03"
            "iso_offset_hhmm" -> "2020-08-30T18:40:00+03:30"
            "iso_offset_hhmmss" -> "2020-08-30T18:40:00+03:30:20"
            "iso_big_year" -> "+12020-01-31T23:59:59Z"
            "iso_lowercase" -> "2020-08-30t18:43:00z"
            "iso_min" -> "-1000000000-01-01T00:00:00Z"
            "iso_max" -> "+1000000000-12-31T23:59:59.999999999Z"

            else -> error("Unhandled case-id: $caseId")
        }

    val instantWrapper = InstantWrapper(Instant.fromEpochSeconds(0L))

    @Benchmark
    fun parse(bh: Blackhole) {
        instantWrapper.instant = Instant.parse(input)
        bh.consume(instantWrapper)
    }
}
