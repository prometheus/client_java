# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-29T04:21:05Z
- **Commit:** [`afb3852`](https://github.com/prometheus/client_java/commit/afb3852b8cc784fd25f6c20f43fc64c6745c4881)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V45 96-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 662.63M | ± 23933.88K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 203.61M | ± 851.98K | ops/s |
| prometheusLabelValuesInc | 190.56M | ± 1614.09K | ops/s |
| prometheusLabelValuesIncSingleThread | 89.56M | ± 532.33K | ops/s |
| prometheusInc | 63.15K | ± 676.52 | ops/s |
| codahaleIncNoLabels | 63.10K | ± 3.52K | ops/s |
| prometheusNoLabelsInc | 61.88K | ± 816.36 | ops/s |
| prometheusAdd | 55.12K | ± 3.47K | ops/s |
| openTelemetryBoundInc | 51.59K | ± 367.53 | ops/s |
| openTelemetryBoundAdd | 45.73K | ± 578.31 | ops/s |
| openTelemetryIncNoLabels | 33.71K | ± 463.83 | ops/s |
| openTelemetryInc | 33.42K | ± 1.09K | ops/s |
| openTelemetryAdd | 28.74K | ± 598.94 | ops/s |
| simpleclientInc | 10.37K | ± 62.06 | ops/s |
| simpleclientNoLabelsInc | 9.83K | ± 243.53 | ops/s |
| simpleclientAdd | 9.63K | ± 244.12 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 14.51K | ± 169.41 | ops/s |
| prometheusClassic | 10.43K | ± 1.31K | ops/s |
| openTelemetryClassic | 7.52K | ± 2.02K | ops/s |
| simpleclient | 6.77K | ± 75.79 | ops/s |
| openTelemetryBoundClassic | 5.20K | ± 2.27K | ops/s |
| prometheusNative | 4.63K | ± 306.37 | ops/s |
| prometheusClassicSingleThread | 4.25K | ± 17.53 | ops/s |
| openTelemetryBoundExponential | 1.09K | ± 42.62 | ops/s |
| openTelemetryExponential | 980.74 | ± 35.67 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 35.58K | ± 478.94 | ops/s |
| prometheusWriteToNull | 35.44K | ± 423.37 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 804.67K | ± 25.56K | ops/s |
| prometheusWriteToNull | 754.41K | ± 38.22K | ops/s |
| openMetricsWriteToByteArray | 726.49K | ± 37.45K | ops/s |
| openMetricsWriteToNull | 717.94K | ± 39.85K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.015 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.033 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.021 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.018 | — | — |
| CounterBenchmark.openTelemetryInc | 0.028 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.028 | — | — |
| CounterBenchmark.prometheusAdd | 0.067 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.058 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.060 | — | — |
| CounterBenchmark.simpleclientAdd | 0.098 | — | — |
| CounterBenchmark.simpleclientInc | 0.091 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.096 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.209 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.870 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.137 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.966 | — | — |
| HistogramBenchmark.prometheusClassic | 0.359 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.563 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.660 | — | — |
| HistogramBenchmark.prometheusNative | 335792.831 | — | — |
| HistogramBenchmark.simpleclient | 0.140 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.099 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.099 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.334 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18485.334 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      63103.036   ± 3523.068  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      28737.296    ± 598.940  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      45726.708    ± 578.307  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      51588.123    ± 367.532  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      33423.733   ± 1087.636  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      33707.645    ± 463.829  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      55122.497   ± 3467.772  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  662628675.477 ± 23933876.867  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  203607342.274 ± 851976.389  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      63148.286    ± 676.520  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  190562136.640 ± 1614094.542  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   89558476.095 ± 532330.291  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      61881.807    ± 816.362  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       9627.175    ± 244.117  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15      10369.602     ± 62.063  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       9830.173    ± 243.528  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       5199.037   ± 2271.914  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1091.900     ± 42.622  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       7515.813   ± 2016.277  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        980.743     ± 35.670  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15      10427.422   ± 1305.886  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      14508.391    ± 169.411  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4250.196     ± 17.525  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       4630.898    ± 306.368  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       6766.209     ± 75.785  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      35581.640    ± 478.943  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      35435.481    ± 423.366  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     726486.382  ± 37452.443  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     717939.361  ± 39850.752  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     804672.587  ± 25563.342  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     754407.851  ± 38222.119  ops/s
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
