# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-09T04:14:35Z
- **Commit:** [`872addb`](https://github.com/prometheus/client_java/commit/872addb827dc9b7059c9523e62bfed5d3d8bbd63)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** Intel(R) Xeon(R) 6973P-C, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 357.98M | ± 10061.99K | ops/s |
| prometheusLabelValuesInc | 169.46M | ± 2541.29K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 132.06M | ± 3100.27K | ops/s |
| prometheusLabelValuesIncSingleThread | 63.32M | ± 814.00K | ops/s |
| prometheusAdd | 36.40K | ± 903.63 | ops/s |
| openTelemetryBoundInc | 35.76K | ± 1.48K | ops/s |
| codahaleIncNoLabels | 35.09K | ± 1.14K | ops/s |
| openTelemetryBoundAdd | 34.89K | ± 854.69 | ops/s |
| prometheusInc | 34.87K | ± 938.59 | ops/s |
| prometheusNoLabelsInc | 33.70K | ± 842.99 | ops/s |
| openTelemetryInc | 31.15K | ± 684.73 | ops/s |
| openTelemetryIncNoLabels | 30.96K | ± 795.50 | ops/s |
| openTelemetryAdd | 26.28K | ± 879.58 | ops/s |
| simpleclientInc | 9.07K | ± 170.96 | ops/s |
| simpleclientNoLabelsInc | 8.98K | ± 233.06 | ops/s |
| simpleclientAdd | 8.93K | ± 201.88 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 9.02K | ± 203.50 | ops/s |
| simpleclient | 5.91K | ± 138.98 | ops/s |
| prometheusClassicSingleThread | 4.51K | ± 76.03 | ops/s |
| prometheusClassic | 3.41K | ± 1.27K | ops/s |
| openTelemetryClassic | 2.78K | ± 793.60 | ops/s |
| prometheusNative | 2.34K | ± 188.58 | ops/s |
| openTelemetryBoundClassic | 1.27K | ± 368.92 | ops/s |
| openTelemetryBoundExponential | 609.50 | ± 17.31 | ops/s |
| openTelemetryExponential | 543.22 | ± 48.84 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 26.94K | ± 1.03K | ops/s |
| prometheusWriteToNull | 26.20K | ± 1.54K | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 376.18K | ± 7.94K | ops/s |
| prometheusWriteToByteArray | 370.09K | ± 5.90K | ops/s |
| openMetricsWriteToByteArray | 359.67K | ± 7.53K | ops/s |
| openMetricsWriteToNull | 356.89K | ± 5.08K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.027 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.036 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.027 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.026 | — | — |
| CounterBenchmark.openTelemetryInc | 0.030 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.030 | — | — |
| CounterBenchmark.prometheusAdd | 0.102 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.106 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.112 | — | — |
| CounterBenchmark.simpleclientAdd | 0.106 | — | — |
| CounterBenchmark.simpleclientInc | 0.104 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.105 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.792 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.552 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.362 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.752 | — | — |
| HistogramBenchmark.prometheusClassic | 1.219 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.892 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.624 | — | — |
| HistogramBenchmark.prometheusNative | 335793.624 | — | — |
| HistogramBenchmark.simpleclient | 0.161 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.131 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.135 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.002 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18466.669 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.669 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      35090.808   ± 1143.007  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      26275.078    ± 879.583  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      34890.160    ± 854.685  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      35763.924   ± 1479.463  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      31151.915    ± 684.732  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      30957.494    ± 795.500  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      36402.333    ± 903.633  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  357983444.154 ± 10061994.278  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  132057774.454 ± 3100274.980  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      34869.423    ± 938.589  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  169462121.197 ± 2541290.923  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   63318447.610 ± 813997.830  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      33702.503    ± 842.985  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       8926.667    ± 201.878  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       9073.577    ± 170.960  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       8983.718    ± 233.058  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       1266.635    ± 368.921  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        609.499     ± 17.312  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       2779.561    ± 793.595  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        543.225     ± 48.835  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       3409.736   ± 1270.980  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15       9020.031    ± 203.498  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4513.160     ± 76.034  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2338.363    ± 188.581  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5908.483    ± 138.982  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      26939.869   ± 1028.573  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      26203.022   ± 1540.491  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     359672.375   ± 7533.771  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     356889.568   ± 5076.074  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     370091.867   ± 5899.730  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     376175.265   ± 7941.940  ops/s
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
