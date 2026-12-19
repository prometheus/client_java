package io.prometheus.metrics.expositionformats;

import static org.assertj.core.api.Assertions.assertThat;

import com.google.protobuf.TextFormat;
import io.prometheus.metrics.config.EscapingScheme;
import io.prometheus.metrics.expositionformats.generated.Metrics;
import io.prometheus.metrics.expositionformats.internal.PrometheusProtobufWriterImpl;
import io.prometheus.metrics.expositionformats.internal.ProtobufUtil;
import io.prometheus.metrics.model.snapshots.HistogramSnapshot;
import io.prometheus.metrics.model.snapshots.Labels;
import io.prometheus.metrics.model.snapshots.MetricSnapshot;
import io.prometheus.metrics.model.snapshots.MetricSnapshots;
import io.prometheus.metrics.model.snapshots.NativeHistogramBuckets;
import io.prometheus.metrics.model.snapshots.StateSetSnapshot;
import org.junit.jupiter.api.Test;

@SuppressWarnings("NonCanonicalType")
class ProtobufExpositionFormatsTest extends ExpositionFormatsTest {

  @Override
  protected void assertPrometheusProtobuf(String expected, MetricSnapshot snapshot) {
    PrometheusProtobufWriterImpl writer = new PrometheusProtobufWriterImpl();
    Metrics.MetricFamily protobufData =
        writer.convert(snapshot, EscapingScheme.UNDERSCORE_ESCAPING);
    String actual = ProtobufUtil.shortDebugString(protobufData);
    assertThat(actual).isEqualTo(expected);
  }

  @Test
  void testNativeHistogramDebugString() {
    HistogramSnapshot histogram =
        HistogramSnapshot.builder()
            .name("request_latency_seconds")
            .help("request latency")
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .sum(0.123)
                    .nativeSchema(5)
                    .nativeZeroThreshold(2.938735877055719E-39)
                    .nativeZeroCount(0)
                    .nativeBucketsForPositiveValues(
                        NativeHistogramBuckets.builder().bucket(-96, 1).build())
                    .build())
            .build();

    PrometheusProtobufWriterImpl writer = new PrometheusProtobufWriterImpl();
    Metrics.MetricFamily protobufData =
        writer.convert(histogram, EscapingScheme.UNDERSCORE_ESCAPING);

    assertThat(
            writer.toDebugString(MetricSnapshots.of(histogram), EscapingScheme.UNDERSCORE_ESCAPING))
        .isEqualTo(TextFormat.printer().printToString(protobufData));
  }

  @Test
  void testStateSetUtf8LabelNameMatchesMetricFamilyName() {
    StateSetSnapshot stateSet =
        StateSetSnapshot.builder()
            .name("my.application.state")
            .help("My application state")
            .dataPoint(
                StateSetSnapshot.StateSetDataPointSnapshot.builder()
                    .labels(Labels.of("data.center", "us east"))
                    .state("feature.enabled", true)
                    .state("is.alpha.version", false)
                    .build())
            .build();

    PrometheusProtobufWriterImpl writer = new PrometheusProtobufWriterImpl();
    Metrics.MetricFamily protobufData = writer.convert(stateSet, EscapingScheme.ALLOW_UTF8);

    assertThat(ProtobufUtil.shortDebugString(protobufData))
        .isEqualTo(
            "name: \"my.application.state\" "
                + "help: \"My application state\" "
                + "type: GAUGE "
                + "metric { "
                + "label { name: \"data.center\" value: \"us east\" } "
                + "label { name: \"my.application.state\" value: \"feature.enabled\" } "
                + "gauge { value: 1.0 } "
                + "} metric { "
                + "label { name: \"data.center\" value: \"us east\" } "
                + "label { name: \"my.application.state\" value: \"is.alpha.version\" } "
                + "gauge { value: 0.0 } "
                + "}");
  }
}
