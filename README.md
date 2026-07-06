# KT-80924 benchmarks

kotlinx-benchmark suite for `kotlin.time.Instant.parse` / `parseOrNull` (mirrors [KT-72111-benchmarks](https://github.com/DmitryNekrasov/KT-72111-benchmarks)). `InstantSuccessfulBenchmark` measures `parse` on valid inputs; `InstantFailingBenchmark` measures `parse` (in try/catch) and `parseOrNull` on invalid inputs.

## Prerequisites

The suite consumes a locally published Kotlin build from mavenLocal. From kotlin.git (the baseline sha f31a1ec21b64 is the parent of the optimization commit; both builds come from the same base):

```
git checkout f31a1ec21b64      # baseline; or the optimization commit for the new build
./gradlew install -PdeployVersion=2.4.255-kt80924base -Pbuild.number=2.4.255-kt80924base
```

For native benchmarks (`macosArm64Benchmark` etc.) publish with `-PdefaultSnapshotVersion=<version>` and `-Pkotlin.native.enabled=true` instead, so the Kotlin/Native distribution (which bundles the stdlib klib) is built and published under the same version and baked into KGP; without it KGP pins a prebuilt dev dist whose stdlib does not contain the change. Building the K/N dist requires a full Xcode installation, not just the Command Line Tools.

## Running

```
./gradlew -PkotlinVersion=2.4.255-kt80924base jvmBenchmark   # or jsBenchmark, wasmJsBenchmark, macosX64Benchmark, ...
./gradlew jvmBenchmark                                       # default version: 2.4.255-kt80924opt
```

Results land in `build/reports/benchmarks/main/<timestamp>/`.

Notes:

- kotlinx-benchmark 0.4.13 cannot run the `wasmJs` target on Kotlin 2.4: its runtime reads files through a top-level `require`, which Kotlin/Wasm now rejects at run time. 0.4.17 fixes this; the repo pins 0.4.17. The JVM/JS numbers in the design notes (stdlib-design/KT-80924-instant-parse-opt) were measured with 0.4.13, wasmJs with 0.4.17; the JMH version is pinned separately and did not change.
- The GitHub Actions workflow is inherited from KT-72111-benchmarks and is disabled: hosted runners cannot resolve mavenLocal-only Kotlin versions.
