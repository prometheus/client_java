# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-21T04:14:24Z
- **Commit:** [`2e480b5`](https://github.com/prometheus/client_java/commit/2e480b51e6a13f543e858a10d84d89578782583e)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V74 80-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 613.32M | ± 10254.53K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 338.31M | ± 9213.47K | ops/s |
| prometheusLabelValuesInc | 125.38M | ± 2488.84K | ops/s |
| prometheusLabelValuesIncSingleThread | 61.81M | ± 1626.15K | ops/s |
| prometheusInc | 68.65K | ± 1.70K | ops/s |
| prometheusNoLabelsInc | 62.07K | ± 2.80K | ops/s |
| prometheusAdd | 57.66K | ± 2.42K | ops/s |
| codahaleIncNoLabels | 51.49K | ± 1.83K | ops/s |
| openTelemetryBoundInc | 41.80K | ± 1.16K | ops/s |
| openTelemetryBoundAdd | 36.09K | ± 850.73 | ops/s |
| openTelemetryIncNoLabels | 25.44K | ± 1.22K | ops/s |
| openTelemetryInc | 25.36K | ± 713.42 | ops/s |
| openTelemetryAdd | 21.83K | ± 899.52 | ops/s |
| simpleclientAdd | 6.82K | ± 146.30 | ops/s |
| simpleclientNoLabelsInc | 6.77K | ± 231.51 | ops/s |
| simpleclientInc | 6.71K | ± 167.00 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 15.81K | ± 241.78 | ops/s |
| prometheusClassic | 9.31K | ± 1.51K | ops/s |
| prometheusClassicSingleThread | 6.67K | ± 202.52 | ops/s |
| openTelemetryClassic | 5.31K | ± 377.33 | ops/s |
| simpleclient | 5.30K | ± 144.01 | ops/s |
| openTelemetryBoundClassic | 4.86K | ± 387.59 | ops/s |
| prometheusNative | 3.31K | ± 504.45 | ops/s |
| openTelemetryBoundExponential | 887.13 | ± 51.38 | ops/s |
| openTelemetryExponential | 829.92 | ± 28.14 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 36.73K | ± 543.82 | ops/s |
| openMetricsWriteToNull | 36.01K | ± 761.62 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 741.70K | ± 14.71K | ops/s |
| prometheusWriteToByteArray | 714.53K | ± 11.45K | ops/s |
| openMetricsWriteToNull | 680.21K | ± 24.53K | ops/s |
| openMetricsWriteToByteArray | 670.69K | ± 28.56K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.018 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.043 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.026 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.023 | — | — |
| CounterBenchmark.openTelemetryInc | 0.037 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.037 | — | — |
| CounterBenchmark.prometheusAdd | 0.064 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.054 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.060 | — | — |
| CounterBenchmark.simpleclientAdd | 0.138 | — | — |
| CounterBenchmark.simpleclientInc | 0.141 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.140 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.195 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 1.067 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.178 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.143 | — | — |
| HistogramBenchmark.prometheusClassic | 0.406 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.508 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.438 | — | — |
| HistogramBenchmark.prometheusNative | 417713.151 | — | — |
| HistogramBenchmark.simpleclient | 0.178 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.098 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.096 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.334 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18485.334 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      51491.077   ± 1832.787  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      21828.009    ± 899.525  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      36087.278    ± 850.728  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      41798.150   ± 1158.905  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      25355.095    ± 713.418  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      25440.227   ± 1223.332  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      57664.489   ± 2421.381  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  613315093.539 ± 10254532.050  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  338308323.406 ± 9213469.877  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      68648.499   ± 1696.976  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  125382194.246 ± 2488842.630  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   61813885.651 ± 1626146.236  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      62067.773   ± 2800.641  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6822.482    ± 146.298  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6713.966    ± 166.995  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6767.843    ± 231.510  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       4862.195    ± 387.590  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        887.129     ± 51.380  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       5306.370    ± 377.334  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        829.924     ± 28.140  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       9314.990   ± 1514.020  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      15805.921    ± 241.783  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       6671.184    ± 202.523  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       3309.628    ± 504.451  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5302.678    ± 144.010  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      36012.457    ± 761.615  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      36728.727    ± 543.822  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     670691.709  ± 28558.941  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     680210.848  ± 24528.685  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     714529.177  ± 11453.475  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     741696.665  ± 14709.508  ops/s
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
