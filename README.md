# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-05T04:14:26Z
- **Commit:** [`692d41e`](https://github.com/prometheus/client_java/commit/692d41ec32dad3d7793e76870bc4206ea738c1f5)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V74 80-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 684.14M | ± 28062.94K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 370.05M | ± 488.07K | ops/s |
| prometheusLabelValuesInc | 140.34M | ± 1179.69K | ops/s |
| prometheusLabelValuesIncSingleThread | 68.17M | ± 194.24K | ops/s |
| prometheusInc | 77.81K | ± 978.53 | ops/s |
| prometheusNoLabelsInc | 65.93K | ± 561.81 | ops/s |
| prometheusAdd | 62.37K | ± 653.82 | ops/s |
| codahaleIncNoLabels | 57.14K | ± 348.19 | ops/s |
| openTelemetryBoundInc | 44.69K | ± 351.10 | ops/s |
| openTelemetryBoundAdd | 38.71K | ± 546.06 | ops/s |
| openTelemetryInc | 27.38K | ± 512.95 | ops/s |
| openTelemetryIncNoLabels | 26.81K | ± 354.20 | ops/s |
| openTelemetryAdd | 23.47K | ± 1.56K | ops/s |
| simpleclientInc | 7.64K | ± 130.38 | ops/s |
| simpleclientNoLabelsInc | 7.58K | ± 19.01 | ops/s |
| simpleclientAdd | 7.45K | ± 251.01 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 17.58K | ± 30.14 | ops/s |
| prometheusClassic | 8.57K | ± 1.73K | ops/s |
| prometheusClassicSingleThread | 7.18K | ± 14.67 | ops/s |
| openTelemetryClassic | 6.26K | ± 485.05 | ops/s |
| simpleclient | 5.84K | ± 83.15 | ops/s |
| openTelemetryBoundClassic | 4.65K | ± 759.07 | ops/s |
| prometheusNative | 3.86K | ± 74.38 | ops/s |
| openTelemetryBoundExponential | 990.68 | ± 46.10 | ops/s |
| openTelemetryExponential | 896.95 | ± 36.02 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 40.53K | ± 390.01 | ops/s |
| openMetricsWriteToNull | 40.30K | ± 644.20 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 750.34K | ± 16.27K | ops/s |
| prometheusWriteToByteArray | 747.51K | ± 10.43K | ops/s |
| openMetricsWriteToByteArray | 710.83K | ± 7.09K | ops/s |
| openMetricsWriteToNull | 710.75K | ± 8.04K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.016 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.040 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.024 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.021 | — | — |
| CounterBenchmark.openTelemetryInc | 0.034 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.035 | — | — |
| CounterBenchmark.prometheusAdd | 0.059 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.047 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.056 | — | — |
| CounterBenchmark.simpleclientAdd | 0.126 | — | — |
| CounterBenchmark.simpleclientInc | 0.123 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.124 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.206 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.953 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.151 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.053 | — | — |
| HistogramBenchmark.prometheusClassic | 0.445 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.460 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.407 | — | — |
| HistogramBenchmark.prometheusNative | 335792.968 | — | — |
| HistogramBenchmark.simpleclient | 0.161 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.087 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.087 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18496.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18504.001 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      57138.091    ± 348.191  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      23473.889   ± 1558.183  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      38706.102    ± 546.062  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      44688.408    ± 351.105  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      27377.243    ± 512.947  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      26808.878    ± 354.200  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      62371.904    ± 653.823  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  684140075.714 ± 28062944.902  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  370050070.494 ± 488066.587  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      77812.397    ± 978.530  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  140343722.885 ± 1179687.336  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   68170394.748 ± 194238.415  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      65925.143    ± 561.815  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       7451.136    ± 251.007  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7641.950    ± 130.380  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7584.489     ± 19.009  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       4654.929    ± 759.069  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        990.685     ± 46.100  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       6257.560    ± 485.047  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        896.945     ± 36.019  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       8570.722   ± 1728.444  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      17576.525     ± 30.141  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       7176.375     ± 14.673  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       3856.027     ± 74.377  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5840.534     ± 83.147  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      40296.414    ± 644.202  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      40532.573    ± 390.013  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     710831.924   ± 7087.058  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     710749.918   ± 8039.225  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     747506.963  ± 10427.948  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     750337.829  ± 16269.404  ops/s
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
