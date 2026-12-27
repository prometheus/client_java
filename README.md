# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-27T04:13:47Z
- **Commit:** [`afb3852`](https://github.com/prometheus/client_java/commit/afb3852b8cc784fd25f6c20f43fc64c6745c4881)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 7763 64-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 539.38M | ± 13072.41K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 334.56M | ± 347.56K | ops/s |
| prometheusLabelValuesInc | 112.82M | ± 4078.24K | ops/s |
| prometheusLabelValuesIncSingleThread | 58.48M | ± 174.30K | ops/s |
| prometheusInc | 63.25K | ± 3.23K | ops/s |
| prometheusNoLabelsInc | 55.66K | ± 2.25K | ops/s |
| prometheusAdd | 50.73K | ± 1.06K | ops/s |
| codahaleIncNoLabels | 48.22K | ± 1.57K | ops/s |
| openTelemetryBoundInc | 37.96K | ± 849.61 | ops/s |
| openTelemetryBoundAdd | 31.60K | ± 753.04 | ops/s |
| openTelemetryInc | 22.54K | ± 435.00 | ops/s |
| openTelemetryIncNoLabels | 21.54K | ± 1.28K | ops/s |
| openTelemetryAdd | 18.56K | ± 386.32 | ops/s |
| simpleclientInc | 6.62K | ± 115.82 | ops/s |
| simpleclientNoLabelsInc | 6.33K | ± 111.16 | ops/s |
| simpleclientAdd | 6.18K | ± 237.29 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 11.91K | ± 226.91 | ops/s |
| prometheusClassic | 4.93K | ± 1.49K | ops/s |
| prometheusClassicSingleThread | 4.46K | ± 60.63 | ops/s |
| simpleclient | 4.31K | ± 157.97 | ops/s |
| openTelemetryClassic | 4.10K | ± 226.82 | ops/s |
| openTelemetryBoundClassic | 3.89K | ± 675.80 | ops/s |
| prometheusNative | 2.80K | ± 219.70 | ops/s |
| openTelemetryBoundExponential | 1.06K | ± 33.83 | ops/s |
| openTelemetryExponential | 911.83 | ± 44.34 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 30.64K | ± 1.08K | ops/s |
| prometheusWriteToNull | 30.34K | ± 725.13 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 498.29K | ± 3.13K | ops/s |
| prometheusWriteToByteArray | 488.56K | ± 7.35K | ops/s |
| openMetricsWriteToNull | 477.67K | ± 5.34K | ops/s |
| openMetricsWriteToByteArray | 476.19K | ± 4.79K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.020 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.050 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.030 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.025 | — | — |
| CounterBenchmark.openTelemetryInc | 0.042 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.044 | — | — |
| CounterBenchmark.prometheusAdd | 0.073 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.058 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.066 | — | — |
| CounterBenchmark.simpleclientAdd | 0.152 | — | — |
| CounterBenchmark.simpleclientInc | 0.141 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.147 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.251 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.885 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.233 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.034 | — | — |
| HistogramBenchmark.prometheusClassic | 0.796 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.687 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.652 | — | — |
| HistogramBenchmark.prometheusNative | 335793.328 | — | — |
| HistogramBenchmark.simpleclient | 0.220 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.115 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.116 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.335 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18504.001 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      48223.343   ± 1565.305  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      18564.951    ± 386.320  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      31599.250    ± 753.038  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      37955.510    ± 849.609  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      22535.609    ± 435.002  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      21539.082   ± 1281.058  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      50730.612   ± 1064.017  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  539383347.666 ± 13072410.368  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  334561350.970 ± 347556.389  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      63248.819   ± 3234.654  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  112822662.231 ± 4078244.671  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   58477012.021 ± 174300.034  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      55664.718   ± 2250.587  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6177.333    ± 237.289  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6621.847    ± 115.825  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6333.171    ± 111.159  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       3889.372    ± 675.797  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1063.312     ± 33.832  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       4095.355    ± 226.817  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        911.834     ± 44.336  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       4932.103   ± 1487.739  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      11912.991    ± 226.912  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4456.579     ± 60.630  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2795.904    ± 219.697  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4307.652    ± 157.969  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      30641.480   ± 1082.799  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      30344.868    ± 725.130  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     476185.589   ± 4789.552  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     477673.584   ± 5341.006  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     488556.998   ± 7351.804  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     498288.974   ± 3126.868  ops/s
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
