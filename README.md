# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-08T04:15:44Z
- **Commit:** [`692d41e`](https://github.com/prometheus/client_java/commit/692d41ec32dad3d7793e76870bc4206ea738c1f5)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 7763 64-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 558.80M | ± 10062.46K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 335.01M | ± 318.56K | ops/s |
| prometheusLabelValuesInc | 112.07M | ± 4511.71K | ops/s |
| prometheusLabelValuesIncSingleThread | 58.47M | ± 306.28K | ops/s |
| prometheusInc | 63.96K | ± 1.51K | ops/s |
| prometheusNoLabelsInc | 54.96K | ± 1.32K | ops/s |
| prometheusAdd | 51.16K | ± 880.14 | ops/s |
| codahaleIncNoLabels | 48.11K | ± 1.65K | ops/s |
| openTelemetryBoundInc | 37.71K | ± 371.03 | ops/s |
| openTelemetryBoundAdd | 32.22K | ± 434.73 | ops/s |
| openTelemetryInc | 22.95K | ± 414.94 | ops/s |
| openTelemetryIncNoLabels | 22.03K | ± 1.70K | ops/s |
| openTelemetryAdd | 19.26K | ± 286.18 | ops/s |
| simpleclientInc | 6.48K | ± 127.54 | ops/s |
| simpleclientAdd | 6.43K | ± 79.14 | ops/s |
| simpleclientNoLabelsInc | 6.32K | ± 99.01 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 11.93K | ± 178.09 | ops/s |
| prometheusClassic | 6.87K | ± 206.57 | ops/s |
| prometheusClassicSingleThread | 4.52K | ± 14.54 | ops/s |
| simpleclient | 4.48K | ± 63.26 | ops/s |
| openTelemetryClassic | 3.99K | ± 269.79 | ops/s |
| openTelemetryBoundClassic | 3.39K | ± 540.97 | ops/s |
| prometheusNative | 2.90K | ± 230.16 | ops/s |
| openTelemetryBoundExponential | 1.10K | ± 17.28 | ops/s |
| openTelemetryExponential | 1.03K | ± 51.59 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| openMetricsWriteToNull | 30.39K | ± 946.69 | ops/s |
| prometheusWriteToNull | 30.34K | ± 523.32 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 516.19K | ± 3.93K | ops/s |
| prometheusWriteToByteArray | 502.57K | ± 1.93K | ops/s |
| openMetricsWriteToNull | 499.52K | ± 10.28K | ops/s |
| openMetricsWriteToByteArray | 496.54K | ± 6.37K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.020 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.049 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.029 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.025 | — | — |
| CounterBenchmark.openTelemetryInc | 0.041 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.043 | — | — |
| CounterBenchmark.prometheusAdd | 0.072 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.058 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.067 | — | — |
| CounterBenchmark.simpleclientAdd | 0.146 | — | — |
| CounterBenchmark.simpleclientInc | 0.145 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.148 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.281 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.856 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.237 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.916 | — | — |
| HistogramBenchmark.prometheusClassic | 0.536 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.679 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.643 | — | — |
| HistogramBenchmark.prometheusNative | 417713.289 | — | — |
| HistogramBenchmark.simpleclient | 0.209 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.116 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.116 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18469.335 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.668 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      48110.995   ± 1647.771  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      19261.714    ± 286.184  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      32222.507    ± 434.728  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      37713.633    ± 371.034  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      22952.930    ± 414.944  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      22028.688   ± 1698.049  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      51156.349    ± 880.141  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  558798164.393 ± 10062455.508  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  335008633.151 ± 318561.288  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      63959.870   ± 1505.400  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  112067073.936 ± 4511705.318  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   58473062.412 ± 306283.797  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      54961.452   ± 1320.605  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6431.009     ± 79.142  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6478.413    ± 127.536  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6315.464     ± 99.009  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       3385.436    ± 540.971  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1098.497     ± 17.279  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       3992.361    ± 269.786  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15       1027.812     ± 51.592  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       6865.128    ± 206.572  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      11934.515    ± 178.091  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4519.853     ± 14.539  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2902.151    ± 230.158  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4482.373     ± 63.261  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      30389.909    ± 946.693  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      30338.927    ± 523.315  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     496538.577   ± 6369.374  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     499515.190  ± 10283.362  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     502565.063   ± 1930.255  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     516194.012   ± 3926.202  ops/s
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
