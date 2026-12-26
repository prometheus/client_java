# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-26T04:12:42Z
- **Commit:** [`afb3852`](https://github.com/prometheus/client_java/commit/afb3852b8cc784fd25f6c20f43fc64c6745c4881)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 7763 64-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 558.83M | ± 11897.57K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 334.44M | ± 327.13K | ops/s |
| prometheusLabelValuesInc | 115.35M | ± 2075.63K | ops/s |
| prometheusLabelValuesIncSingleThread | 58.67M | ± 1133.64K | ops/s |
| prometheusInc | 65.14K | ± 2.04K | ops/s |
| prometheusNoLabelsInc | 58.73K | ± 1.22K | ops/s |
| prometheusAdd | 50.99K | ± 885.19 | ops/s |
| codahaleIncNoLabels | 46.41K | ± 1.11K | ops/s |
| openTelemetryBoundInc | 37.73K | ± 826.38 | ops/s |
| openTelemetryBoundAdd | 31.56K | ± 627.95 | ops/s |
| openTelemetryInc | 21.92K | ± 965.22 | ops/s |
| openTelemetryIncNoLabels | 21.49K | ± 401.42 | ops/s |
| openTelemetryAdd | 18.69K | ± 377.22 | ops/s |
| simpleclientInc | 6.42K | ± 111.23 | ops/s |
| simpleclientNoLabelsInc | 6.33K | ± 77.41 | ops/s |
| simpleclientAdd | 6.11K | ± 270.39 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 11.94K | ± 245.17 | ops/s |
| prometheusClassic | 6.47K | ± 584.03 | ops/s |
| openTelemetryClassic | 4.74K | ± 618.72 | ops/s |
| simpleclient | 4.47K | ± 94.27 | ops/s |
| prometheusClassicSingleThread | 4.47K | ± 68.90 | ops/s |
| openTelemetryBoundClassic | 3.97K | ± 63.52 | ops/s |
| prometheusNative | 2.91K | ± 65.91 | ops/s |
| openTelemetryBoundExponential | 960.46 | ± 77.72 | ops/s |
| openTelemetryExponential | 958.75 | ± 61.84 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 30.82K | ± 554.19 | ops/s |
| openMetricsWriteToNull | 30.22K | ± 760.65 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 506.48K | ± 8.77K | ops/s |
| prometheusWriteToByteArray | 499.45K | ± 4.75K | ops/s |
| openMetricsWriteToNull | 495.03K | ± 5.61K | ops/s |
| openMetricsWriteToByteArray | 481.17K | ± 5.27K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.020 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.050 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.030 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.025 | — | — |
| CounterBenchmark.openTelemetryInc | 0.043 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.044 | — | — |
| CounterBenchmark.prometheusAdd | 0.072 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.057 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.063 | — | — |
| CounterBenchmark.simpleclientAdd | 0.153 | — | — |
| CounterBenchmark.simpleclientInc | 0.146 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.148 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.235 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.984 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.201 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.983 | — | — |
| HistogramBenchmark.prometheusClassic | 0.575 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.686 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.653 | — | — |
| HistogramBenchmark.prometheusNative | 417713.281 | — | — |
| HistogramBenchmark.simpleclient | 0.211 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.117 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.114 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18496.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18448.001 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      46405.815   ± 1107.888  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      18688.427    ± 377.221  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      31559.823    ± 627.945  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      37734.465    ± 826.375  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      21922.721    ± 965.216  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      21490.145    ± 401.416  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      50987.513    ± 885.190  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  558831593.965 ± 11897573.379  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  334442889.775 ± 327129.998  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      65137.251   ± 2041.831  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  115349070.703 ± 2075628.229  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   58670437.717 ± 1133636.223  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      58726.896   ± 1221.104  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6111.932    ± 270.389  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6416.861    ± 111.227  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6333.522     ± 77.410  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       3974.305     ± 63.522  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        960.460     ± 77.716  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       4737.416    ± 618.718  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        958.748     ± 61.838  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       6467.040    ± 584.025  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      11942.584    ± 245.165  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4468.921     ± 68.903  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2908.713     ± 65.908  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4470.146     ± 94.265  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      30216.232    ± 760.646  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      30823.563    ± 554.191  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     481173.430   ± 5269.833  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     495028.194   ± 5610.982  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     499449.023   ± 4750.197  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     506480.665   ± 8774.544  ops/s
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
