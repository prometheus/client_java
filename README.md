# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-02T04:20:29Z
- **Commit:** [`cbbae53`](https://github.com/prometheus/client_java/commit/cbbae536abe55842d8f9323258af793ed56f8000)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** INTEL(R) XEON(R) PLATINUM 8573C, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 292.33M | ± 2158.61K | ops/s |
| prometheusLabelValuesInc | 144.82M | ± 3151.38K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 110.55M | ± 326.21K | ops/s |
| prometheusLabelValuesIncSingleThread | 71.52M | ± 288.91K | ops/s |
| codahaleIncNoLabels | 31.82K | ± 159.12 | ops/s |
| prometheusNoLabelsInc | 31.02K | ± 68.26 | ops/s |
| prometheusInc | 30.84K | ± 193.16 | ops/s |
| prometheusAdd | 30.14K | ± 83.02 | ops/s |
| openTelemetryBoundInc | 30.00K | ± 601.65 | ops/s |
| openTelemetryBoundAdd | 27.98K | ± 74.34 | ops/s |
| openTelemetryIncNoLabels | 24.60K | ± 280.21 | ops/s |
| openTelemetryInc | 24.28K | ± 943.76 | ops/s |
| openTelemetryAdd | 20.70K | ± 266.66 | ops/s |
| simpleclientInc | 7.83K | ± 45.13 | ops/s |
| simpleclientNoLabelsInc | 7.59K | ± 82.11 | ops/s |
| simpleclientAdd | 7.34K | ± 148.88 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 7.79K | ± 46.84 | ops/s |
| simpleclient | 5.07K | ± 47.64 | ops/s |
| prometheusClassic | 3.85K | ± 1.12K | ops/s |
| prometheusClassicSingleThread | 3.39K | ± 85.47 | ops/s |
| openTelemetryClassic | 3.38K | ± 85.75 | ops/s |
| openTelemetryBoundClassic | 2.80K | ± 865.93 | ops/s |
| prometheusNative | 2.06K | ± 274.09 | ops/s |
| openTelemetryBoundExponential | 932.49 | ± 76.73 | ops/s |
| openTelemetryExponential | 738.92 | ± 22.34 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 22.60K | ± 101.62 | ops/s |
| openMetricsWriteToNull | 22.55K | ± 118.11 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 370.80K | ± 4.18K | ops/s |
| prometheusWriteToNull | 364.74K | ± 7.54K | ops/s |
| openMetricsWriteToNull | 349.78K | ± 8.76K | ops/s |
| openMetricsWriteToByteArray | 344.85K | ± 4.01K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.030 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.045 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.033 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.031 | — | — |
| CounterBenchmark.openTelemetryInc | 0.039 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.038 | — | — |
| CounterBenchmark.prometheusAdd | 0.123 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.120 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.119 | — | — |
| CounterBenchmark.simpleclientAdd | 0.128 | — | — |
| CounterBenchmark.simpleclientInc | 0.120 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.124 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.357 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.014 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.282 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.275 | — | — |
| HistogramBenchmark.prometheusClassic | 1.002 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 1.054 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.821 | — | — |
| HistogramBenchmark.prometheusNative | 417713.848 | — | — |
| HistogramBenchmark.simpleclient | 0.186 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.156 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.156 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.002 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18504.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18496.002 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      31821.216    ± 159.122  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      20700.007    ± 266.664  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      27975.980     ± 74.337  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      30002.780    ± 601.651  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      24280.250    ± 943.756  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      24597.905    ± 280.207  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      30140.275     ± 83.020  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  292326326.915 ± 2158607.661  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  110549033.564 ± 326207.590  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      30837.130    ± 193.157  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  144818926.688 ± 3151384.164  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   71521457.980 ± 288913.232  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      31018.735     ± 68.264  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       7342.776    ± 148.882  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7833.290     ± 45.131  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7585.312     ± 82.108  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       2799.215    ± 865.935  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        932.492     ± 76.725  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       3376.251     ± 85.748  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        738.921     ± 22.338  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       3849.724   ± 1121.322  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15       7794.958     ± 46.843  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       3390.576     ± 85.470  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2055.737    ± 274.087  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5066.587     ± 47.638  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      22549.348    ± 118.109  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      22599.295    ± 101.618  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     344848.253   ± 4005.874  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     349782.470   ± 8755.736  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     370797.735   ± 4182.395  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     364736.661   ± 7536.345  ops/s
```

## Notes

- **Score** = the JMH primary metric; throughput is higher-is-better and latency is lower-is-better.
- **Error** = 99.9% confidence interval
- Scores for different benchmark methods are not ranked against one another; they may measure different workloads.

## Benchmark Descriptions

| Benchmark | Description |
|:----------|:------------|
| **CounterBenchmark** | Counter updates and label-value lookup (selected methods only) |
| **HistogramBenchmark** | Histogram observation performance (classic vs native/exponential) |
| **TextFormatUtilBenchmark** | Metric exposition format writing speed |
