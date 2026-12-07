# Prometheus Java Client Benchmarks

## Run Information

- **Date:** 2026-12-07T04:16:09Z
- **Commit:** [`692d41e`](https://github.com/prometheus/client_java/commit/692d41ec32dad3d7793e76870bc4206ea738c1f5)
- **JDK:** 25.0.5 (OpenJDK 64-Bit Server VM)
- **Benchmark config:** 3 fork(s), 3 warmup, 5 measurement, 1/4 threads
- **Hardware:** AMD EPYC 9V74 80-Core Processor, 4 cores, 16 GB RAM
- **OS:** Linux 7.0.0-1020-azure

## Results for PR head

### CounterBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusCachedLabelValuesInc | 659.86M | ± 18278.29K | ops/s |
| prometheusCachedLabelValuesIncSingleThread | 370.13M | ± 495.76K | ops/s |
| prometheusLabelValuesInc | 137.94M | ± 5601.83K | ops/s |
| prometheusLabelValuesIncSingleThread | 68.13M | ± 201.84K | ops/s |
| prometheusInc | 77.45K | ± 1.28K | ops/s |
| prometheusNoLabelsInc | 66.38K | ± 655.55 | ops/s |
| prometheusAdd | 62.06K | ± 471.07 | ops/s |
| codahaleIncNoLabels | 56.56K | ± 193.97 | ops/s |
| openTelemetryBoundInc | 44.98K | ± 492.65 | ops/s |
| openTelemetryBoundAdd | 39.43K | ± 65.73 | ops/s |
| openTelemetryInc | 27.69K | ± 181.91 | ops/s |
| openTelemetryIncNoLabels | 27.18K | ± 844.16 | ops/s |
| openTelemetryAdd | 24.57K | ± 443.58 | ops/s |
| simpleclientInc | 7.84K | ± 138.26 | ops/s |
| simpleclientNoLabelsInc | 7.56K | ± 33.01 | ops/s |
| simpleclientAdd | 7.26K | ± 391.84 | ops/s |

### HistogramBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusClassicPerThread | 17.45K | ± 63.21 | ops/s |
| prometheusClassic | 7.33K | ± 864.95 | ops/s |
| prometheusClassicSingleThread | 7.20K | ± 27.29 | ops/s |
| simpleclient | 5.71K | ± 77.58 | ops/s |
| openTelemetryClassic | 5.35K | ± 385.28 | ops/s |
| openTelemetryBoundClassic | 4.10K | ± 964.38 | ops/s |
| prometheusNative | 3.73K | ± 178.94 | ops/s |
| openTelemetryBoundExponential | 947.13 | ± 9.91 | ops/s |
| openTelemetryExponential | 850.70 | ± 41.33 | ops/s |

### HistogramTextFormatBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 40.27K | ± 549.10 | ops/s |
| openMetricsWriteToNull | 40.15K | ± 250.52 | ops/s |

### TextFormatUtilBenchmark

| Benchmark | Score | Error | Units |
|:----------|------:|------:|:------|
| prometheusWriteToNull | 764.61K | ± 13.01K | ops/s |
| prometheusWriteToByteArray | 745.97K | ± 8.39K | ops/s |
| openMetricsWriteToNull | 724.50K | ± 3.42K | ops/s |
| openMetricsWriteToByteArray | 715.90K | ± 5.32K | ops/s |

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
| CounterBenchmark.openTelemetryIncNoLabels | 0.035 | — | — |
| CounterBenchmark.prometheusAdd | 0.060 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesInc | 0.000 | — | — |
| CounterBenchmark.prometheusCachedLabelValuesIncSingleThread | 0.000 | — | — |
| CounterBenchmark.prometheusInc | 0.048 | — | — |
| CounterBenchmark.prometheusLabelValuesInc | 48.000 | — | — |
| CounterBenchmark.prometheusLabelValuesIncSingleThread | 48.000 | — | — |
| CounterBenchmark.prometheusNoLabelsInc | 0.056 | — | — |
| CounterBenchmark.simpleclientAdd | 0.130 | — | — |
| CounterBenchmark.simpleclientInc | 0.120 | — | — |
| CounterBenchmark.simpleclientNoLabelsInc | 0.124 | — | — |
| HistogramBenchmark.openTelemetryBoundClassic | 0.242 | — | — |
| HistogramBenchmark.openTelemetryBoundExponential | 0.997 | — | — |
| HistogramBenchmark.openTelemetryClassic | 0.177 | — | — |
| HistogramBenchmark.openTelemetryExponential | 1.114 | — | — |
| HistogramBenchmark.prometheusClassic | 0.509 | — | — |
| HistogramBenchmark.prometheusClassicPerThread | 0.464 | — | — |
| HistogramBenchmark.prometheusClassicSingleThread | 0.406 | — | — |
| HistogramBenchmark.prometheusNative | 417712.996 | — | — |
| HistogramBenchmark.simpleclient | 0.164 | — | — |
| HistogramTextFormatBenchmark.openMetricsWriteToNull | 43648.088 | — | — |
| HistogramTextFormatBenchmark.prometheusWriteToNull | 43648.088 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToByteArray | 18424.001 | — | — |
| TextFormatUtilBenchmark.openMetricsWriteToNull | 18424.001 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToByteArray | 18485.334 | — | — |
| TextFormatUtilBenchmark.prometheusWriteToNull | 18466.668 | — | — |

### Raw Results

```text
Benchmark                                            Mode  Cnt          Score        Error  Units
CounterBenchmark.codahaleIncNoLabels                thrpt   15      56557.077    ± 193.968  ops/s
CounterBenchmark.openTelemetryAdd                   thrpt   15      24567.201    ± 443.575  ops/s
CounterBenchmark.openTelemetryBoundAdd              thrpt   15      39428.160     ± 65.733  ops/s
CounterBenchmark.openTelemetryBoundInc              thrpt   15      44983.182    ± 492.647  ops/s
CounterBenchmark.openTelemetryInc                   thrpt   15      27693.959    ± 181.907  ops/s
CounterBenchmark.openTelemetryIncNoLabels           thrpt   15      27176.888    ± 844.160  ops/s
CounterBenchmark.prometheusAdd                      thrpt   15      62061.409    ± 471.073  ops/s
CounterBenchmark.prometheusCachedLabelValuesInc     thrpt   15  659861717.591 ± 18278287.357  ops/s
CounterBenchmark.prometheusCachedLabelValuesIncSingleThread  thrpt   15  370131372.045 ± 495758.827  ops/s
CounterBenchmark.prometheusInc                      thrpt   15      77446.667   ± 1284.051  ops/s
CounterBenchmark.prometheusLabelValuesInc           thrpt   15  137940781.535 ± 5601828.287  ops/s
CounterBenchmark.prometheusLabelValuesIncSingleThread  thrpt   15   68126364.717 ± 201838.972  ops/s
CounterBenchmark.prometheusNoLabelsInc              thrpt   15      66383.949    ± 655.550  ops/s
CounterBenchmark.simpleclientAdd                    thrpt   15       7260.715    ± 391.844  ops/s
CounterBenchmark.simpleclientInc                    thrpt   15       7836.587    ± 138.258  ops/s
CounterBenchmark.simpleclientNoLabelsInc            thrpt   15       7562.962     ± 33.011  ops/s
HistogramBenchmark.openTelemetryBoundClassic        thrpt   15       4098.446    ± 964.380  ops/s
HistogramBenchmark.openTelemetryBoundExponential    thrpt   15        947.134      ± 9.911  ops/s
HistogramBenchmark.openTelemetryClassic             thrpt   15       5353.035    ± 385.281  ops/s
HistogramBenchmark.openTelemetryExponential         thrpt   15        850.701     ± 41.325  ops/s
HistogramBenchmark.prometheusClassic                thrpt   15       7334.111    ± 864.949  ops/s
HistogramBenchmark.prometheusClassicPerThread       thrpt   15      17454.596     ± 63.210  ops/s
HistogramBenchmark.prometheusClassicSingleThread    thrpt   15       7195.029     ± 27.293  ops/s
HistogramBenchmark.prometheusNative                 thrpt   15       3729.036    ± 178.941  ops/s
HistogramBenchmark.simpleclient                     thrpt   15       5714.441     ± 77.577  ops/s
HistogramTextFormatBenchmark.openMetricsWriteToNull  thrpt   15      40148.396    ± 250.517  ops/s
HistogramTextFormatBenchmark.prometheusWriteToNull  thrpt   15      40271.591    ± 549.098  ops/s
TextFormatUtilBenchmark.openMetricsWriteToByteArray  thrpt   15     715901.134   ± 5319.275  ops/s
TextFormatUtilBenchmark.openMetricsWriteToNull      thrpt   15     724503.845   ± 3418.734  ops/s
TextFormatUtilBenchmark.prometheusWriteToByteArray  thrpt   15     745970.748   ± 8387.391  ops/s
TextFormatUtilBenchmark.prometheusWriteToNull       thrpt   15     764605.248  ± 13005.489  ops/s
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
