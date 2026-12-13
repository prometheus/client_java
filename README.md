# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-13T04:18:30Z
- **Commit:** [`872addb`](https://github.com/prometheus/client_java/commit/872addb827dc9b7059c9523e62bfed5d3d8bbd63)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 7763 64-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 545.40M | ± 9588.29K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 334.81M | ± 280.20K | ops/s |
| prometheusLabelValuesInc | 116.11M | ± 1508.93K | ops/s |
| prometheusLabelValuesIncSingleThread | 58.51M | ± 151.74K | ops/s |
| prometheusInc | 65.04K | ± 1.42K | ops/s |
| prometheusNoLabelsInc | 55.28K | ± 1.01K | ops/s |
| prometheusAdd | 51.21K | ± 850.89 | ops/s |
| codahaleIncNoLabels | 47.49K | ± 1.44K | ops/s |
| openTelemetryBoundInc | 37.67K | ± 727.53 | ops/s |
| openTelemetryBoundAdd | 31.79K | ± 596.85 | ops/s |
| openTelemetryIncNoLabels | 23.28K | ± 1.19K | ops/s |
| openTelemetryInc | 23.11K | ± 453.68 | ops/s |
| openTelemetryAdd | 19.45K | ± 352.90 | ops/s |
| simpleclientInc | 6.62K | ± 119.34 | ops/s |
| simpleclientNoLabelsInc | 6.36K | ± 99.46 | ops/s |
| simpleclientAdd | 6.32K | ± 185.85 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 12.00K | ± 193.62 | ops/s |
| prometheusClassic | 6.02K | ± 1.69K | ops/s |
| openTelemetryClassic | 5.90K | ± 1.49K | ops/s |
| prometheusClassicSingleThread | 4.53K | ± 18.26 | ops/s |
| simpleclient | 4.48K | ± 92.22 | ops/s |
| openTelemetryBoundClassic | 3.50K | ± 654.38 | ops/s |
| prometheusNative | 2.76K | ± 216.41 | ops/s |
| openTelemetryBoundExponential | 1.02K | ± 104.53 | ops/s |
| openTelemetryExponential | 978.90 | ± 67.85 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 31.37K | ± 559.27 | ops/s |
| prometheusWriteToNull | 30.94K | ± 149.93 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 507.04K | ± 4.60K | ops/s |
| prometheusWriteToNull | 506.65K | ± 5.35K | ops/s |
| openMetricsWriteToNull | 495.22K | ± 8.58K | ops/s |
| openMetricsWriteToByteArray | 490.73K | ± 3.01K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.020 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.048 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.030 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.025 | — | — |
| CounterBenchmark.openTelemetryInc | 0.041 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.040 | — | — |
| CounterBenchmark.prometheusAdd | 0.072 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.057 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.067 | — | — |
| CounterBenchmark.simpleclientAdd | 0.148 | — | — |
| CounterBenchmark.simpleclientInc | 0.141 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.147 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.277 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.930 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.172 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.962 | — | — |
| HistogramBenchmark.prometheusClassic | 0.664 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.663 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.644 | — | — |
| HistogramBenchmark.prometheusNative | 417713.350 | — | — |
| HistogramBenchmark.simpleclient | 0.210 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.112 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.114 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.335 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18485.335 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      47492.828   ± 1442.762  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      19454.033    ± 352.904  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      31788.300    ± 596.853  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      37674.247    ± 727.533  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      23108.161    ± 453.680  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      23284.932   ± 1187.125  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      51206.760    ± 850.885  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  545404324.708 ± 9588290.176  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  334814209.447 ± 280204.568  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      65041.059   ± 1422.745  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  116112313.948 ± 1508931.232  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   58513429.951 ± 151744.955  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      55279.683   ± 1010.278  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6322.411    ± 185.847  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6616.356    ± 119.338  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6361.572     ± 99.459  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       3502.281    ± 654.384  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1019.236    ± 104.525  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       5900.495   ± 1486.700  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        978.896     ± 67.851  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       6015.891   ± 1689.641  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      11995.285    ± 193.618  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4527.479     ± 18.258  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2758.029    ± 216.415  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4475.622     ± 92.216  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      31369.042    ± 559.265  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      30941.537    ± 149.927  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     490725.715   ± 3011.081  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     495222.622   ± 8580.631  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     507035.260   ± 4598.731  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     506646.423   ± 5354.746  ops/s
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
