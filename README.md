# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-28T04:14:42Z
- **Commit:** [`afb3852`](https://github.com/prometheus/client_java/commit/afb3852b8cc784fd25f6c20f43fc64c6745c4881)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V74 80-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 703.71M | ± 18803.39K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 370.43M | ± 477.43K | ops/s |
| prometheusLabelValuesInc | 139.21M | ± 1149.06K | ops/s |
| prometheusLabelValuesIncSingleThread | 67.97M | ± 288.63K | ops/s |
| prometheusInc | 78.21K | ± 795.31 | ops/s |
| prometheusNoLabelsInc | 69.66K | ± 1.76K | ops/s |
| prometheusAdd | 62.83K | ± 915.86 | ops/s |
| codahaleIncNoLabels | 57.33K | ± 919.38 | ops/s |
| openTelemetryBoundInc | 45.12K | ± 579.56 | ops/s |
| openTelemetryBoundAdd | 38.60K | ± 628.05 | ops/s |
| openTelemetryIncNoLabels | 27.04K | ± 588.62 | ops/s |
| openTelemetryInc | 26.96K | ± 192.19 | ops/s |
| openTelemetryAdd | 23.50K | ± 304.52 | ops/s |
| simpleclientInc | 7.90K | ± 35.82 | ops/s |
| simpleclientNoLabelsInc | 7.59K | ± 203.31 | ops/s |
| simpleclientAdd | 7.27K | ± 475.30 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 17.44K | ± 103.14 | ops/s |
| prometheusClassic | 9.59K | ± 1.98K | ops/s |
| openTelemetryClassic | 7.30K | ± 1.69K | ops/s |
| prometheusClassicSingleThread | 7.25K | ± 379.22 | ops/s |
| simpleclient | 5.69K | ± 168.09 | ops/s |
| openTelemetryBoundClassic | 4.64K | ± 146.30 | ops/s |
| prometheusNative | 3.79K | ± 75.21 | ops/s |
| openTelemetryBoundExponential | 989.65 | ± 33.15 | ops/s |
| openTelemetryExponential | 881.46 | ± 48.93 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 40.39K | ± 682.94 | ops/s |
| openMetricsWriteToNull | 40.24K | ± 349.72 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 770.80K | ± 15.87K | ops/s |
| prometheusWriteToByteArray | 756.14K | ± 5.06K | ops/s |
| openMetricsWriteToNull | 718.09K | ± 17.82K | ops/s |
| openMetricsWriteToByteArray | 705.03K | ± 6.19K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.016 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.040 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.024 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.021 | — | — |
| CounterBenchmark.openTelemetryInc | 0.035 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.035 | — | — |
| CounterBenchmark.prometheusAdd | 0.059 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.047 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.053 | — | — |
| CounterBenchmark.simpleclientAdd | 0.130 | — | — |
| CounterBenchmark.simpleclientInc | 0.119 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.124 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.205 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.953 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.136 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.074 | — | — |
| HistogramBenchmark.prometheusClassic | 0.398 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.469 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.404 | — | — |
| HistogramBenchmark.prometheusNative | 417712.981 | — | — |
| HistogramBenchmark.simpleclient | 0.167 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.088 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.087 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.334 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18485.334 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      57333.263    ± 919.382  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      23503.397    ± 304.519  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      38597.425    ± 628.050  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      45123.141    ± 579.555  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      26956.013    ± 192.191  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      27037.129    ± 588.617  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      62831.725    ± 915.864  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  703712526.653 ± 18803388.646  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  370427229.793 ± 477426.454  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      78205.510    ± 795.312  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  139214859.880 ± 1149063.133  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   67973833.311 ± 288631.141  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      69657.345   ± 1759.655  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       7268.398    ± 475.302  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7900.536     ± 35.825  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7593.755    ± 203.311  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       4640.651    ± 146.300  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        989.652     ± 33.150  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       7297.928   ± 1688.816  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        881.456     ± 48.932  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       9591.682   ± 1982.672  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      17442.718    ± 103.136  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       7249.707    ± 379.222  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       3787.739     ± 75.212  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5688.405    ± 168.092  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      40240.299    ± 349.718  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      40390.740    ± 682.938  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     705028.832   ± 6186.123  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     718089.460  ± 17817.042  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     756138.845   ± 5063.786  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     770797.659  ± 15873.179  ops/s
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
