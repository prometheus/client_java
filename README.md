# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-12T04:16:57Z
- **Commit:** [`872addb`](https://github.com/prometheus/client_java/commit/872addb827dc9b7059c9523e62bfed5d3d8bbd63)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V45 96-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 709.67M | ± 31868.09K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 209.68M | ± 5386.71K | ops/s |
| prometheusLabelValuesInc | 198.89M | ± 2871.16K | ops/s |
| prometheusLabelValuesIncSingleThread | 95.23M | ± 1284.36K | ops/s |
| prometheusInc | 64.75K | ± 2.46K | ops/s |
| prometheusNoLabelsInc | 64.73K | ± 1.03K | ops/s |
| codahaleIncNoLabels | 59.72K | ± 871.55 | ops/s |
| prometheusAdd | 58.04K | ± 2.21K | ops/s |
| openTelemetryBoundInc | 52.84K | ± 479.20 | ops/s |
| openTelemetryBoundAdd | 48.11K | ± 768.61 | ops/s |
| openTelemetryIncNoLabels | 35.70K | ± 593.51 | ops/s |
| openTelemetryInc | 33.13K | ± 2.32K | ops/s |
| openTelemetryAdd | 29.16K | ± 2.09K | ops/s |
| simpleclientNoLabelsInc | 10.64K | ± 271.52 | ops/s |
| simpleclientInc | 10.47K | ± 360.87 | ops/s |
| simpleclientAdd | 9.77K | ± 335.05 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 14.80K | ± 123.38 | ops/s |
| prometheusClassic | 9.42K | ± 1.26K | ops/s |
| openTelemetryClassic | 7.58K | ± 1.32K | ops/s |
| simpleclient | 6.60K | ± 71.23 | ops/s |
| openTelemetryBoundClassic | 5.78K | ± 2.17K | ops/s |
| prometheusClassicSingleThread | 4.28K | ± 73.55 | ops/s |
| prometheusNative | 3.99K | ± 316.84 | ops/s |
| openTelemetryBoundExponential | 1.10K | ± 23.87 | ops/s |
| openTelemetryExponential | 998.45 | ± 72.64 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 34.45K | ± 899.98 | ops/s |
| openMetricsWriteToNull | 34.26K | ± 445.16 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 820.33K | ± 36.10K | ops/s |
| prometheusWriteToNull | 817.72K | ± 52.59K | ops/s |
| openMetricsWriteToByteArray | 710.31K | ± 24.38K | ops/s |
| openMetricsWriteToNull | 709.35K | ± 57.17K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.016 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.033 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.020 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.018 | — | — |
| CounterBenchmark.openTelemetryInc | 0.029 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.026 | — | — |
| CounterBenchmark.prometheusAdd | 0.064 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.057 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.057 | — | — |
| CounterBenchmark.simpleclientAdd | 0.097 | — | — |
| CounterBenchmark.simpleclientInc | 0.090 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.089 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.183 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.857 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.131 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.956 | — | — |
| HistogramBenchmark.prometheusClassic | 0.398 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.542 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.647 | — | — |
| HistogramBenchmark.prometheusNative | 417712.947 | — | — |
| HistogramBenchmark.simpleclient | 0.143 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.103 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.102 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.334 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18504.001 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      59723.820    ± 871.555  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      29155.320   ± 2089.343  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      48106.355    ± 768.611  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      52842.636    ± 479.201  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      33128.544   ± 2320.088  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      35698.049    ± 593.514  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      58039.605   ± 2208.947  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  709665020.835 ± 31868090.380  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  209682027.894 ± 5386707.031  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      64747.963   ± 2457.611  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  198889892.840 ± 2871155.554  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   95226211.990 ± 1284358.181  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      64729.754   ± 1029.550  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       9767.492    ± 335.054  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15      10471.855    ± 360.872  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15      10640.788    ± 271.523  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       5783.452   ± 2172.893  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1100.750     ± 23.870  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       7579.669   ± 1323.306  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        998.450     ± 72.638  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       9424.790   ± 1263.926  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      14800.138    ± 123.384  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4276.915     ± 73.555  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       3985.492    ± 316.838  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       6595.953     ± 71.233  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      34258.420    ± 445.164  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      34446.198    ± 899.977  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     710309.781  ± 24384.535  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     709348.944  ± 57173.325  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     820333.590  ± 36097.458  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     817716.626  ± 52591.277  ops/s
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
