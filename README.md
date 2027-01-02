# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2027-01-02T04:12:07Z
- **Commit:** [`1d2b279`](https://github.com/prometheus/client_java/commit/1d2b279ffff01c0b309d04fffa19cbe84794cb37)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V74 80-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 688.58M | ± 23949.76K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 370.79M | ± 258.18K | ops/s |
| prometheusLabelValuesInc | 141.67M | ± 1600.00K | ops/s |
| prometheusLabelValuesIncSingleThread | 68.38M | ± 117.00K | ops/s |
| prometheusInc | 77.35K | ± 1.47K | ops/s |
| prometheusNoLabelsInc | 69.77K | ± 1.76K | ops/s |
| prometheusAdd | 61.71K | ± 564.95 | ops/s |
| codahaleIncNoLabels | 56.40K | ± 297.34 | ops/s |
| openTelemetryBoundInc | 45.06K | ± 455.40 | ops/s |
| openTelemetryBoundAdd | 38.59K | ± 653.16 | ops/s |
| openTelemetryInc | 27.34K | ± 280.88 | ops/s |
| openTelemetryIncNoLabels | 26.71K | ± 173.68 | ops/s |
| openTelemetryAdd | 23.52K | ± 49.37 | ops/s |
| simpleclientInc | 7.78K | ± 114.77 | ops/s |
| simpleclientNoLabelsInc | 7.57K | ± 29.79 | ops/s |
| simpleclientAdd | 7.41K | ± 433.24 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 17.35K | ± 82.75 | ops/s |
| prometheusClassicSingleThread | 7.36K | ± 44.44 | ops/s |
| prometheusClassic | 7.32K | ± 2.08K | ops/s |
| openTelemetryBoundClassic | 6.07K | ± 1.73K | ops/s |
| openTelemetryClassic | 6.01K | ± 1.16K | ops/s |
| simpleclient | 5.49K | ± 238.04 | ops/s |
| prometheusNative | 3.52K | ± 202.78 | ops/s |
| openTelemetryBoundExponential | 927.83 | ± 23.36 | ops/s |
| openTelemetryExponential | 849.70 | ± 45.22 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 40.67K | ± 186.19 | ops/s |
| openMetricsWriteToNull | 40.46K | ± 308.83 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 788.83K | ± 5.70K | ops/s |
| prometheusWriteToByteArray | 756.76K | ± 12.83K | ops/s |
| openMetricsWriteToNull | 725.86K | ± 7.03K | ops/s |
| openMetricsWriteToByteArray | 715.15K | ± 5.09K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.017 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.040 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.024 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.021 | — | — |
| CounterBenchmark.openTelemetryInc | 0.035 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.035 | — | — |
| CounterBenchmark.prometheusAdd | 0.060 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.048 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.053 | — | — |
| CounterBenchmark.simpleclientAdd | 0.127 | — | — |
| CounterBenchmark.simpleclientInc | 0.121 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.124 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.165 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.016 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.164 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.112 | — | — |
| HistogramBenchmark.prometheusClassic | 0.540 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.468 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.397 | — | — |
| HistogramBenchmark.prometheusNative | 417713.063 | — | — |
| HistogramBenchmark.simpleclient | 0.173 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.087 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.087 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18466.668 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18448.001 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      56404.260    ± 297.338  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      23517.640     ± 49.372  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      38588.466    ± 653.159  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      45058.104    ± 455.398  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      27337.073    ± 280.878  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      26705.229    ± 173.676  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      61709.361    ± 564.952  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  688577211.036 ± 23949757.922  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  370789223.113 ± 258175.383  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      77353.532   ± 1467.098  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  141669357.037 ± 1600002.608  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   68378582.814 ± 117000.912  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      69768.579   ± 1760.129  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       7407.446    ± 433.241  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7782.544    ± 114.773  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7565.995     ± 29.795  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       6068.355   ± 1727.169  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        927.827     ± 23.360  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       6010.218   ± 1157.365  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        849.701     ± 45.218  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       7320.222   ± 2081.274  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      17345.342     ± 82.755  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       7361.435     ± 44.445  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       3522.224    ± 202.784  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5485.269    ± 238.044  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      40462.386    ± 308.827  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      40666.771    ± 186.188  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     715146.702   ± 5094.955  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     725857.625   ± 7029.827  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     756763.480  ± 12825.872  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     788827.246   ± 5703.276  ops/s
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
