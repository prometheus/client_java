# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2027-01-01T04:13:47Z
- **Commit:** [`1d2b279`](https://github.com/prometheus/client_java/commit/1d2b279ffff01c0b309d04fffa19cbe84794cb37)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V74 80-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 686.07M | ± 20649.18K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 370.64M | ± 614.00K | ops/s |
| prometheusLabelValuesInc | 140.34M | ± 1241.69K | ops/s |
| prometheusLabelValuesIncSingleThread | 68.13M | ± 197.99K | ops/s |
| prometheusInc | 77.04K | ± 1.47K | ops/s |
| prometheusNoLabelsInc | 68.88K | ± 269.07 | ops/s |
| prometheusAdd | 62.85K | ± 814.58 | ops/s |
| codahaleIncNoLabels | 56.70K | ± 199.87 | ops/s |
| openTelemetryBoundInc | 44.64K | ± 341.17 | ops/s |
| openTelemetryBoundAdd | 38.88K | ± 438.65 | ops/s |
| openTelemetryInc | 27.39K | ± 423.55 | ops/s |
| openTelemetryIncNoLabels | 26.24K | ± 454.25 | ops/s |
| openTelemetryAdd | 22.48K | ± 1.24K | ops/s |
| simpleclientInc | 7.78K | ± 103.49 | ops/s |
| simpleclientNoLabelsInc | 7.72K | ± 225.73 | ops/s |
| simpleclientAdd | 7.41K | ± 362.80 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 17.45K | ± 123.68 | ops/s |
| prometheusClassic | 7.34K | ± 2.12K | ops/s |
| prometheusClassicSingleThread | 7.19K | ± 332.51 | ops/s |
| openTelemetryClassic | 6.36K | ± 869.56 | ops/s |
| simpleclient | 5.75K | ± 70.29 | ops/s |
| openTelemetryBoundClassic | 5.02K | ± 492.23 | ops/s |
| prometheusNative | 3.88K | ± 63.15 | ops/s |
| openTelemetryBoundExponential | 951.56 | ± 47.08 | ops/s |
| openTelemetryExponential | 888.33 | ± 42.99 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 40.52K | ± 461.24 | ops/s |
| openMetricsWriteToNull | 40.39K | ± 145.00 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 788.45K | ± 9.81K | ops/s |
| prometheusWriteToByteArray | 749.01K | ± 9.24K | ops/s |
| openMetricsWriteToNull | 730.41K | ± 8.59K | ops/s |
| openMetricsWriteToByteArray | 701.72K | ± 12.81K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.017 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.042 | — | — |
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
| CounterBenchmark.prometheusNoLabelsInc | 0.054 | — | — |
| CounterBenchmark.simpleclientAdd | 0.128 | — | — |
| CounterBenchmark.simpleclientInc | 0.121 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.122 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.190 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.994 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.151 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.067 | — | — |
| HistogramBenchmark.prometheusClassic | 0.544 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.470 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.407 | — | — |
| HistogramBenchmark.prometheusNative | 417712.962 | — | — |
| HistogramBenchmark.simpleclient | 0.165 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.087 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.087 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18504.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.668 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      56697.081    ± 199.875  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      22478.473   ± 1240.756  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      38875.186    ± 438.649  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      44642.149    ± 341.170  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      27387.474    ± 423.550  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      26243.393    ± 454.245  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      62851.890    ± 814.577  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  686065641.059 ± 20649180.287  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  370636556.055 ± 614003.053  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      77038.821   ± 1472.598  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  140338904.748 ± 1241686.460  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   68128022.322 ± 197991.720  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      68875.518    ± 269.072  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       7407.458    ± 362.796  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7778.839    ± 103.489  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7721.731    ± 225.730  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       5023.243    ± 492.231  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        951.557     ± 47.081  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       6359.667    ± 869.559  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        888.333     ± 42.987  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       7341.764   ± 2115.848  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      17452.825    ± 123.681  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       7186.534    ± 332.506  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       3879.571     ± 63.152  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5751.383     ± 70.292  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      40386.602    ± 145.002  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      40524.930    ± 461.245  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     701716.966  ± 12814.610  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     730407.992   ± 8594.112  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     749007.397   ± 9244.209  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     788454.969   ± 9812.169  ops/s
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
