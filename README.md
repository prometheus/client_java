# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-04T04:17:19Z
- **Commit:** [`692d41e`](https://github.com/prometheus/client_java/commit/692d41ec32dad3d7793e76870bc4206ea738c1f5)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 7763 64-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 552.25M | ± 10647.21K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 333.94M | ± 1732.45K | ops/s |
| prometheusLabelValuesInc | 114.56M | ± 1867.02K | ops/s |
| prometheusLabelValuesIncSingleThread | 58.40M | ± 275.02K | ops/s |
| prometheusInc | 65.61K | ± 1.16K | ops/s |
| prometheusNoLabelsInc | 55.89K | ± 1.14K | ops/s |
| prometheusAdd | 50.67K | ± 861.86 | ops/s |
| codahaleIncNoLabels | 48.48K | ± 2.14K | ops/s |
| openTelemetryBoundInc | 37.55K | ± 630.96 | ops/s |
| openTelemetryBoundAdd | 31.36K | ± 791.53 | ops/s |
| openTelemetryInc | 23.00K | ± 380.30 | ops/s |
| openTelemetryIncNoLabels | 21.79K | ± 349.49 | ops/s |
| openTelemetryAdd | 19.29K | ± 225.21 | ops/s |
| simpleclientInc | 6.61K | ± 94.25 | ops/s |
| simpleclientAdd | 6.45K | ± 90.24 | ops/s |
| simpleclientNoLabelsInc | 6.36K | ± 92.51 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 12.02K | ± 112.98 | ops/s |
| prometheusClassic | 6.71K | ± 185.17 | ops/s |
| openTelemetryClassic | 6.06K | ± 1.35K | ops/s |
| openTelemetryBoundClassic | 5.56K | ± 1.19K | ops/s |
| prometheusClassicSingleThread | 4.51K | ± 16.50 | ops/s |
| simpleclient | 4.43K | ± 82.26 | ops/s |
| prometheusNative | 2.79K | ± 185.12 | ops/s |
| openTelemetryBoundExponential | 1.04K | ± 94.73 | ops/s |
| openTelemetryExponential | 958.85 | ± 66.57 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 30.60K | ± 352.24 | ops/s |
| openMetricsWriteToNull | 29.65K | ± 1.10K | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 517.28K | ± 7.69K | ops/s |
| prometheusWriteToNull | 517.02K | ± 3.39K | ops/s |
| openMetricsWriteToNull | 506.53K | ± 3.59K | ops/s |
| openMetricsWriteToByteArray | 498.93K | ± 4.31K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.019 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.048 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.030 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.025 | — | — |
| CounterBenchmark.openTelemetryInc | 0.041 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.043 | — | — |
| CounterBenchmark.prometheusAdd | 0.073 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.056 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.066 | — | — |
| CounterBenchmark.simpleclientAdd | 0.145 | — | — |
| CounterBenchmark.simpleclientInc | 0.141 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.147 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.173 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.907 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.164 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.980 | — | — |
| HistogramBenchmark.prometheusClassic | 0.552 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.683 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.647 | — | — |
| HistogramBenchmark.prometheusNative | 417713.330 | — | — |
| HistogramBenchmark.simpleclient | 0.213 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.119 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.115 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18488.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18504.001 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      48478.592   ± 2135.370  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      19292.576    ± 225.208  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      31355.470    ± 791.529  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      37548.770    ± 630.958  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      22996.432    ± 380.296  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      21785.814    ± 349.491  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      50669.117    ± 861.861  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  552251331.206 ± 10647206.385  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  333943248.696 ± 1732451.362  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      65607.146   ± 1157.735  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  114562237.777 ± 1867016.863  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   58402617.876 ± 275024.764  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      55886.518   ± 1142.290  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6452.806     ± 90.242  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6612.893     ± 94.248  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6357.284     ± 92.514  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       5560.077   ± 1194.478  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1038.903     ± 94.730  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       6062.273   ± 1350.897  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        958.851     ± 66.565  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       6713.422    ± 185.174  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      12023.651    ± 112.980  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4511.835     ± 16.495  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2789.870    ± 185.122  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4425.080     ± 82.258  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      29645.133   ± 1104.084  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      30597.703    ± 352.243  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     498931.994   ± 4308.966  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     506532.951   ± 3585.835  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     517279.632   ± 7686.219  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     517018.196   ± 3392.041  ops/s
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
