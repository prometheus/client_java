# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-16T04:12:11Z
- **Commit:** [`136aa32`](https://github.com/prometheus/client_java/commit/136aa329a959e4f1e757f32d185655254d44e877)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V74 80-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 685.23M | ± 7313.82K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 370.28M | ± 373.45K | ops/s |
| prometheusLabelValuesInc | 139.17M | ± 5531.92K | ops/s |
| prometheusLabelValuesIncSingleThread | 67.96M | ± 567.02K | ops/s |
| prometheusInc | 77.03K | ± 1.87K | ops/s |
| prometheusNoLabelsInc | 66.12K | ± 714.57 | ops/s |
| prometheusAdd | 62.88K | ± 1.01K | ops/s |
| codahaleIncNoLabels | 55.48K | ± 2.41K | ops/s |
| openTelemetryBoundInc | 44.61K | ± 138.51 | ops/s |
| openTelemetryBoundAdd | 38.37K | ± 89.17 | ops/s |
| openTelemetryInc | 27.60K | ± 183.15 | ops/s |
| openTelemetryIncNoLabels | 27.58K | ± 504.98 | ops/s |
| openTelemetryAdd | 24.34K | ± 451.34 | ops/s |
| simpleclientInc | 7.82K | ± 110.01 | ops/s |
| simpleclientNoLabelsInc | 7.53K | ± 32.95 | ops/s |
| simpleclientAdd | 7.27K | ± 239.86 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 17.09K | ± 242.42 | ops/s |
| prometheusClassic | 8.61K | ± 819.26 | ops/s |
| prometheusClassicSingleThread | 7.22K | ± 11.14 | ops/s |
| openTelemetryClassic | 6.74K | ± 935.65 | ops/s |
| simpleclient | 5.83K | ± 70.72 | ops/s |
| openTelemetryBoundClassic | 4.90K | ± 297.98 | ops/s |
| prometheusNative | 3.56K | ± 323.90 | ops/s |
| openTelemetryBoundExponential | 900.87 | ± 23.82 | ops/s |
| openTelemetryExponential | 840.85 | ± 41.52 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 40.61K | ± 492.13 | ops/s |
| openMetricsWriteToNull | 40.21K | ± 274.07 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 775.99K | ± 9.35K | ops/s |
| prometheusWriteToByteArray | 760.50K | ± 11.16K | ops/s |
| openMetricsWriteToNull | 720.65K | ± 13.25K | ops/s |
| openMetricsWriteToByteArray | 713.18K | ± 5.97K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.017 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.039 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.024 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.021 | — | — |
| CounterBenchmark.openTelemetryInc | 0.034 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.034 | — | — |
| CounterBenchmark.prometheusAdd | 0.059 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.048 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.056 | — | — |
| CounterBenchmark.simpleclientAdd | 0.130 | — | — |
| CounterBenchmark.simpleclientInc | 0.121 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.125 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.195 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.047 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.142 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.125 | — | — |
| HistogramBenchmark.prometheusClassic | 0.433 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.476 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.404 | — | — |
| HistogramBenchmark.prometheusNative | 335793.054 | — | — |
| HistogramBenchmark.simpleclient | 0.163 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.088 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.087 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18466.668 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.668 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      55481.542   ± 2406.907  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      24344.632    ± 451.341  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      38374.925     ± 89.168  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      44614.407    ± 138.505  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      27601.215    ± 183.146  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      27582.380    ± 504.983  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      62877.737   ± 1008.158  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  685233173.714 ± 7313818.828  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  370284360.899 ± 373448.288  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      77034.723   ± 1873.805  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  139172841.024 ± 5531915.851  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   67963212.901 ± 567020.412  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      66124.644    ± 714.568  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       7267.263    ± 239.860  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7822.515    ± 110.006  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7526.117     ± 32.953  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       4903.708    ± 297.979  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        900.870     ± 23.824  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       6741.071    ± 935.651  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        840.849     ± 41.524  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       8610.931    ± 819.264  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      17093.198    ± 242.421  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       7223.218     ± 11.138  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       3564.932    ± 323.904  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5832.870     ± 70.718  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      40206.046    ± 274.071  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      40613.779    ± 492.127  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     713176.164   ± 5967.567  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     720646.739  ± 13249.327  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     760503.755  ± 11159.815  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     775989.674   ± 9351.705  ops/s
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
