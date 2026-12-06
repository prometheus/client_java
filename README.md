# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-06T04:15:35Z
- **Commit:** [`692d41e`](https://github.com/prometheus/client_java/commit/692d41ec32dad3d7793e76870bc4206ea738c1f5)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 7763 64-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 552.90M | ± 11597.98K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 334.92M | ± 652.77K | ops/s |
| prometheusLabelValuesInc | 113.26M | ± 3043.53K | ops/s |
| prometheusLabelValuesIncSingleThread | 57.96M | ± 1493.47K | ops/s |
| prometheusInc | 64.52K | ± 1.65K | ops/s |
| prometheusNoLabelsInc | 55.91K | ± 1.08K | ops/s |
| prometheusAdd | 50.98K | ± 1.02K | ops/s |
| codahaleIncNoLabels | 44.90K | ± 8.59K | ops/s |
| openTelemetryBoundInc | 37.86K | ± 662.73 | ops/s |
| openTelemetryBoundAdd | 31.81K | ± 555.09 | ops/s |
| openTelemetryInc | 22.78K | ± 362.85 | ops/s |
| openTelemetryIncNoLabels | 22.54K | ± 1.25K | ops/s |
| openTelemetryAdd | 19.32K | ± 238.41 | ops/s |
| simpleclientInc | 6.60K | ± 95.27 | ops/s |
| simpleclientNoLabelsInc | 6.37K | ± 100.57 | ops/s |
| simpleclientAdd | 6.35K | ± 209.45 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 12.04K | ± 154.15 | ops/s |
| prometheusClassic | 6.54K | ± 1.32K | ops/s |
| openTelemetryClassic | 5.63K | ± 1.34K | ops/s |
| openTelemetryBoundClassic | 4.66K | ± 909.71 | ops/s |
| prometheusClassicSingleThread | 4.52K | ± 16.31 | ops/s |
| simpleclient | 4.43K | ± 91.13 | ops/s |
| prometheusNative | 2.93K | ± 382.59 | ops/s |
| openTelemetryBoundExponential | 1.05K | ± 92.21 | ops/s |
| openTelemetryExponential | 966.44 | ± 27.24 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 30.52K | ± 358.74 | ops/s |
| prometheusWriteToNull | 30.21K | ± 536.72 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 523.11K | ± 2.29K | ops/s |
| openMetricsWriteToNull | 510.01K | ± 14.32K | ops/s |
| prometheusWriteToByteArray | 509.95K | ± 5.66K | ops/s |
| openMetricsWriteToByteArray | 497.86K | ± 2.52K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.022 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.049 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.029 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.025 | — | — |
| CounterBenchmark.openTelemetryInc | 0.041 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.042 | — | — |
| CounterBenchmark.prometheusAdd | 0.072 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.057 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.066 | — | — |
| CounterBenchmark.simpleclientAdd | 0.148 | — | — |
| CounterBenchmark.simpleclientInc | 0.142 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.146 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.207 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.902 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.177 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.968 | — | — |
| HistogramBenchmark.prometheusClassic | 0.577 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.689 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.644 | — | — |
| HistogramBenchmark.prometheusNative | 335793.285 | — | — |
| HistogramBenchmark.simpleclient | 0.213 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.116 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.117 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18504.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18477.335 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      44904.117   ± 8592.850  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      19322.021    ± 238.415  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      31812.954    ± 555.088  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      37859.726    ± 662.726  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      22775.845    ± 362.854  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      22544.260   ± 1252.998  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      50975.435   ± 1016.238  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  552900305.046 ± 11597984.125  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  334923558.015 ± 652765.770  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      64523.750   ± 1650.465  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  113262628.342 ± 3043528.634  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   57961269.799 ± 1493467.101  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      55914.447   ± 1075.381  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6353.881    ± 209.451  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6596.255     ± 95.269  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6372.307    ± 100.567  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       4659.588    ± 909.712  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1047.681     ± 92.207  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       5629.733   ± 1338.901  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        966.442     ± 27.240  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       6537.495   ± 1323.916  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      12035.998    ± 154.147  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4522.422     ± 16.305  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2930.413    ± 382.586  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4426.523     ± 91.130  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      30520.958    ± 358.736  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      30207.036    ± 536.725  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     497856.025   ± 2515.138  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     510014.002  ± 14319.241  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     509945.854   ± 5659.400  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     523113.389   ± 2291.689  ops/s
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
