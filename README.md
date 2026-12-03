# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-03T04:21:40Z
- **Commit:** [`cbbae53`](https://github.com/prometheus/client_java/commit/cbbae536abe55842d8f9323258af793ed56f8000)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V45 96-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 680.26M | ± 13944.38K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 212.86M | ± 2183.06K | ops/s |
| prometheusLabelValuesInc | 194.86M | ± 3002.56K | ops/s |
| prometheusLabelValuesIncSingleThread | 94.18M | ± 1673.31K | ops/s |
| prometheusInc | 66.08K | ± 1.52K | ops/s |
| prometheusNoLabelsInc | 64.51K | ± 1.15K | ops/s |
| codahaleIncNoLabels | 61.00K | ± 2.87K | ops/s |
| prometheusAdd | 53.68K | ± 635.86 | ops/s |
| openTelemetryBoundInc | 50.39K | ± 1.45K | ops/s |
| openTelemetryBoundAdd | 45.76K | ± 534.62 | ops/s |
| openTelemetryIncNoLabels | 34.73K | ± 388.21 | ops/s |
| openTelemetryInc | 33.27K | ± 474.40 | ops/s |
| openTelemetryAdd | 28.39K | ± 1.75K | ops/s |
| simpleclientInc | 10.66K | ± 156.41 | ops/s |
| simpleclientNoLabelsInc | 10.38K | ± 156.29 | ops/s |
| simpleclientAdd | 10.21K | ± 490.48 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 14.74K | ± 235.28 | ops/s |
| prometheusClassic | 8.45K | ± 2.24K | ops/s |
| openTelemetryClassic | 7.73K | ± 1.23K | ops/s |
| simpleclient | 6.73K | ± 100.72 | ops/s |
| openTelemetryBoundClassic | 5.73K | ± 2.23K | ops/s |
| prometheusNative | 4.81K | ± 119.43 | ops/s |
| prometheusClassicSingleThread | 4.28K | ± 103.38 | ops/s |
| openTelemetryBoundExponential | 1.04K | ± 27.05 | ops/s |
| openTelemetryExponential | 1.01K | ± 31.07 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 34.07K | ± 517.09 | ops/s |
| openMetricsWriteToNull | 33.52K | ± 447.92 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 796.85K | ± 63.70K | ops/s |
| prometheusWriteToNull | 782.71K | ± 14.90K | ops/s |
| openMetricsWriteToByteArray | 761.34K | ± 21.77K | ops/s |
| openMetricsWriteToNull | 725.24K | ± 44.56K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.016 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.033 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.021 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.019 | — | — |
| CounterBenchmark.openTelemetryInc | 0.028 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.027 | — | — |
| CounterBenchmark.prometheusAdd | 0.069 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.056 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.057 | — | — |
| CounterBenchmark.simpleclientAdd | 0.093 | — | — |
| CounterBenchmark.simpleclientInc | 0.089 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.091 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.186 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.907 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.126 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.942 | — | — |
| HistogramBenchmark.prometheusClassic | 0.470 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.547 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.650 | — | — |
| HistogramBenchmark.prometheusNative | 417712.805 | — | — |
| HistogramBenchmark.simpleclient | 0.143 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.105 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.103 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18466.668 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18485.334 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      61000.569   ± 2869.654  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      28386.673   ± 1747.840  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      45764.462    ± 534.619  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      50386.485   ± 1445.716  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      33270.462    ± 474.403  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      34725.924    ± 388.212  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      53681.565    ± 635.862  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  680259744.812 ± 13944375.213  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  212860072.742 ± 2183064.510  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      66081.078   ± 1516.774  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  194859926.084 ± 3002557.953  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   94178224.162 ± 1673308.745  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      64509.538   ± 1148.202  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15      10214.319    ± 490.481  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15      10659.150    ± 156.406  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15      10375.438    ± 156.287  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       5733.123   ± 2229.654  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1044.476     ± 27.046  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       7728.122   ± 1233.553  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15       1009.685     ± 31.066  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       8453.542   ± 2238.377  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      14741.964    ± 235.277  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4278.251    ± 103.383  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       4805.759    ± 119.432  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       6727.009    ± 100.723  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      33519.471    ± 447.915  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      34073.959    ± 517.091  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     761343.951  ± 21774.048  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     725244.861  ± 44558.494  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     796845.249  ± 63704.054  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     782707.819  ± 14901.296  ops/s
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
