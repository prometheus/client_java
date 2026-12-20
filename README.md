# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-20T04:12:30Z
- **Commit:** [`2e480b5`](https://github.com/prometheus/client_java/commit/2e480b51e6a13f543e858a10d84d89578782583e)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 7763 64-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 555.35M | ± 13988.04K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 334.84M | ± 357.75K | ops/s |
| prometheusLabelValuesInc | 116.46M | ± 2384.73K | ops/s |
| prometheusLabelValuesIncSingleThread | 58.50M | ± 215.79K | ops/s |
| prometheusInc | 64.76K | ± 1.93K | ops/s |
| prometheusNoLabelsInc | 56.57K | ± 1.09K | ops/s |
| prometheusAdd | 49.96K | ± 1.28K | ops/s |
| codahaleIncNoLabels | 48.20K | ± 1.79K | ops/s |
| openTelemetryBoundInc | 37.64K | ± 819.60 | ops/s |
| openTelemetryBoundAdd | 31.75K | ± 691.95 | ops/s |
| openTelemetryInc | 22.53K | ± 435.22 | ops/s |
| openTelemetryIncNoLabels | 21.98K | ± 953.62 | ops/s |
| openTelemetryAdd | 16.64K | ± 2.89K | ops/s |
| simpleclientInc | 6.60K | ± 143.18 | ops/s |
| simpleclientAdd | 6.41K | ± 113.17 | ops/s |
| simpleclientNoLabelsInc | 6.33K | ± 112.49 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 11.97K | ± 229.75 | ops/s |
| prometheusClassicSingleThread | 4.53K | ± 19.89 | ops/s |
| simpleclient | 4.43K | ± 108.08 | ops/s |
| openTelemetryClassic | 4.19K | ± 315.30 | ops/s |
| prometheusClassic | 3.93K | ± 128.65 | ops/s |
| openTelemetryBoundClassic | 3.35K | ± 470.13 | ops/s |
| prometheusNative | 2.69K | ± 306.38 | ops/s |
| openTelemetryBoundExponential | 1.12K | ± 34.60 | ops/s |
| openTelemetryExponential | 963.17 | ± 62.22 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 31.12K | ± 432.30 | ops/s |
| openMetricsWriteToNull | 30.13K | ± 798.21 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 492.31K | ± 7.55K | ops/s |
| openMetricsWriteToNull | 488.24K | ± 11.28K | ops/s |
| openMetricsWriteToByteArray | 482.18K | ± 10.12K | ops/s |
| prometheusWriteToByteArray | 478.86K | ± 13.99K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.019 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.058 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.030 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.025 | — | — |
| CounterBenchmark.openTelemetryInc | 0.042 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.043 | — | — |
| CounterBenchmark.prometheusAdd | 0.074 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.057 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.065 | — | — |
| CounterBenchmark.simpleclientAdd | 0.147 | — | — |
| CounterBenchmark.simpleclientInc | 0.141 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.148 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.284 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.846 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.230 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.979 | — | — |
| HistogramBenchmark.prometheusClassic | 0.939 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.674 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.645 | — | — |
| HistogramBenchmark.prometheusNative | 335793.394 | — | — |
| HistogramBenchmark.simpleclient | 0.213 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.117 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.113 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18442.668 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18448.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18496.001 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      48198.807   ± 1794.762  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      16636.926   ± 2888.314  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      31749.823    ± 691.947  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      37643.437    ± 819.603  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      22534.664    ± 435.221  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      21977.611    ± 953.620  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      49959.397   ± 1283.624  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  555350998.709 ± 13988035.725  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  334836980.895 ± 357752.740  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      64759.199   ± 1931.724  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  116463951.101 ± 2384725.780  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   58498886.548 ± 215785.363  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      56571.677   ± 1089.211  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6411.543    ± 113.168  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6604.708    ± 143.177  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6328.593    ± 112.488  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       3350.611    ± 470.130  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1118.439     ± 34.599  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       4187.186    ± 315.299  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        963.167     ± 62.217  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       3928.503    ± 128.651  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      11970.642    ± 229.754  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4525.826     ± 19.892  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2693.453    ± 306.383  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4431.786    ± 108.079  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      30127.747    ± 798.210  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      31120.320    ± 432.295  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     482179.621  ± 10120.320  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     488243.179  ± 11281.244  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     478861.011  ± 13985.930  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     492310.668   ± 7545.961  ops/s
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
