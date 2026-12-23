# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-23T04:13:20Z
- **Commit:** [`2e480b5`](https://github.com/prometheus/client_java/commit/2e480b51e6a13f543e858a10d84d89578782583e)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V74 80-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 684.39M | ± 26199.85K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 370.39M | ± 294.73K | ops/s |
| prometheusLabelValuesInc | 138.48M | ± 2330.84K | ops/s |
| prometheusLabelValuesIncSingleThread | 68.33M | ± 177.05K | ops/s |
| prometheusInc | 76.50K | ± 945.59 | ops/s |
| prometheusNoLabelsInc | 65.33K | ± 920.13 | ops/s |
| prometheusAdd | 62.03K | ± 339.67 | ops/s |
| codahaleIncNoLabels | 56.73K | ± 132.06 | ops/s |
| openTelemetryBoundInc | 44.92K | ± 339.58 | ops/s |
| openTelemetryBoundAdd | 38.64K | ± 637.10 | ops/s |
| openTelemetryInc | 27.43K | ± 164.21 | ops/s |
| openTelemetryIncNoLabels | 26.68K | ± 151.40 | ops/s |
| openTelemetryAdd | 22.90K | ± 1.08K | ops/s |
| simpleclientInc | 7.81K | ± 108.05 | ops/s |
| simpleclientAdd | 7.76K | ± 58.35 | ops/s |
| simpleclientNoLabelsInc | 7.64K | ± 195.32 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 17.53K | ± 65.39 | ops/s |
| prometheusClassic | 10.14K | ± 2.78K | ops/s |
| prometheusClassicSingleThread | 7.20K | ± 19.92 | ops/s |
| openTelemetryBoundClassic | 6.11K | ± 1.22K | ops/s |
| simpleclient | 5.83K | ± 126.00 | ops/s |
| openTelemetryClassic | 5.74K | ± 554.89 | ops/s |
| prometheusNative | 3.53K | ± 97.42 | ops/s |
| openTelemetryExponential | 915.30 | ± 59.04 | ops/s |
| openTelemetryBoundExponential | 898.15 | ± 44.53 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 41.01K | ± 203.61 | ops/s |
| openMetricsWriteToNull | 40.13K | ± 420.75 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 778.82K | ± 8.74K | ops/s |
| prometheusWriteToByteArray | 761.31K | ± 23.05K | ops/s |
| openMetricsWriteToNull | 719.74K | ± 10.29K | ops/s |
| openMetricsWriteToByteArray | 708.89K | ± 7.41K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.017 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.041 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.024 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.021 | — | — |
| CounterBenchmark.openTelemetryInc | 0.034 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.035 | — | — |
| CounterBenchmark.prometheusAdd | 0.060 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.048 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.057 | — | — |
| CounterBenchmark.simpleclientAdd | 0.121 | — | — |
| CounterBenchmark.simpleclientInc | 0.121 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.123 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.159 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.050 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.166 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.033 | — | — |
| HistogramBenchmark.prometheusClassic | 0.387 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.467 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.406 | — | — |
| HistogramBenchmark.prometheusNative | 417713.052 | — | — |
| HistogramBenchmark.simpleclient | 0.162 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.088 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.086 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18466.668 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18485.334 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      56732.583    ± 132.059  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      22903.700   ± 1078.962  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      38640.818    ± 637.100  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      44915.805    ± 339.577  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      27434.059    ± 164.207  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      26675.812    ± 151.399  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      62031.501    ± 339.669  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  684392831.375 ± 26199850.118  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  370385523.788 ± 294732.145  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      76501.352    ± 945.591  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  138475880.689 ± 2330836.956  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   68325993.558 ± 177050.747  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      65332.869    ± 920.126  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       7757.199     ± 58.348  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7810.254    ± 108.050  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7636.116    ± 195.319  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       6112.336   ± 1223.303  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        898.150     ± 44.530  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       5742.031    ± 554.889  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        915.302     ± 59.043  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15      10137.884   ± 2775.356  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      17528.993     ± 65.393  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       7198.456     ± 19.918  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       3526.818     ± 97.419  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5830.451    ± 126.000  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      40132.615    ± 420.752  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      41005.610    ± 203.611  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     708887.431   ± 7409.028  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     719736.157  ± 10287.843  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     761314.275  ± 23048.241  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     778816.570   ± 8736.552  ops/s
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
