# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-18T04:12:56Z
- **Commit:** [`6c6d318`](https://github.com/prometheus/client_java/commit/6c6d3185a8776473ebdde41de6f39d9e99d50dae)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V45 96-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 626.19M | ± 52542.30K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 212.70M | ± 2125.60K | ops/s |
| prometheusLabelValuesInc | 198.79M | ± 1726.19K | ops/s |
| prometheusLabelValuesIncSingleThread | 91.62M | ± 746.74K | ops/s |
| prometheusInc | 67.19K | ± 588.09 | ops/s |
| prometheusNoLabelsInc | 65.37K | ± 1.21K | ops/s |
| codahaleIncNoLabels | 63.16K | ± 973.49 | ops/s |
| prometheusAdd | 55.24K | ± 1.01K | ops/s |
| openTelemetryBoundInc | 50.53K | ± 870.68 | ops/s |
| openTelemetryBoundAdd | 44.78K | ± 462.01 | ops/s |
| openTelemetryIncNoLabels | 33.89K | ± 396.94 | ops/s |
| openTelemetryInc | 32.76K | ± 1.73K | ops/s |
| openTelemetryAdd | 28.03K | ± 234.18 | ops/s |
| simpleclientNoLabelsInc | 10.54K | ± 87.11 | ops/s |
| simpleclientInc | 10.52K | ± 106.49 | ops/s |
| simpleclientAdd | 9.99K | ± 276.65 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 14.72K | ± 109.35 | ops/s |
| prometheusClassic | 10.91K | ± 1.64K | ops/s |
| simpleclient | 6.53K | ± 104.92 | ops/s |
| openTelemetryClassic | 5.98K | ± 1.74K | ops/s |
| prometheusClassicSingleThread | 4.27K | ± 35.92 | ops/s |
| prometheusNative | 4.10K | ± 155.32 | ops/s |
| openTelemetryBoundClassic | 3.91K | ± 467.68 | ops/s |
| openTelemetryBoundExponential | 1.12K | ± 28.03 | ops/s |
| openTelemetryExponential | 977.38 | ± 23.93 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 34.07K | ± 728.06 | ops/s |
| prometheusWriteToNull | 34.04K | ± 545.71 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToByteArray | 771.56K | ± 32.70K | ops/s |
| prometheusWriteToNull | 768.86K | ± 31.31K | ops/s |
| openMetricsWriteToNull | 686.63K | ± 25.56K | ops/s |
| openMetricsWriteToByteArray | 668.73K | ± 16.42K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.015 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.034 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.021 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.019 | — | — |
| CounterBenchmark.openTelemetryInc | 0.029 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.028 | — | — |
| CounterBenchmark.prometheusAdd | 0.067 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.055 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.056 | — | — |
| CounterBenchmark.simpleclientAdd | 0.094 | — | — |
| CounterBenchmark.simpleclientInc | 0.090 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.089 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.245 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.847 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.171 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.970 | — | — |
| HistogramBenchmark.prometheusClassic | 0.345 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.550 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.659 | — | — |
| HistogramBenchmark.prometheusNative | 417712.912 | — | — |
| HistogramBenchmark.simpleclient | 0.145 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.104 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.104 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.334 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18485.334 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      63160.757    ± 973.495  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      28032.063    ± 234.177  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      44783.856    ± 462.006  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      50527.634    ± 870.677  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      32762.673   ± 1728.026  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      33890.878    ± 396.936  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      55243.554   ± 1005.579  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  626190012.191 ± 52542295.623  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  212695498.444 ± 2125601.695  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      67189.604    ± 588.092  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  198789811.836 ± 1726191.796  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   91617564.664 ± 746738.185  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      65369.548   ± 1206.653  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       9990.162    ± 276.645  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15      10518.846    ± 106.489  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15      10537.317     ± 87.106  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       3910.080    ± 467.678  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1122.826     ± 28.031  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       5976.713   ± 1736.001  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        977.377     ± 23.932  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15      10911.696   ± 1641.872  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      14721.698    ± 109.349  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4270.251     ± 35.919  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       4102.204    ± 155.317  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       6528.283    ± 104.923  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      34065.989    ± 728.059  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      34043.540    ± 545.708  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     668732.765  ± 16418.250  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     686627.351  ± 25556.497  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     771562.643  ± 32704.780  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     768863.735  ± 31308.817  ops/s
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
