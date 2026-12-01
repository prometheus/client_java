# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-01T04:20:41Z
- **Commit:** [`e2704d5`](https://github.com/prometheus/client_java/commit/e2704d52e7732d57dcac89ffbb6756b87a032adf)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V74 80-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 693.27M | ± 20229.00K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 370.18M | ± 415.94K | ops/s |
| prometheusLabelValuesInc | 138.52M | ± 2292.75K | ops/s |
| prometheusLabelValuesIncSingleThread | 68.24M | ± 163.43K | ops/s |
| prometheusInc | 76.65K | ± 593.23 | ops/s |
| prometheusNoLabelsInc | 67.09K | ± 595.54 | ops/s |
| prometheusAdd | 62.75K | ± 1.08K | ops/s |
| codahaleIncNoLabels | 56.74K | ± 168.62 | ops/s |
| openTelemetryBoundInc | 45.22K | ± 365.59 | ops/s |
| openTelemetryBoundAdd | 38.53K | ± 135.08 | ops/s |
| openTelemetryInc | 27.35K | ± 101.83 | ops/s |
| openTelemetryIncNoLabels | 25.89K | ± 1.50K | ops/s |
| openTelemetryAdd | 24.62K | ± 428.55 | ops/s |
| simpleclientInc | 7.81K | ± 110.22 | ops/s |
| simpleclientAdd | 7.53K | ± 161.21 | ops/s |
| simpleclientNoLabelsInc | 7.52K | ± 66.37 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 17.49K | ± 45.71 | ops/s |
| prometheusClassic | 9.94K | ± 1.89K | ops/s |
| prometheusClassicSingleThread | 7.20K | ± 18.83 | ops/s |
| openTelemetryBoundClassic | 6.31K | ± 2.38K | ops/s |
| openTelemetryClassic | 6.14K | ± 1.03K | ops/s |
| simpleclient | 5.84K | ± 56.92 | ops/s |
| prometheusNative | 3.54K | ± 209.03 | ops/s |
| openTelemetryBoundExponential | 950.26 | ± 35.55 | ops/s |
| openTelemetryExponential | 856.23 | ± 48.98 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 40.71K | ± 420.26 | ops/s |
| openMetricsWriteToNull | 40.56K | ± 184.25 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 772.74K | ± 11.72K | ops/s |
| prometheusWriteToByteArray | 751.81K | ± 4.70K | ops/s |
| openMetricsWriteToNull | 718.44K | ± 11.53K | ops/s |
| openMetricsWriteToByteArray | 702.82K | ± 19.21K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.017 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.038 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.024 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.021 | — | — |
| CounterBenchmark.openTelemetryInc | 0.034 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.036 | — | — |
| CounterBenchmark.prometheusAdd | 0.059 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.048 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.055 | — | — |
| CounterBenchmark.simpleclientAdd | 0.125 | — | — |
| CounterBenchmark.simpleclientInc | 0.121 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.125 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.176 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.993 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.157 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.101 | — | — |
| HistogramBenchmark.prometheusClassic | 0.388 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.467 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.406 | — | — |
| HistogramBenchmark.prometheusNative | 335793.051 | — | — |
| HistogramBenchmark.simpleclient | 0.163 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.087 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.087 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18504.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.668 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      56744.978    ± 168.616  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      24615.866    ± 428.549  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      38534.347    ± 135.082  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      45223.632    ± 365.590  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      27351.052    ± 101.831  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      25885.777   ± 1498.929  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      62749.334   ± 1075.547  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  693268887.099 ± 20229003.548  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  370180642.774 ± 415943.981  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      76650.361    ± 593.226  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  138520549.233 ± 2292748.437  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   68237326.268 ± 163434.855  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      67093.444    ± 595.537  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       7527.428    ± 161.214  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7809.426    ± 110.217  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7519.445     ± 66.371  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       6305.342   ± 2375.756  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        950.256     ± 35.548  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       6144.281   ± 1032.473  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        856.227     ± 48.975  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       9941.958   ± 1887.427  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      17487.277     ± 45.710  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       7202.530     ± 18.829  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       3536.880    ± 209.026  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5840.252     ± 56.918  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      40556.811    ± 184.251  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      40707.897    ± 420.259  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     702824.950  ± 19212.697  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     718441.178  ± 11528.618  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     751806.261   ± 4703.728  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     772743.037  ± 11715.784  ops/s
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
