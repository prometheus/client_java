# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-30T04:13:18Z
- **Commit:** [`a31c2c5`](https://github.com/prometheus/client_java/commit/a31c2c5a15e8b3c4c8241a7e509dac6df0fd8a68)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** INTEL(R) XEON(R) PLATINUM 8573C, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 301.85M | ± 13611.37K | ops/s |
| prometheusLabelValuesInc | 146.45M | ± 671.75K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 110.23M | ± 283.81K | ops/s |
| prometheusLabelValuesIncSingleThread | 71.36M | ± 286.83K | ops/s |
| codahaleIncNoLabels | 31.69K | ± 112.26 | ops/s |
| prometheusInc | 31.37K | ± 999.80 | ops/s |
| prometheusNoLabelsInc | 31.28K | ± 692.70 | ops/s |
| openTelemetryBoundInc | 30.45K | ± 348.95 | ops/s |
| prometheusAdd | 30.10K | ± 238.10 | ops/s |
| openTelemetryBoundAdd | 27.72K | ± 122.08 | ops/s |
| openTelemetryIncNoLabels | 24.53K | ± 285.15 | ops/s |
| openTelemetryInc | 24.19K | ± 463.21 | ops/s |
| openTelemetryAdd | 19.95K | ± 111.98 | ops/s |
| simpleclientInc | 7.73K | ± 93.57 | ops/s |
| simpleclientAdd | 7.65K | ± 106.49 | ops/s |
| simpleclientNoLabelsInc | 7.61K | ± 50.60 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 7.69K | ± 35.31 | ops/s |
| simpleclient | 4.87K | ± 42.78 | ops/s |
| prometheusClassic | 3.75K | ± 1.29K | ops/s |
| prometheusClassicSingleThread | 3.39K | ± 78.34 | ops/s |
| openTelemetryClassic | 2.63K | ± 196.41 | ops/s |
| openTelemetryBoundClassic | 2.57K | ± 1.10K | ops/s |
| prometheusNative | 2.36K | ± 199.56 | ops/s |
| openTelemetryBoundExponential | 890.91 | ± 127.19 | ops/s |
| openTelemetryExponential | 624.30 | ± 19.38 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 22.10K | ± 74.20 | ops/s |
| openMetricsWriteToNull | 22.01K | ± 208.55 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 336.42K | ± 4.02K | ops/s |
| prometheusWriteToByteArray | 334.05K | ± 1.70K | ops/s |
| openMetricsWriteToNull | 309.30K | ± 1.67K | ops/s |
| openMetricsWriteToByteArray | 309.24K | ± 3.04K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.030 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.047 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.034 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.031 | — | — |
| CounterBenchmark.openTelemetryInc | 0.039 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.038 | — | — |
| CounterBenchmark.prometheusAdd | 0.123 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.118 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.119 | — | — |
| CounterBenchmark.simpleclientAdd | 0.123 | — | — |
| CounterBenchmark.simpleclientInc | 0.122 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.123 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.390 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.078 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.363 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.510 | — | — |
| HistogramBenchmark.prometheusClassic | 1.046 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 1.066 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.809 | — | — |
| HistogramBenchmark.prometheusNative | 335793.601 | — | — |
| HistogramBenchmark.simpleclient | 0.193 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.160 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.160 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.002 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.335 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.669 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      31690.873    ± 112.262  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      19947.105    ± 111.984  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      27717.125    ± 122.085  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      30445.735    ± 348.947  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      24190.272    ± 463.206  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      24532.272    ± 285.149  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      30096.839    ± 238.103  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  301850946.670 ± 13611369.865  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  110233522.362 ± 283812.795  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      31366.261    ± 999.801  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  146446855.072 ± 671749.558  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   71361451.749 ± 286828.757  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      31280.004    ± 692.701  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       7647.405    ± 106.494  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7732.023     ± 93.573  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7611.090     ± 50.597  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       2570.167   ± 1101.778  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        890.912    ± 127.191  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       2633.250    ± 196.410  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        624.302     ± 19.376  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       3754.244   ± 1285.578  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15       7687.265     ± 35.308  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       3394.122     ± 78.344  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2359.069    ± 199.558  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4871.101     ± 42.779  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      22014.741    ± 208.548  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      22102.664     ± 74.198  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     309240.932   ± 3043.902  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     309297.886   ± 1670.756  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     334052.903   ± 1695.557  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     336418.373   ± 4023.624  ops/s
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
