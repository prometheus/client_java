# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-11-29T04:15:26Z
- **Commit:** [`2272f18`](https://github.com/prometheus/client_java/commit/2272f18aeb1dbf446e488cf4803766e7dca74122)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V45 96-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 687.37M | ± 12075.83K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 213.64M | ± 3737.16K | ops/s |
| prometheusLabelValuesInc | 203.50M | ± 2667.74K | ops/s |
| prometheusLabelValuesIncSingleThread | 96.69M | ± 2022.43K | ops/s |
| prometheusInc | 65.53K | ± 633.44 | ops/s |
| codahaleIncNoLabels | 63.27K | ± 3.56K | ops/s |
| prometheusNoLabelsInc | 62.04K | ± 1.96K | ops/s |
| prometheusAdd | 55.44K | ± 504.60 | ops/s |
| openTelemetryBoundInc | 53.98K | ± 673.43 | ops/s |
| openTelemetryBoundAdd | 48.43K | ± 478.84 | ops/s |
| openTelemetryIncNoLabels | 35.58K | ± 470.76 | ops/s |
| openTelemetryInc | 32.88K | ± 3.08K | ops/s |
| openTelemetryAdd | 29.24K | ± 2.59K | ops/s |
| simpleclientNoLabelsInc | 10.98K | ± 214.04 | ops/s |
| simpleclientInc | 10.89K | ± 370.55 | ops/s |
| simpleclientAdd | 9.94K | ± 158.34 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 15.37K | ± 229.24 | ops/s |
| prometheusClassic | 10.15K | ± 77.10 | ops/s |
| openTelemetryClassic | 7.31K | ± 2.01K | ops/s |
| simpleclient | 7.11K | ± 101.59 | ops/s |
| openTelemetryBoundClassic | 5.69K | ± 2.16K | ops/s |
| prometheusNative | 5.20K | ± 152.72 | ops/s |
| prometheusClassicSingleThread | 4.39K | ± 111.15 | ops/s |
| openTelemetryBoundExponential | 1.28K | ± 37.94 | ops/s |
| openTelemetryExponential | 1.16K | ± 35.06 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 36.45K | ± 696.27 | ops/s |
| prometheusWriteToNull | 36.44K | ± 534.85 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 862.75K | ± 19.95K | ops/s |
| prometheusWriteToNull | 841.19K | ± 11.28K | ops/s |
| openMetricsWriteToNull | 738.19K | ± 15.74K | ops/s |
| openMetricsWriteToByteArray | 717.92K | ± 10.62K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.015 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.032 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.020 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.018 | — | — |
| CounterBenchmark.openTelemetryInc | 0.029 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.026 | — | — |
| CounterBenchmark.prometheusAdd | 0.066 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.056 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.059 | — | — |
| CounterBenchmark.simpleclientAdd | 0.096 | — | — |
| CounterBenchmark.simpleclientInc | 0.086 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.086 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.184 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.752 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.140 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.820 | — | — |
| HistogramBenchmark.prometheusClassic | 0.365 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.527 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.629 | — | — |
| HistogramBenchmark.prometheusNative | 253872.762 | — | — |
| HistogramBenchmark.simpleclient | 0.133 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.097 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.097 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18448.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18504.001 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      63267.393   ± 3564.903  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      29244.630   ± 2591.926  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      48426.485    ± 478.836  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      53977.384    ± 673.432  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      32881.426   ± 3082.422  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      35582.190    ± 470.757  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      55440.886    ± 504.600  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  687372060.643 ± 12075828.948  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  213641374.364 ± 3737163.742  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      65525.956    ± 633.442  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  203496652.719 ± 2667743.206  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   96685243.464 ± 2022429.637  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      62042.240   ± 1958.199  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       9940.258    ± 158.336  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15      10890.823    ± 370.548  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15      10984.378    ± 214.045  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       5687.300   ± 2155.001  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1275.829     ± 37.939  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       7306.550   ± 2014.467  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15       1159.332     ± 35.059  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15      10151.177     ± 77.098  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      15370.720    ± 229.237  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4387.031    ± 111.154  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       5198.217    ± 152.718  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       7114.103    ± 101.593  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      36446.354    ± 696.265  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      36437.447    ± 534.849  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     717922.287  ± 10616.430  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     738194.801  ± 15735.852  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     862752.451  ± 19946.965  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     841185.451  ± 11275.820  ops/s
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
