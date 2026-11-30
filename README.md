# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-11-30T04:16:40Z
- **Commit:** [`2272f18`](https://github.com/prometheus/client_java/commit/2272f18aeb1dbf446e488cf4803766e7dca74122)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 7763 64-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 544.02M | ± 9566.23K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 334.80M | ± 407.59K | ops/s |
| prometheusLabelValuesInc | 115.41M | ± 1988.70K | ops/s |
| prometheusLabelValuesIncSingleThread | 58.28M | ± 153.23K | ops/s |
| prometheusInc | 64.98K | ± 1.95K | ops/s |
| prometheusNoLabelsInc | 56.81K | ± 1.02K | ops/s |
| codahaleIncNoLabels | 49.79K | ± 947.17 | ops/s |
| prometheusAdd | 49.60K | ± 2.27K | ops/s |
| openTelemetryBoundInc | 37.63K | ± 591.13 | ops/s |
| openTelemetryBoundAdd | 32.24K | ± 464.80 | ops/s |
| openTelemetryIncNoLabels | 23.33K | ± 1.29K | ops/s |
| openTelemetryInc | 23.12K | ± 330.60 | ops/s |
| openTelemetryAdd | 19.41K | ± 283.68 | ops/s |
| simpleclientInc | 6.57K | ± 110.53 | ops/s |
| simpleclientNoLabelsInc | 6.39K | ± 157.11 | ops/s |
| simpleclientAdd | 6.23K | ± 316.44 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 12.03K | ± 165.69 | ops/s |
| prometheusClassic | 6.94K | ± 2.25K | ops/s |
| openTelemetryClassic | 4.65K | ± 882.03 | ops/s |
| prometheusClassicSingleThread | 4.50K | ± 11.23 | ops/s |
| simpleclient | 4.43K | ± 64.97 | ops/s |
| openTelemetryBoundClassic | 3.44K | ± 507.31 | ops/s |
| prometheusNative | 2.85K | ± 302.88 | ops/s |
| openTelemetryBoundExponential | 977.91 | ± 128.53 | ops/s |
| openTelemetryExponential | 935.48 | ± 46.58 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 29.56K | ± 1.22K | ops/s |
| openMetricsWriteToNull | 29.48K | ± 81.86 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 509.42K | ± 7.76K | ops/s |
| prometheusWriteToByteArray | 489.60K | ± 7.52K | ops/s |
| openMetricsWriteToNull | 483.45K | ± 20.24K | ops/s |
| openMetricsWriteToByteArray | 450.90K | ± 18.72K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.019 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.048 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.029 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.025 | — | — |
| CounterBenchmark.openTelemetryInc | 0.040 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.040 | — | — |
| CounterBenchmark.prometheusAdd | 0.074 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.057 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.065 | — | — |
| CounterBenchmark.simpleclientAdd | 0.150 | — | — |
| CounterBenchmark.simpleclientInc | 0.144 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.146 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.279 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.977 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.209 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.008 | — | — |
| HistogramBenchmark.prometheusClassic | 0.581 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.670 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.647 | — | — |
| HistogramBenchmark.prometheusNative | 417713.320 | — | — |
| HistogramBenchmark.simpleclient | 0.214 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.120 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.119 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.002 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.335 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18477.335 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      49786.211    ± 947.173  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      19409.632    ± 283.683  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      32239.084    ± 464.801  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      37631.174    ± 591.135  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      23115.178    ± 330.600  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      23327.912   ± 1286.374  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      49598.850   ± 2274.999  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  544024355.183 ± 9566231.901  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  334797962.807 ± 407587.462  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      64983.489   ± 1945.066  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  115407465.401 ± 1988701.834  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   58277743.319 ± 153226.479  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      56809.200   ± 1017.876  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       6233.963    ± 316.436  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       6565.805    ± 110.530  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       6388.714    ± 157.110  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       3439.966    ± 507.314  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        977.915    ± 128.531  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       4646.768    ± 882.031  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        935.482     ± 46.579  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       6935.671   ± 2253.789  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      12026.250    ± 165.689  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4504.494     ± 11.230  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       2847.502    ± 302.876  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       4433.551     ± 64.966  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      29477.612     ± 81.857  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      29555.694   ± 1217.837  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     450899.820  ± 18721.921  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     483452.728  ± 20236.284  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     489604.986   ± 7518.657  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     509417.324   ± 7755.064  ops/s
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
