# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-19T04:11:32Z
- **Commit:** [`f71d1c1`](https://github.com/prometheus/client_java/commit/f71d1c134881c0163bae067ca20a4757fc23e589)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V74 80-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 524.44M | ± 5780.47K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 287.27M | ± 229.19K | ops/s |
| prometheusLabelValuesInc | 109.21M | ± 537.31K | ops/s |
| prometheusLabelValuesIncSingleThread | 52.82M | ± 474.56K | ops/s |
| prometheusInc | 60.06K | ± 1.10K | ops/s |
| prometheusNoLabelsInc | 51.96K | ± 549.66 | ops/s |
| prometheusAdd | 47.72K | ± 960.58 | ops/s |
| codahaleIncNoLabels | 43.95K | ± 592.96 | ops/s |
| openTelemetryBoundInc | 34.25K | ± 475.67 | ops/s |
| openTelemetryBoundAdd | 30.01K | ± 383.10 | ops/s |
| openTelemetryIncNoLabels | 21.37K | ± 482.65 | ops/s |
| openTelemetryInc | 21.10K | ± 278.09 | ops/s |
| openTelemetryAdd | 18.17K | ± 113.03 | ops/s |
| simpleclientInc | 6.14K | ± 22.83 | ops/s |
| simpleclientNoLabelsInc | 5.85K | ± 42.22 | ops/s |
| simpleclientAdd | 5.72K | ± 229.88 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 12.97K | ± 695.50 | ops/s |
| prometheusClassic | 7.36K | ± 2.25K | ops/s |
| prometheusClassicSingleThread | 5.58K | ± 16.06 | ops/s |
| simpleclient | 4.38K | ± 162.43 | ops/s |
| openTelemetryClassic | 3.86K | ± 255.42 | ops/s |
| openTelemetryBoundClassic | 3.28K | ± 574.78 | ops/s |
| prometheusNative | 2.76K | ± 221.01 | ops/s |
| openTelemetryBoundExponential | 732.20 | ± 11.29 | ops/s |
| openTelemetryExponential | 672.26 | ± 44.39 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 31.81K | ± 277.51 | ops/s |
| openMetricsWriteToNull | 31.45K | ± 343.25 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 667.06K | ± 12.82K | ops/s |
| prometheusWriteToByteArray | 644.80K | ± 28.38K | ops/s |
| openMetricsWriteToNull | 608.87K | ± 8.50K | ops/s |
| openMetricsWriteToByteArray | 595.06K | ± 3.12K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.021 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.052 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.031 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.027 | — | — |
| CounterBenchmark.openTelemetryInc | 0.044 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.044 | — | — |
| CounterBenchmark.prometheusAdd | 0.077 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.062 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.071 | — | — |
| CounterBenchmark.simpleclientAdd | 0.164 | — | — |
| CounterBenchmark.simpleclientInc | 0.153 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.160 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.297 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.287 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.243 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.404 | — | — |
| HistogramBenchmark.prometheusClassic | 0.540 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.623 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.523 | — | — |
| HistogramBenchmark.prometheusNative | 335793.352 | — | — |
| HistogramBenchmark.simpleclient | 0.215 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.112 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.111 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18442.668 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18466.668 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.668 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      43952.851    ± 592.961  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      18165.998    ± 113.031  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      30010.772    ± 383.099  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      34245.370    ± 475.672  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      21100.978    ± 278.089  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      21370.132    ± 482.651  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      47716.172    ± 960.577  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  524439902.124 ± 5780473.798  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  287273991.093 ± 229193.080  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      60063.257   ± 1104.706  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  109207806.698 ± 537306.228  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   52822391.430 ± 474555.314  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      51959.249    ± 549.657  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       5715.089    ± 229.880  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6144.145     ± 22.835  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       5848.306     ± 42.222  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       3280.390    ± 574.783  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        732.204     ± 11.292  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       3863.346    ± 255.425  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        672.261     ± 44.388  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       7362.962   ± 2248.176  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      12969.914    ± 695.499  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       5581.214     ± 16.058  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2762.359    ± 221.009  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4378.703    ± 162.425  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      31453.530    ± 343.253  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      31811.280    ± 277.506  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     595056.036   ± 3120.931  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     608866.181   ± 8503.682  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     644804.781  ± 28375.507  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     667056.843  ± 12815.131  ops/s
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
