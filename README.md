# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-25T04:13:50Z
- **Commit:** [`afb3852`](https://github.com/prometheus/client_java/commit/afb3852b8cc784fd25f6c20f43fc64c6745c4881)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** INTEL(R) XEON(R) PLATINUM 8573C, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 253.89M | ± 4937.39K | ops/s |
| prometheusLabelValuesInc | 127.00M | ± 514.67K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 95.34M | ± 108.77K | ops/s |
| prometheusLabelValuesIncSingleThread | 62.05M | ± 182.80K | ops/s |
| codahaleIncNoLabels | 27.40K | ± 202.26 | ops/s |
| prometheusNoLabelsInc | 26.57K | ± 102.32 | ops/s |
| prometheusInc | 26.56K | ± 59.73 | ops/s |
| openTelemetryBoundInc | 26.28K | ± 153.60 | ops/s |
| prometheusAdd | 25.90K | ± 109.69 | ops/s |
| openTelemetryBoundAdd | 23.95K | ± 538.41 | ops/s |
| openTelemetryIncNoLabels | 21.20K | ± 65.48 | ops/s |
| openTelemetryInc | 20.70K | ± 135.75 | ops/s |
| openTelemetryAdd | 17.31K | ± 114.63 | ops/s |
| simpleclientInc | 6.70K | ± 77.56 | ops/s |
| simpleclientNoLabelsInc | 6.53K | ± 63.77 | ops/s |
| simpleclientAdd | 6.45K | ± 197.84 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 6.64K | ± 17.47 | ops/s |
| simpleclient | 4.28K | ± 37.41 | ops/s |
| openTelemetryClassic | 3.68K | ± 1.87K | ops/s |
| prometheusClassic | 3.53K | ± 876.50 | ops/s |
| openTelemetryBoundClassic | 2.97K | ± 763.63 | ops/s |
| prometheusClassicSingleThread | 2.93K | ± 64.20 | ops/s |
| prometheusNative | 1.99K | ± 198.39 | ops/s |
| openTelemetryBoundExponential | 777.34 | ± 49.44 | ops/s |
| openTelemetryExponential | 551.39 | ± 42.33 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 19.33K | ± 23.02 | ops/s |
| openMetricsWriteToNull | 19.27K | ± 88.36 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 326.91K | ± 2.82K | ops/s |
| prometheusWriteToByteArray | 324.11K | ± 1.73K | ops/s |
| openMetricsWriteToNull | 302.00K | ± 2.26K | ops/s |
| openMetricsWriteToByteArray | 300.98K | ± 1.33K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.034 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.054 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.039 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.036 | — | — |
| CounterBenchmark.openTelemetryInc | 0.045 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.044 | — | — |
| CounterBenchmark.prometheusAdd | 0.143 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.139 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.139 | — | — |
| CounterBenchmark.simpleclientAdd | 0.145 | — | — |
| CounterBenchmark.simpleclientInc | 0.140 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.144 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.341 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.217 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.296 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.720 | — | — |
| HistogramBenchmark.prometheusClassic | 1.089 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 1.223 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.959 | — | — |
| HistogramBenchmark.prometheusNative | 335793.896 | — | — |
| HistogramBenchmark.simpleclient | 0.221 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.183 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.182 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.002 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18496.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.669 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      27396.674    ± 202.262  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      17314.127    ± 114.626  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      23948.732    ± 538.408  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      26278.843    ± 153.603  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      20699.514    ± 135.748  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      21195.660     ± 65.479  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      25898.992    ± 109.685  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  253887745.730 ± 4937390.239  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15   95335820.812 ± 108769.147  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      26560.550     ± 59.731  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  126996094.392 ± 514671.169  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   62052634.862 ± 182800.566  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      26570.135    ± 102.318  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6450.103    ± 197.841  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6697.214     ± 77.564  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6531.828     ± 63.768  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       2969.831    ± 763.628  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        777.337     ± 49.440  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       3682.046   ± 1873.556  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        551.392     ± 42.332  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       3532.208    ± 876.503  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15       6638.678     ± 17.472  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       2931.284     ± 64.204  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       1988.934    ± 198.392  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4277.956     ± 37.405  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      19265.283     ± 88.360  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      19330.603     ± 23.024  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     300977.261   ± 1330.698  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     302004.696   ± 2255.087  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     324106.587   ± 1727.366  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     326911.877   ± 2823.214  ops/s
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
