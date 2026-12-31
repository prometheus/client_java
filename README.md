# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-31T04:13:18Z
- **Commit:** [`1d2b279`](https://github.com/prometheus/client_java/commit/1d2b279ffff01c0b309d04fffa19cbe84794cb37)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** Intel(R) Xeon(R) 6973P-C, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 358.19M | ± 7934.67K | ops/s |
| prometheusLabelValuesInc | 170.17M | ± 3662.94K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 134.26M | ± 34.37K | ops/s |
| prometheusLabelValuesIncSingleThread | 62.97M | ± 814.54K | ops/s |
| codahaleIncNoLabels | 37.14K | ± 1.61K | ops/s |
| prometheusAdd | 36.33K | ± 835.83 | ops/s |
| prometheusNoLabelsInc | 36.27K | ± 1.29K | ops/s |
| openTelemetryBoundInc | 35.99K | ± 1.28K | ops/s |
| prometheusInc | 35.88K | ± 225.45 | ops/s |
| openTelemetryBoundAdd | 35.23K | ± 1.01K | ops/s |
| openTelemetryInc | 31.15K | ± 883.17 | ops/s |
| openTelemetryIncNoLabels | 31.03K | ± 783.26 | ops/s |
| openTelemetryAdd | 26.44K | ± 237.86 | ops/s |
| simpleclientInc | 9.07K | ± 216.80 | ops/s |
| simpleclientNoLabelsInc | 9.06K | ± 175.92 | ops/s |
| simpleclientAdd | 9.03K | ± 304.49 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 9.41K | ± 278.23 | ops/s |
| simpleclient | 6.03K | ± 148.03 | ops/s |
| prometheusClassicSingleThread | 4.53K | ± 123.66 | ops/s |
| prometheusClassic | 3.30K | ± 1.86K | ops/s |
| openTelemetryClassic | 2.95K | ± 365.35 | ops/s |
| prometheusNative | 2.17K | ± 451.51 | ops/s |
| openTelemetryBoundClassic | 1.88K | ± 671.34 | ops/s |
| openTelemetryBoundExponential | 576.60 | ± 52.54 | ops/s |
| openTelemetryExponential | 532.69 | ± 43.79 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 27.19K | ± 127.88 | ops/s |
| prometheusWriteToNull | 26.73K | ± 1.29K | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 370.25K | ± 11.52K | ops/s |
| prometheusWriteToNull | 367.72K | ± 13.03K | ops/s |
| openMetricsWriteToByteArray | 350.49K | ± 8.85K | ops/s |
| openMetricsWriteToNull | 346.59K | ± 9.84K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.025 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.036 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.027 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.026 | — | — |
| CounterBenchmark.openTelemetryInc | 0.030 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.030 | — | — |
| CounterBenchmark.prometheusAdd | 0.102 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.103 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.103 | — | — |
| CounterBenchmark.simpleclientAdd | 0.104 | — | — |
| CounterBenchmark.simpleclientInc | 0.104 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.104 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.552 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.654 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.329 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.781 | — | — |
| HistogramBenchmark.prometheusClassic | 1.362 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.861 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.625 | — | — |
| HistogramBenchmark.prometheusNative | 417713.791 | — | — |
| HistogramBenchmark.simpleclient | 0.158 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.130 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.132 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.002 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.335 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18448.002 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      37141.561   ± 1609.995  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      26444.975    ± 237.858  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      35229.136   ± 1009.287  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      35988.272   ± 1280.837  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      31148.647    ± 883.169  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      31028.772    ± 783.263  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      36325.620    ± 835.829  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  358188947.700 ± 7934668.323  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  134258541.601  ± 34369.874  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      35882.687    ± 225.446  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  170165209.929 ± 3662938.321  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   62973062.327 ± 814540.809  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      36269.095   ± 1293.700  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       9027.546    ± 304.486  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       9072.960    ± 216.801  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       9056.736    ± 175.920  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       1884.830    ± 671.335  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        576.599     ± 52.537  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       2949.782    ± 365.348  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        532.690     ± 43.788  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       3303.852   ± 1858.839  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15       9412.866    ± 278.230  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4534.324    ± 123.656  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2171.972    ± 451.513  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       6031.313    ± 148.031  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      27191.698    ± 127.881  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      26733.679   ± 1291.150  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     350491.192   ± 8847.484  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     346590.945   ± 9840.226  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     370251.400  ± 11516.255  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     367721.370  ± 13034.149  ops/s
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
