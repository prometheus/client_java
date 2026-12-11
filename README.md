# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-11T04:18:41Z
- **Commit:** [`872addb`](https://github.com/prometheus/client_java/commit/872addb827dc9b7059c9523e62bfed5d3d8bbd63)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** INTEL(R) XEON(R) PLATINUM 8573C, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 248.15M | ± 8871.58K | ops/s |
| prometheusLabelValuesInc | 122.13M | ± 845.26K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 92.14M | ± 107.71K | ops/s |
| prometheusLabelValuesIncSingleThread | 59.92M | ± 86.56K | ops/s |
| codahaleIncNoLabels | 26.57K | ± 158.03 | ops/s |
| prometheusInc | 26.13K | ± 799.00 | ops/s |
| prometheusNoLabelsInc | 25.63K | ± 384.62 | ops/s |
| openTelemetryBoundInc | 24.89K | ± 313.88 | ops/s |
| prometheusAdd | 24.87K | ± 126.78 | ops/s |
| openTelemetryBoundAdd | 23.18K | ± 101.70 | ops/s |
| openTelemetryIncNoLabels | 20.78K | ± 60.45 | ops/s |
| openTelemetryInc | 20.61K | ± 105.15 | ops/s |
| openTelemetryAdd | 17.24K | ± 204.36 | ops/s |
| simpleclientInc | 6.36K | ± 124.44 | ops/s |
| simpleclientNoLabelsInc | 6.34K | ± 28.53 | ops/s |
| simpleclientAdd | 6.19K | ± 258.25 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 6.50K | ± 12.03 | ops/s |
| simpleclient | 4.02K | ± 94.21 | ops/s |
| prometheusClassic | 3.84K | ± 1.10K | ops/s |
| openTelemetryClassic | 3.08K | ± 89.35 | ops/s |
| prometheusClassicSingleThread | 2.81K | ± 61.25 | ops/s |
| openTelemetryBoundClassic | 2.03K | ± 126.19 | ops/s |
| prometheusNative | 1.91K | ± 357.51 | ops/s |
| openTelemetryBoundExponential | 701.38 | ± 123.29 | ops/s |
| openTelemetryExponential | 581.24 | ± 25.82 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 18.64K | ± 23.29 | ops/s |
| openMetricsWriteToNull | 18.58K | ± 61.61 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 304.65K | ± 3.03K | ops/s |
| prometheusWriteToByteArray | 302.56K | ± 2.28K | ops/s |
| openMetricsWriteToNull | 280.12K | ± 1.08K | ops/s |
| openMetricsWriteToByteArray | 279.75K | ± 1.78K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.035 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.054 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.041 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.038 | — | — |
| CounterBenchmark.openTelemetryInc | 0.045 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.045 | — | — |
| CounterBenchmark.prometheusAdd | 0.149 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.142 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.144 | — | — |
| CounterBenchmark.simpleclientAdd | 0.152 | — | — |
| CounterBenchmark.simpleclientInc | 0.148 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.148 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.464 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.369 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.308 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.630 | — | — |
| HistogramBenchmark.prometheusClassic | 1.012 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 1.246 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.979 | — | — |
| HistogramBenchmark.prometheusNative | 417714.019 | — | — |
| HistogramBenchmark.simpleclient | 0.234 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.190 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.189 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.003 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.003 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18466.669 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18485.336 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      26566.773    ± 158.031  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      17243.700    ± 204.362  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      23183.697    ± 101.702  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      24891.546    ± 313.882  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      20608.619    ± 105.146  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      20775.150     ± 60.448  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      24869.581    ± 126.777  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  248154242.450 ± 8871580.918  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15   92141613.365 ± 107707.090  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      26132.213    ± 798.998  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  122130638.136 ± 845260.741  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   59922410.968  ± 86563.824  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      25627.379    ± 384.618  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6189.801    ± 258.252  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6356.866    ± 124.436  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6340.707     ± 28.529  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       2030.814    ± 126.186  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        701.380    ± 123.285  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       3082.200     ± 89.353  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        581.243     ± 25.817  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       3842.144   ± 1103.029  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15       6497.606     ± 12.028  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       2809.729     ± 61.252  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       1909.554    ± 357.506  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4015.732     ± 94.212  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      18578.093     ± 61.610  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      18636.113     ± 23.288  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     279749.310   ± 1779.995  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     280121.946   ± 1076.659  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     302560.160   ± 2284.543  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     304645.543   ± 3027.345  ops/s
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
