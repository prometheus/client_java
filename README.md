# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-17T04:14:08Z
- **Commit:** [`aff868c`](https://github.com/prometheus/client_java/commit/aff868cd39322539e958cf3abed4d7787d9a3c1f)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** INTEL(R) XEON(R) PLATINUM 8573C, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 258.39M | ± 8267.95K | ops/s |
| prometheusLabelValuesInc | 125.14M | ± 1024.67K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 95.29M | ± 44.11K | ops/s |
| prometheusLabelValuesIncSingleThread | 61.46M | ± 284.58K | ops/s |
| codahaleIncNoLabels | 27.05K | ± 681.66 | ops/s |
| prometheusNoLabelsInc | 26.44K | ± 266.67 | ops/s |
| prometheusInc | 26.42K | ± 131.03 | ops/s |
| prometheusAdd | 25.84K | ± 129.51 | ops/s |
| openTelemetryBoundInc | 25.68K | ± 421.09 | ops/s |
| openTelemetryBoundAdd | 23.44K | ± 1.06K | ops/s |
| openTelemetryIncNoLabels | 21.49K | ± 203.32 | ops/s |
| openTelemetryInc | 20.58K | ± 978.56 | ops/s |
| openTelemetryAdd | 17.96K | ± 67.61 | ops/s |
| simpleclientInc | 6.60K | ± 32.97 | ops/s |
| simpleclientNoLabelsInc | 6.38K | ± 72.04 | ops/s |
| simpleclientAdd | 6.29K | ± 141.66 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 6.62K | ± 17.80 | ops/s |
| simpleclient | 4.15K | ± 105.68 | ops/s |
| prometheusClassic | 3.40K | ± 844.71 | ops/s |
| prometheusClassicSingleThread | 2.85K | ± 66.82 | ops/s |
| openTelemetryClassic | 2.57K | ± 328.81 | ops/s |
| openTelemetryBoundClassic | 2.42K | ± 1.43K | ops/s |
| prometheusNative | 2.10K | ± 147.12 | ops/s |
| openTelemetryBoundExponential | 709.83 | ± 52.98 | ops/s |
| openTelemetryExponential | 590.08 | ± 33.55 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 18.96K | ± 69.12 | ops/s |
| prometheusWriteToNull | 18.95K | ± 60.25 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 320.02K | ± 4.28K | ops/s |
| prometheusWriteToByteArray | 314.91K | ± 1.75K | ops/s |
| openMetricsWriteToNull | 292.52K | ± 1.58K | ops/s |
| openMetricsWriteToByteArray | 290.56K | ± 576.57 | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.035 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.052 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.040 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.037 | — | — |
| CounterBenchmark.openTelemetryInc | 0.046 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.044 | — | — |
| CounterBenchmark.prometheusAdd | 0.144 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.140 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.140 | — | — |
| CounterBenchmark.simpleclientAdd | 0.149 | — | — |
| CounterBenchmark.simpleclientInc | 0.142 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.147 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.439 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.336 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.380 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.598 | — | — |
| HistogramBenchmark.prometheusClassic | 1.123 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 1.224 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.975 | — | — |
| HistogramBenchmark.prometheusNative | 417713.777 | — | — |
| HistogramBenchmark.simpleclient | 0.228 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.186 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.186 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.002 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18504.002 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.669 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      27053.775    ± 681.659  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      17957.025     ± 67.611  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      23444.627   ± 1062.699  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      25676.807    ± 421.086  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      20584.353    ± 978.564  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      21491.346    ± 203.321  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      25839.518    ± 129.509  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  258393286.202 ± 8267951.039  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15   95286179.332  ± 44114.784  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      26420.146    ± 131.031  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  125142158.291 ± 1024669.954  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   61459230.867 ± 284577.840  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      26441.441    ± 266.667  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6292.537    ± 141.661  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6599.191     ± 32.971  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6381.473     ± 72.042  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       2422.521   ± 1427.009  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        709.832     ± 52.979  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       2574.354    ± 328.807  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        590.078     ± 33.545  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       3404.844    ± 844.713  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15       6617.259     ± 17.798  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       2852.995     ± 66.819  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2103.894    ± 147.121  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4152.943    ± 105.680  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      18955.796     ± 69.124  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      18953.097     ± 60.254  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     290558.562    ± 576.568  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     292515.638   ± 1583.530  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     314907.693   ± 1748.335  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     320019.466   ± 4278.292  ops/s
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
