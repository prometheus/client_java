# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-14T04:19:17Z
- **Commit:** [`872addb`](https://github.com/prometheus/client_java/commit/872addb827dc9b7059c9523e62bfed5d3d8bbd63)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 7763 64-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 559.87M | ± 9176.30K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 334.96M | ± 416.32K | ops/s |
| prometheusLabelValuesInc | 114.39M | ± 3122.06K | ops/s |
| prometheusLabelValuesIncSingleThread | 58.23M | ± 1139.53K | ops/s |
| prometheusInc | 64.96K | ± 1.37K | ops/s |
| prometheusNoLabelsInc | 56.33K | ± 814.42 | ops/s |
| prometheusAdd | 50.72K | ± 1.28K | ops/s |
| codahaleIncNoLabels | 48.32K | ± 1.47K | ops/s |
| openTelemetryBoundInc | 37.71K | ± 745.48 | ops/s |
| openTelemetryBoundAdd | 31.23K | ± 916.42 | ops/s |
| openTelemetryIncNoLabels | 23.33K | ± 1.33K | ops/s |
| openTelemetryInc | 22.95K | ± 311.23 | ops/s |
| openTelemetryAdd | 19.35K | ± 350.93 | ops/s |
| simpleclientAdd | 6.48K | ± 100.65 | ops/s |
| simpleclientInc | 6.46K | ± 213.33 | ops/s |
| simpleclientNoLabelsInc | 6.39K | ± 198.54 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 11.95K | ± 191.31 | ops/s |
| prometheusClassic | 6.12K | ± 1.55K | ops/s |
| openTelemetryClassic | 5.33K | ± 781.52 | ops/s |
| prometheusClassicSingleThread | 4.53K | ± 22.77 | ops/s |
| simpleclient | 4.45K | ± 65.09 | ops/s |
| openTelemetryBoundClassic | 3.35K | ± 793.70 | ops/s |
| prometheusNative | 2.89K | ± 309.75 | ops/s |
| openTelemetryBoundExponential | 1.10K | ± 22.32 | ops/s |
| openTelemetryExponential | 986.00 | ± 16.00 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 31.04K | ± 1.05K | ops/s |
| prometheusWriteToNull | 30.40K | ± 1.16K | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 513.77K | ± 1.63K | ops/s |
| prometheusWriteToNull | 511.96K | ± 3.57K | ops/s |
| openMetricsWriteToNull | 501.32K | ± 5.47K | ops/s |
| openMetricsWriteToByteArray | 497.39K | ± 9.94K | ops/s |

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
| CounterBenchmark.openTelemetryIncNoLabels | 0.040 | — | — |
| CounterBenchmark.prometheusAdd | 0.073 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.057 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.066 | — | — |
| CounterBenchmark.simpleclientAdd | 0.144 | — | — |
| CounterBenchmark.simpleclientInc | 0.145 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.147 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.296 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.854 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.181 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.952 | — | — |
| HistogramBenchmark.prometheusClassic | 0.636 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.688 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.645 | — | — |
| HistogramBenchmark.prometheusNative | 417713.295 | — | — |
| HistogramBenchmark.simpleclient | 0.211 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.114 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.116 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18488.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18504.001 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      48320.392   ± 1470.296  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      19347.568    ± 350.931  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      31225.230    ± 916.421  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      37714.574    ± 745.479  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      22949.191    ± 311.226  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      23329.619   ± 1330.480  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      50716.715   ± 1281.460  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  559867528.853 ± 9176299.229  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  334961452.969 ± 416319.962  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      64956.162   ± 1365.570  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  114394112.062 ± 3122062.925  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   58227642.449 ± 1139526.753  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      56329.388    ± 814.415  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6482.879    ± 100.652  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6455.457    ± 213.330  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6387.732    ± 198.536  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       3354.275    ± 793.697  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1101.223     ± 22.323  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       5326.778    ± 781.519  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        985.998     ± 15.996  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       6116.642   ± 1549.674  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      11954.023    ± 191.310  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4525.019     ± 22.774  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2886.197    ± 309.751  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4453.427     ± 65.089  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      31040.614   ± 1050.194  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      30400.855   ± 1156.921  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     497386.626   ± 9938.398  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     501320.326   ± 5469.081  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     513771.458   ± 1633.321  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     511956.459   ± 3573.385  ops/s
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
