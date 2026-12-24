# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-24T04:13:39Z
- **Commit:** [`afb3852`](https://github.com/prometheus/client_java/commit/afb3852b8cc784fd25f6c20f43fc64c6745c4881)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 7763 64-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 545.77M | ± 10324.16K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 334.50M | ± 336.79K | ops/s |
| prometheusLabelValuesInc | 115.56M | ± 2194.85K | ops/s |
| prometheusLabelValuesIncSingleThread | 58.54M | ± 221.19K | ops/s |
| prometheusInc | 64.89K | ± 2.02K | ops/s |
| prometheusNoLabelsInc | 59.26K | ± 1.03K | ops/s |
| prometheusAdd | 50.95K | ± 803.30 | ops/s |
| codahaleIncNoLabels | 49.27K | ± 1.49K | ops/s |
| openTelemetryBoundInc | 37.38K | ± 758.17 | ops/s |
| openTelemetryBoundAdd | 31.56K | ± 650.13 | ops/s |
| openTelemetryInc | 22.55K | ± 453.47 | ops/s |
| openTelemetryIncNoLabels | 22.03K | ± 911.36 | ops/s |
| openTelemetryAdd | 18.32K | ± 466.91 | ops/s |
| simpleclientInc | 6.57K | ± 120.13 | ops/s |
| simpleclientAdd | 6.43K | ± 118.98 | ops/s |
| simpleclientNoLabelsInc | 6.36K | ± 119.92 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 11.91K | ± 230.59 | ops/s |
| prometheusClassic | 7.45K | ± 888.93 | ops/s |
| openTelemetryClassic | 4.94K | ± 652.06 | ops/s |
| openTelemetryBoundClassic | 4.93K | ± 1.54K | ops/s |
| prometheusClassicSingleThread | 4.51K | ± 87.83 | ops/s |
| simpleclient | 4.49K | ± 97.01 | ops/s |
| prometheusNative | 2.74K | ± 226.44 | ops/s |
| openTelemetryBoundExponential | 1.09K | ± 82.93 | ops/s |
| openTelemetryExponential | 973.25 | ± 47.88 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 30.44K | ± 1.12K | ops/s |
| prometheusWriteToNull | 30.23K | ± 930.75 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 525.63K | ± 7.30K | ops/s |
| openMetricsWriteToNull | 515.90K | ± 2.72K | ops/s |
| prometheusWriteToByteArray | 510.68K | ± 4.06K | ops/s |
| openMetricsWriteToByteArray | 501.06K | ± 4.98K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.019 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.051 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.030 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.025 | — | — |
| CounterBenchmark.openTelemetryInc | 0.042 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.042 | — | — |
| CounterBenchmark.prometheusAdd | 0.072 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.057 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.062 | — | — |
| CounterBenchmark.simpleclientAdd | 0.147 | — | — |
| CounterBenchmark.simpleclientInc | 0.142 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.146 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.210 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.860 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.192 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.964 | — | — |
| HistogramBenchmark.prometheusClassic | 0.500 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.682 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.646 | — | — |
| HistogramBenchmark.prometheusNative | 417713.354 | — | — |
| HistogramBenchmark.simpleclient | 0.210 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.116 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.117 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.335 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18504.001 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      49270.153   ± 1487.462  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      18323.577    ± 466.914  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      31562.585    ± 650.131  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      37378.928    ± 758.174  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      22547.594    ± 453.474  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      22029.985    ± 911.356  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      50951.584    ± 803.299  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  545773594.113 ± 10324164.685  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  334498385.504 ± 336789.200  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      64886.856   ± 2016.520  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  115561141.374 ± 2194846.187  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   58540510.055 ± 221185.848  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      59258.867   ± 1026.326  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6430.059    ± 118.978  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6570.265    ± 120.131  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6364.087    ± 119.921  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       4934.106   ± 1536.651  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1094.148     ± 82.928  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       4940.980    ± 652.061  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        973.247     ± 47.879  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       7446.357    ± 888.931  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      11905.941    ± 230.592  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4510.775     ± 87.834  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2743.700    ± 226.442  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4491.352     ± 97.011  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      30443.493   ± 1123.776  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      30232.400    ± 930.754  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     501058.906   ± 4979.717  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     515898.315   ± 2717.356  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     510677.942   ± 4057.289  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     525634.928   ± 7295.558  ops/s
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
