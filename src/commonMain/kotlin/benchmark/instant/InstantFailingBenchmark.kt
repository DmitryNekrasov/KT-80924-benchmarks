@file:Suppress("unused")

package benchmark.instant

import kotlinx.benchmark.Benchmark
import kotlinx.benchmark.Blackhole
import kotlinx.benchmark.Param
import kotlinx.benchmark.Scope
import kotlinx.benchmark.State
import kotlin.time.Instant

@State(Scope.Benchmark)
open class InstantFailingBenchmark {
    @Param(
        "empty",
        "not_a_date",
        "out_of_range_day",
        "too_long_year",
        "beyond_max",
        "bad_fraction",
        "missing_offset",
        "leap_second"
    )
    lateinit var caseId: String

    val input: String
        get() = when (caseId) {
            "empty" -> ""
            "not_a_date" -> "Ten o'clock today"
            "out_of_range_day" -> "2020-08-32T15:40:00Z"
            "too_long_year" -> "+10000000000000-08-01T15:40:00Z"
            "beyond_max" -> "+1000000001-12-31T23:59:59.000000000Z"
            "bad_fraction" -> "2020-08-30T18:43:00.1234567890Z"
            "missing_offset" -> "2020-08-30T18:43:00"
            "leap_second" -> "1970-01-01T23:59:60Z"

            else -> error("Unhandled case-id: $caseId")
        }

    @Benchmark
    fun parse(bh: Blackhole) {
        try {
            bh.consume(Instant.parse(input))
        } catch (_: IllegalArgumentException) {
        }
    }

    @Benchmark
    fun parseOrNull(bh: Blackhole) {
        bh.consume(Instant.parseOrNull(input))
    }
}
