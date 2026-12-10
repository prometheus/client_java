# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-10T04:19:46Z
- **Commit:** [`872addb`](https://github.com/prometheus/client_java/commit/872addb827dc9b7059c9523e62bfed5d3d8bbd63)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** INTEL(R) XEON(R) PLATINUM 8573C, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 247.41M | ± 11804.00K | ops/s |
| prometheusLabelValuesInc | 122.44M | ± 525.33K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 92.59M | ± 127.25K | ops/s |
| prometheusLabelValuesIncSingleThread | 60.03M | ± 202.39K | ops/s |
| codahaleIncNoLabels | 26.67K | ± 254.05 | ops/s |
| prometheusNoLabelsInc | 25.94K | ± 74.90 | ops/s |
| prometheusInc | 25.34K | ± 547.64 | ops/s |
| openTelemetryBoundInc | 25.08K | ± 338.64 | ops/s |
| prometheusAdd | 24.91K | ± 228.78 | ops/s |
| openTelemetryBoundAdd | 23.11K | ± 177.08 | ops/s |
| openTelemetryIncNoLabels | 20.59K | ± 387.60 | ops/s |
| openTelemetryInc | 20.21K | ± 432.27 | ops/s |
| openTelemetryAdd | 17.53K | ± 67.46 | ops/s |
| simpleclientInc | 6.59K | ± 39.98 | ops/s |
| simpleclientNoLabelsInc | 6.27K | ± 226.14 | ops/s |
| simpleclientAdd | 6.24K | ± 162.42 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 6.52K | ± 41.37 | ops/s |
| simpleclient | 4.09K | ± 86.52 | ops/s |
| prometheusClassic | 3.59K | ± 587.14 | ops/s |
| openTelemetryClassic | 3.18K | ± 1.68K | ops/s |
| prometheusClassicSingleThread | 2.84K | ± 62.40 | ops/s |
| openTelemetryBoundClassic | 2.42K | ± 308.97 | ops/s |
| prometheusNative | 1.78K | ± 72.69 | ops/s |
| openTelemetryBoundExponential | 672.33 | ± 125.21 | ops/s |
| openTelemetryExponential | 525.03 | ± 34.27 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 18.76K | ± 66.38 | ops/s |
| openMetricsWriteToNull | 18.71K | ± 40.06 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 308.08K | ± 1.09K | ops/s |
| prometheusWriteToNull | 307.85K | ± 1.32K | ops/s |
| openMetricsWriteToNull | 284.78K | ± 1.19K | ops/s |
| openMetricsWriteToByteArray | 282.91K | ± 3.05K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.035 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.053 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.041 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.037 | — | — |
| CounterBenchmark.openTelemetryInc | 0.046 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.045 | — | — |
| CounterBenchmark.prometheusAdd | 0.149 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.146 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.143 | — | — |
| CounterBenchmark.simpleclientAdd | 0.151 | — | — |
| CounterBenchmark.simpleclientInc | 0.143 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.149 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.396 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.440 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.346 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.803 | — | — |
| HistogramBenchmark.prometheusClassic | 1.048 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 1.245 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.985 | — | — |
| HistogramBenchmark.prometheusNative | 253874.094 | — | — |
| HistogramBenchmark.simpleclient | 0.232 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.188 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.188 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.002 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18440.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18504.002 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      26665.582    ± 254.050  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      17530.269     ± 67.463  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      23106.435    ± 177.083  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      25075.669    ± 338.635  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      20205.939    ± 432.271  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      20586.127    ± 387.597  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      24913.242    ± 228.777  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  247405588.189 ± 11803997.260  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15   92590206.820 ± 127245.677  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      25339.273    ± 547.643  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  122444649.083 ± 525325.741  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   60034650.067 ± 202386.636  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      25939.838     ± 74.901  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6238.989    ± 162.423  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6586.395     ± 39.976  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6267.202    ± 226.138  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       2417.609    ± 308.969  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        672.334    ± 125.213  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       3175.669   ± 1681.843  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        525.034     ± 34.273  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       3589.773    ± 587.136  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15       6519.077     ± 41.370  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       2835.123     ± 62.403  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       1778.763     ± 72.693  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4090.737     ± 86.518  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      18711.563     ± 40.057  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      18762.617     ± 66.381  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     282908.511   ± 3045.689  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     284775.389   ± 1192.790  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     308083.117   ± 1092.995  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     307851.157   ± 1320.485  ops/s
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
