# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-15T04:17:57Z
- **Commit:** [`6a49532`](https://github.com/prometheus/client_java/commit/6a4953209519dbfd8e8878cdb88671116e23f096)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** INTEL(R) XEON(R) PLATINUM 8573C, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 298.33M | ± 11769.06K | ops/s |
| prometheusLabelValuesInc | 140.55M | ± 2196.02K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 104.52M | ± 735.84K | ops/s |
| prometheusLabelValuesIncSingleThread | 68.70M | ± 1291.59K | ops/s |
| codahaleIncNoLabels | 31.38K | ± 451.98 | ops/s |
| openTelemetryBoundInc | 29.77K | ± 466.77 | ops/s |
| prometheusAdd | 29.75K | ± 297.79 | ops/s |
| prometheusNoLabelsInc | 28.81K | ± 139.28 | ops/s |
| prometheusInc | 28.80K | ± 511.99 | ops/s |
| openTelemetryBoundAdd | 27.82K | ± 133.89 | ops/s |
| openTelemetryIncNoLabels | 24.63K | ± 540.41 | ops/s |
| openTelemetryInc | 24.51K | ± 312.57 | ops/s |
| openTelemetryAdd | 20.89K | ± 173.05 | ops/s |
| simpleclientInc | 7.20K | ± 95.33 | ops/s |
| simpleclientNoLabelsInc | 7.09K | ± 95.02 | ops/s |
| simpleclientAdd | 6.88K | ± 77.87 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 7.36K | ± 57.84 | ops/s |
| simpleclient | 4.55K | ± 46.89 | ops/s |
| prometheusClassic | 3.22K | ± 809.71 | ops/s |
| prometheusClassicSingleThread | 3.21K | ± 76.92 | ops/s |
| openTelemetryClassic | 3.05K | ± 484.11 | ops/s |
| openTelemetryBoundClassic | 2.28K | ± 197.44 | ops/s |
| prometheusNative | 2.09K | ± 335.32 | ops/s |
| openTelemetryBoundExponential | 786.94 | ± 37.48 | ops/s |
| openTelemetryExponential | 563.82 | ± 60.05 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 20.71K | ± 198.36 | ops/s |
| prometheusWriteToNull | 20.69K | ± 126.04 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 331.35K | ± 3.01K | ops/s |
| prometheusWriteToByteArray | 324.68K | ± 2.00K | ops/s |
| openMetricsWriteToNull | 302.61K | ± 1.72K | ops/s |
| openMetricsWriteToByteArray | 302.38K | ± 1.56K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.030 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.045 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.034 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.031 | — | — |
| CounterBenchmark.openTelemetryInc | 0.038 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.038 | — | — |
| CounterBenchmark.prometheusAdd | 0.125 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.129 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.129 | — | — |
| CounterBenchmark.simpleclientAdd | 0.136 | — | — |
| CounterBenchmark.simpleclientInc | 0.130 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.133 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.418 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.198 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.322 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.684 | — | — |
| HistogramBenchmark.prometheusClassic | 1.217 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 1.106 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.854 | — | — |
| HistogramBenchmark.prometheusNative | 335793.822 | — | — |
| HistogramBenchmark.simpleclient | 0.208 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.170 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.170 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.002 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18466.669 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.669 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      31383.806    ± 451.979  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      20886.001    ± 173.051  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      27818.037    ± 133.889  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      29773.505    ± 466.770  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      24514.108    ± 312.566  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      24627.838    ± 540.412  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      29749.099    ± 297.785  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  298332190.349 ± 11769055.573  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  104524794.010 ± 735835.000  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      28799.024    ± 511.986  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  140553653.697 ± 2196021.802  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   68698232.601 ± 1291593.936  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      28814.878    ± 139.281  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6882.984     ± 77.874  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7199.871     ± 95.325  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7087.594     ± 95.022  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       2281.987    ± 197.444  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        786.944     ± 37.484  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       3054.651    ± 484.107  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        563.823     ± 60.052  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       3224.539    ± 809.713  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15       7359.398     ± 57.840  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       3206.779     ± 76.916  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2093.774    ± 335.318  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4548.926     ± 46.889  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      20707.606    ± 198.356  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      20686.172    ± 126.036  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     302380.529   ± 1557.090  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     302612.600   ± 1724.905  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     324682.253   ± 2000.575  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     331353.384   ± 3014.462  ops/s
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
