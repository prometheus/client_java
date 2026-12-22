# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-22T04:13:02Z
- **Commit:** [`2e480b5`](https://github.com/prometheus/client_java/commit/2e480b51e6a13f543e858a10d84d89578782583e)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V45 96-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1024-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 652.03M | ± 12339.31K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 206.42M | ± 1631.04K | ops/s |
| prometheusLabelValuesInc | 196.25M | ± 1976.80K | ops/s |
| prometheusLabelValuesIncSingleThread | 91.91M | ± 865.50K | ops/s |
| prometheusInc | 63.97K | ± 357.84 | ops/s |
| prometheusNoLabelsInc | 63.91K | ± 1.32K | ops/s |
| codahaleIncNoLabels | 59.66K | ± 3.26K | ops/s |
| prometheusAdd | 55.19K | ± 1.94K | ops/s |
| openTelemetryBoundInc | 50.71K | ± 341.88 | ops/s |
| openTelemetryBoundAdd | 45.63K | ± 441.11 | ops/s |
| openTelemetryIncNoLabels | 33.14K | ± 355.30 | ops/s |
| openTelemetryInc | 31.08K | ± 2.44K | ops/s |
| openTelemetryAdd | 27.96K | ± 1.12K | ops/s |
| simpleclientInc | 10.47K | ± 96.20 | ops/s |
| simpleclientNoLabelsInc | 10.41K | ± 74.95 | ops/s |
| simpleclientAdd | 9.90K | ± 276.59 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 14.51K | ± 112.07 | ops/s |
| prometheusClassic | 9.92K | ± 1.12K | ops/s |
| simpleclient | 6.82K | ± 311.29 | ops/s |
| openTelemetryClassic | 5.12K | ± 327.42 | ops/s |
| prometheusNative | 4.63K | ± 364.72 | ops/s |
| prometheusClassicSingleThread | 4.26K | ± 29.86 | ops/s |
| openTelemetryBoundClassic | 4.00K | ± 431.73 | ops/s |
| openTelemetryBoundExponential | 1.03K | ± 14.35 | ops/s |
| openTelemetryExponential | 980.73 | ± 51.57 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 34.60K | ± 525.07 | ops/s |
| openMetricsWriteToNull | 33.69K | ± 729.82 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 816.08K | ± 72.73K | ops/s |
| prometheusWriteToByteArray | 779.35K | ± 54.89K | ops/s |
| openMetricsWriteToNull | 721.57K | ± 28.53K | ops/s |
| openMetricsWriteToByteArray | 688.22K | ± 23.17K | ops/s |

## Allocation per operation

JMH GC profiler `gc.alloc.rate.norm`, in bytes per benchmark operation (lower is better).
Delta is PR minus base, shown only for matching benchmark configurations. Values are descriptive, not statistical regression verdicts; — means unavailable or not comparable. Each benchmark defines its own operation.

| Benchmark | PR B/op | Base B/op | Delta B/op |
|:----------|--------:|----------:|-----------:|
| CounterBenchmark.codahaleIncNoLabels | 0.016 | — | — |
| CounterBenchmark.openTelemetryAdd | 0.034 | — | — |
| CounterBenchmark.openTelemetryBoundAdd | 0.021 | — | — |
| CounterBenchmark.openTelemetryBoundInc | 0.019 | — | — |
| CounterBenchmark.openTelemetryInc | 0.030 | — | — |
| CounterBenchmark.openTelemetryIncNoLabels | 0.028 | — | — |
| CounterBenchmark.prometheusAdd | 0.067 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.058 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.058 | — | — |
| CounterBenchmark.simpleclientAdd | 0.096 | — | — |
| CounterBenchmark.simpleclientInc | 0.090 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.090 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.240 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.916 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.187 | — | — |
| HistogramBenchmark.openTelemetryExponential | 0.965 | — | — |
| HistogramBenchmark.prometheusClassic | 0.377 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.552 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.657 | — | — |
| HistogramBenchmark.prometheusNative | 417712.845 | — | — |
| HistogramBenchmark.simpleclient | 0.140 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.105 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.102 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.334 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18485.334 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      59656.198   ± 3263.289  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      27958.554   ± 1121.696  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      45632.739    ± 441.113  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      50713.922    ± 341.879  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      31080.495   ± 2441.792  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      33136.306    ± 355.303  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      55191.025   ± 1944.530  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  652032004.051 ± 12339312.142  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  206416983.359 ± 1631038.538  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      63965.846    ± 357.841  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  196248305.695 ± 1976796.492  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   91912267.479 ± 865503.125  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      63905.857   ± 1321.922  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       9897.462    ± 276.589  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15      10466.047     ± 96.200  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15      10412.478     ± 74.952  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       4004.257    ± 431.730  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15       1033.995     ± 14.347  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       5115.375    ± 327.419  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        980.735     ± 51.574  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       9916.294   ± 1120.260  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      14507.612    ± 112.070  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       4264.941     ± 29.859  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       4625.991    ± 364.717  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       6821.165    ± 311.295  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      33693.098    ± 729.823  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      34601.538    ± 525.075  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     688219.798  ± 23169.645  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     721570.949  ± 28529.991  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     779354.641  ± 54892.762  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     816082.367  ± 72729.964  ops/s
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
