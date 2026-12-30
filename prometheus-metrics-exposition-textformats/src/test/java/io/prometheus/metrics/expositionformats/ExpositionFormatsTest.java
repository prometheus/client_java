package io.prometheus.metrics.expositionformats;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.prometheus.metrics.config.EscapingScheme;
import io.prometheus.metrics.config.OpenMetrics2Properties;
import io.prometheus.metrics.config.PrometheusProperties;
import io.prometheus.metrics.model.snapshots.ClassicHistogramBuckets;
import io.prometheus.metrics.model.snapshots.CounterSnapshot;
import io.prometheus.metrics.model.snapshots.CounterSnapshot.CounterDataPointSnapshot;
import io.prometheus.metrics.model.snapshots.Exemplar;
import io.prometheus.metrics.model.snapshots.Exemplars;
import io.prometheus.metrics.model.snapshots.GaugeSnapshot;
import io.prometheus.metrics.model.snapshots.GaugeSnapshot.GaugeDataPointSnapshot;
import io.prometheus.metrics.model.snapshots.HistogramSnapshot;
import io.prometheus.metrics.model.snapshots.InfoSnapshot;
import io.prometheus.metrics.model.snapshots.Labels;
import io.prometheus.metrics.model.snapshots.MetricSnapshot;
import io.prometheus.metrics.model.snapshots.MetricSnapshots;
import io.prometheus.metrics.model.snapshots.NativeHistogramBuckets;
import io.prometheus.metrics.model.snapshots.PrometheusNaming;
import io.prometheus.metrics.model.snapshots.Quantiles;
import io.prometheus.metrics.model.snapshots.StateSetSnapshot;
import io.prometheus.metrics.model.snapshots.SummarySnapshot;
import io.prometheus.metrics.model.snapshots.SummarySnapshot.SummaryDataPointSnapshot;
import io.prometheus.metrics.model.snapshots.Unit;
import io.prometheus.metrics.model.snapshots.UnknownSnapshot;
import io.prometheus.metrics.model.snapshots.UnknownSnapshot.UnknownDataPointSnapshot;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ExpositionFormatsTest {

  private final String exemplar1String =
      "{env=\"prod\",span_id=\"12345\",trace_id=\"abcde\"} 1.7 1672850685.829";
  private final String exemplar2String =
      "{env=\"dev\",span_id=\"23456\",trace_id=\"bcdef\"} 2.4 1672850685.830";
  private final String exemplarWithDotsString =
      "{some_exemplar_key=\"some value\"} 3.0 1690298864.383";

  private final String exemplar1protoString =
      "exemplar { "
          + "label { name: \"env\" value: \"prod\" } "
          + "label { name: \"span_id\" value: \"12345\" } "
          + "label { name: \"trace_id\" value: \"abcde\" } "
          + "value: 1.7 "
          + "timestamp { seconds: 1672850685 nanos: 829000000 } }";

  private final String exemplar2protoString =
      "exemplar { "
          + "label { name: \"env\" value: \"dev\" } "
          + "label { name: \"span_id\" value: \"23456\" } "
          + "label { name: \"trace_id\" value: \"bcdef\" } "
          + "value: 2.4 "
          + "timestamp { seconds: 1672850685 nanos: 830000000 } }";

  private final String nativeExemplars1and2protoString =
      "exemplars { "
          + "label { name: \"env\" value: \"prod\" } "
          + "label { name: \"span_id\" value: \"12345\" } "
          + "label { name: \"trace_id\" value: \"abcde\" } "
          + "value: 1.7 "
          + "timestamp { seconds: 1672850685 nanos: 829000000 } } "
          + "exemplars { "
          + "label { name: \"env\" value: \"dev\" } "
          + "label { name: \"span_id\" value: \"23456\" } "
          + "label { name: \"trace_id\" value: \"bcdef\" } "
          + "value: 2.4 "
          + "timestamp { seconds: 1672850685 nanos: 830000000 } } ";

  private final String exemplarWithDotsProtoString =
      "exemplar { "
          + "label { name: \"some_exemplar_key\" value: \"some value\" } "
          + "value: 3.0 "
          + "timestamp { seconds: 1690298864 nanos: 383000000 } }";

  private final String createdTimestamp1s = "1672850385.800";
  private final long createdTimestamp1 = (long) (1000 * Double.parseDouble(createdTimestamp1s));
  private final String createdTimestamp2s = "1672850285.000";
  private final long createdTimestamp2 = (long) (1000 * Double.parseDouble(createdTimestamp2s));
  private final String scrapeTimestamp1s = "1672850685.829";
  private final long scrapeTimestamp1 = (long) (1000 * Double.parseDouble(scrapeTimestamp1s));
  private final String scrapeTimestamp2s = "1672850585.820";
  private final long scrapeTimestamp2 = (long) (1000 * Double.parseDouble(scrapeTimestamp2s));

  private final Exemplar exemplar1 =
      Exemplar.builder()
          .spanId("12345")
          .traceId("abcde")
          .labels(Labels.of("env", "prod"))
          .value(1.7)
          .timestampMillis(1672850685829L)
          .build();

  private final Exemplar exemplar2 =
      Exemplar.builder()
          .spanId("23456")
          .traceId("bcdef")
          .labels(Labels.of("env", "dev"))
          .value(2.4)
          .timestampMillis(1672850685830L)
          .build();

  private final Exemplar exemplarWithDots =
      Exemplar.builder()
          .labels(Labels.of("some.exemplar.key", "some value"))
          .value(3.0)
          .timestampMillis(1690298864383L)
          .build();

  @Test
  void init() {
    ExpositionFormats formats = ExpositionFormats.init();
    assertThat(formats.findWriter("application/openmetrics-text")).isNotNull();
    assertThat(formats.findWriter("application/vnd.google.protobuf")).isNotNull();
    assertThat(formats.findWriter("text/plain")).isNotNull();
    assertThat(formats.getOpenMetricsTextFormatWriter()).isNotNull();
    assertThat(formats.getPrometheusProtobufWriter()).isNotNull();
    assertThat(formats.getPrometheusTextFormatWriter()).isNotNull();
    assertThat(formats.getOpenMetrics2TextFormatWriter()).isNotNull();
  }

  @Test
  void testOM2DisabledByDefault() {
    ExpositionFormats formats = ExpositionFormats.init();
    ExpositionFormatWriter writer = formats.findWriter("application/openmetrics-text");
    assertThat(writer).isInstanceOf(OpenMetricsTextFormatWriter.class);
  }

  @Test
  void testOM2EnabledOnly() {
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(OpenMetrics2Properties.builder().enabled(true).build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer = formats.findWriter("application/openmetrics-text");
    assertThat(writer).isInstanceOf(OpenMetrics2TextFormatWriter.class);
  }

  @Test
  void testOM2NotEnabledByFeatureFlagAlone() {
    // Feature flags without enabled=true should not activate the OM2 writer
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(
                OpenMetrics2Properties.builder().contentNegotiation(true).build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer = formats.findWriter("application/openmetrics-text");
    assertThat(writer).isInstanceOf(OpenMetricsTextFormatWriter.class);
  }

  @Test
  void testOM2EnabledWithFeatureFlags() {
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(
                OpenMetrics2Properties.builder()
                    .enabled(true)
                    .contentNegotiation(true)
                    .compositeValues(true)
                    .nativeHistograms(true)
                    .build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer =
        formats.findWriter("application/openmetrics-text; version=2.0.0");
    assertThat(writer).isInstanceOf(OpenMetrics2TextFormatWriter.class);
  }

  @Test
  void testOM2ContentNegotiationWithNativeHistogramOutput() throws IOException {
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(
                OpenMetrics2Properties.builder()
                    .enabled(true)
                    .contentNegotiation(true)
                    .nativeHistograms(true)
                    .build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer =
        formats.findWriter("application/openmetrics-text; version=2.0.0");

    ByteArrayOutputStream out = new ByteArrayOutputStream();
    writer.write(
        out,
        MetricSnapshots.of(
            HistogramSnapshot.builder()
                .name("latency_seconds")
                .dataPoint(
                    HistogramSnapshot.HistogramDataPointSnapshot.builder()
                        .sum(1.5)
                        .nativeSchema(5)
                        .nativeZeroCount(1)
                        .nativeBucketsForPositiveValues(
                            NativeHistogramBuckets.builder().bucket(2, 3).build())
                        .build())
                .build()),
        EscapingScheme.ALLOW_UTF8);

    assertThat(writer).isInstanceOf(OpenMetrics2TextFormatWriter.class);
    assertThat(out.toString(UTF_8))
        .isEqualTo(
            "# TYPE latency_seconds histogram\n"
                + "latency_seconds {count:4,sum:1.5,schema:5,zero_threshold:0.0,zero_count:1,"
                + "positive_spans:[2:1],positive_buckets:[3]}\n"
                + "# EOF\n");
  }

  @Test
  void testProtobufWriterTakesPrecedence() {
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(OpenMetrics2Properties.builder().enabled(true).build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer =
        formats.findWriter(
            "application/vnd.google.protobuf; proto=io.prometheus.client.MetricFamily");
    // Protobuf writer should take precedence even when OM2 is enabled
    assertThat(writer).isInstanceOf(PrometheusProtobufWriter.class);
  }

  @Test
  void testOM2ContentNegotiationWithVersion2() {
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(
                OpenMetrics2Properties.builder().enabled(true).contentNegotiation(true).build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer =
        formats.findWriter("application/openmetrics-text; version=2.0.0");
    assertThat(writer).isInstanceOf(OpenMetrics2TextFormatWriter.class);
  }

  @Test
  void testOM2ContentNegotiationWithVersion1() {
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(
                OpenMetrics2Properties.builder().enabled(true).contentNegotiation(true).build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer =
        formats.findWriter("application/openmetrics-text; version=1.0.0");
    assertThat(writer).isInstanceOf(OpenMetricsTextFormatWriter.class);
  }

  @Test
  void testOM2ContentNegotiationWithNoVersion() {
    // When contentNegotiation=true and Accept header has no version, use OM1 writer
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(
                OpenMetrics2Properties.builder().enabled(true).contentNegotiation(true).build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer = formats.findWriter("application/openmetrics-text");
    assertThat(writer).isInstanceOf(OpenMetricsTextFormatWriter.class);
  }

  @Test
  void testOM2ContentNegotiationDisabled() {
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(
                OpenMetrics2Properties.builder().enabled(true).contentNegotiation(false).build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer1 = formats.findWriter("application/openmetrics-text");
    ExpositionFormatWriter writer2 =
        formats.findWriter("application/openmetrics-text; version=1.0.0");
    ExpositionFormatWriter writer3 =
        formats.findWriter("application/openmetrics-text; version=2.0.0");
    assertThat(writer1).isInstanceOf(OpenMetrics2TextFormatWriter.class);
    assertThat(writer2).isInstanceOf(OpenMetrics2TextFormatWriter.class);
    assertThat(writer3).isInstanceOf(OpenMetrics2TextFormatWriter.class);
  }

  @ParameterizedTest
  @CsvSource({
    "allow-utf-8, ALLOW_UTF8",
    "underscores, UNDERSCORE_ESCAPING",
    "dots, DOTS_ESCAPING",
    "values, VALUE_ENCODING_ESCAPING"
  })
  void testNegotiatedWriterBindsEscapingScheme(String escaping, EscapingScheme expected)
      throws IOException {
    ExpositionFormats formats = ExpositionFormats.init();
    ExpositionFormatWriter cachedWriter = formats.findWriter("text/plain");
    ExpositionFormatWriterWithEscaping negotiated =
        formats.findWriterWithEscaping("text/plain; escaping=" + escaping);
    MetricSnapshots snapshots =
        MetricSnapshots.of(
            GaugeSnapshot.builder()
                .name("legacy.name")
                .dataPoint(GaugeDataPointSnapshot.builder().value(1).build())
                .build());

    assertThat(negotiated.getEscapingScheme()).isEqualTo(expected);
    assertThat(negotiated.getContentType())
        .isEqualTo(formats.getPrometheusTextFormatWriter().getContentType());
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    negotiated.write(out, snapshots);
    assertThat(out.toString(UTF_8))
        .isEqualTo(formats.getPrometheusTextFormatWriter().toDebugString(snapshots, expected));

    // Negotiation binds a scheme to this wrapper without changing the cached format writer.
    assertThat(formats.findWriterWithEscaping("text/plain").getEscapingScheme())
        .isEqualTo(EscapingScheme.DEFAULT);
    assertThat(formats.findWriter("text/plain")).isSameAs(cachedWriter);
  }

  @Test
  void testNegotiatedEscapingComesFromSelectedMediaType() {
    ExpositionFormats formats = ExpositionFormats.init();

    assertThat(
            formats
                .findWriterWithEscaping(
                    "text/plain; escaping=values, application/openmetrics-text; escaping=dots")
                .getEscapingScheme())
        .isEqualTo(EscapingScheme.DOTS_ESCAPING);
    assertThat(
            formats
                .findWriterWithEscaping(
                    "text/plain; escaping=dots, application/vnd.google.protobuf; "
                        + "proto=io.prometheus.client.MetricFamily; escaping=values")
                .getEscapingScheme())
        .isEqualTo(EscapingScheme.VALUE_ENCODING_ESCAPING);
  }

  @Test
  void testNegotiatedWriterDefaultsForUnknownEscapingAndOpenMetricsVersion() {
    ExpositionFormats formats =
        ExpositionFormats.init(
            PrometheusProperties.builder()
                .openMetrics2Properties(
                    OpenMetrics2Properties.builder().enabled(true).contentNegotiation(true).build())
                .build());

    assertThat(formats.findWriterWithEscaping(null).getEscapingScheme())
        .isEqualTo(EscapingScheme.DEFAULT);
    assertThat(formats.findWriterWithEscaping("text/plain; escaping=unknown").getEscapingScheme())
        .isEqualTo(EscapingScheme.DEFAULT);
    assertThat(
            formats
                .findWriterWithEscaping("application/openmetrics-text; version=2.0.0")
                .getEscapingScheme())
        .isEqualTo(EscapingScheme.ALLOW_UTF8);
    assertThat(
            formats
                .findWriterWithEscaping(
                    "application/openmetrics-text; version=2.0.0; escaping=underscores")
                .getEscapingScheme())
        .isEqualTo(EscapingScheme.UNDERSCORE_ESCAPING);
    assertThat(
            formats
                .findWriterWithEscaping(
                    "application/openmetrics-text; version=2.0.0; escaping=unknown")
                .getEscapingScheme())
        .isEqualTo(EscapingScheme.ALLOW_UTF8);
    assertThat(formats.findWriterWithEscaping("application/openmetrics-text").getEscapingScheme())
        .isEqualTo(EscapingScheme.DEFAULT);
    assertThat(
            formats
                .findWriterWithEscaping("application/openmetrics-text; version=1.0.0")
                .getContentType())
        .isEqualTo(formats.getOpenMetricsTextFormatWriter().getContentType());
  }

  @Test
  void testNegotiatedWriterUsesOpenMetrics2DefaultWhenContentNegotiationIsDisabled() {
    ExpositionFormats formats =
        ExpositionFormats.init(
            PrometheusProperties.builder()
                .openMetrics2Properties(
                    OpenMetrics2Properties.builder()
                        .enabled(true)
                        .contentNegotiation(false)
                        .build())
                .build());

    assertThat(
            formats
                .findWriterWithEscaping("application/openmetrics-text; version=2.0.0")
                .getEscapingScheme())
        .isEqualTo(EscapingScheme.ALLOW_UTF8);
    assertThat(formats.findWriterWithEscaping("application/openmetrics-text").getEscapingScheme())
        .isEqualTo(EscapingScheme.DEFAULT);
    assertThat(
            formats
                .findWriterWithEscaping("application/openmetrics-text; version=1.0.0")
                .getEscapingScheme())
        .isEqualTo(EscapingScheme.DEFAULT);
  }

  @Test
  void testNegotiatedWriterUsesOpenMetrics1WhenOpenMetrics2IsDisabled() {
    ExpositionFormats formats = ExpositionFormats.init();
    ExpositionFormatWriterWithEscaping negotiated =
        formats.findWriterWithEscaping("application/openmetrics-text; version=2.0.0");

    assertThat(negotiated.getContentType())
        .isEqualTo(formats.getOpenMetricsTextFormatWriter().getContentType());
    assertThat(negotiated.getEscapingScheme()).isEqualTo(EscapingScheme.DEFAULT);
  }

  @Test
  void testNegotiatedWriterSelectsProtobuf() {
    ExpositionFormatWriterWithEscaping negotiated =
        ExpositionFormats.init()
            .findWriterWithEscaping(
                "application/vnd.google.protobuf; proto=io.prometheus.client.MetricFamily");
    assertThat(negotiated.getContentType()).contains("application/vnd.google.protobuf");
    assertThat(negotiated.getEscapingScheme()).isEqualTo(EscapingScheme.DEFAULT);
  }

  @Test
  void testNegotiatedDebugStringDelegatesToFormatWriter() {
    ExpositionFormatWriter writer = mock(ExpositionFormatWriter.class);
    when(writer.toDebugString(any(), any())).thenReturn("format-specific debug output");
    MetricSnapshots snapshots = MetricSnapshots.of();
    ExpositionFormatWriterWithEscaping negotiated =
        new ExpositionFormatWriterWithEscaping(writer, EscapingScheme.VALUE_ENCODING_ESCAPING);

    assertThat(negotiated.toDebugString(snapshots)).isEqualTo("format-specific debug output");
    verify(writer).toDebugString(snapshots, EscapingScheme.VALUE_ENCODING_ESCAPING);
  }

  @Test
  void testOM2ContentNegotiationMultiTypeAcceptHeaderWithoutOMVersion() {
    // When the Accept header has multiple media types and only text/plain has a version,
    // the openmetrics type should be treated as having no version (use OM1).
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(
                OpenMetrics2Properties.builder().enabled(true).contentNegotiation(true).build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer =
        formats.findWriter("application/openmetrics-text, text/plain; version=0.0.4");
    assertThat(writer).isInstanceOf(OpenMetricsTextFormatWriter.class);
  }

  @Test
  void testOM2ContentNegotiationMultiTypeAcceptHeaderWithOMVersion() {
    // When the Accept header has multiple media types and openmetrics has version=2.0.0,
    // the OM2 writer should be selected.
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(
                OpenMetrics2Properties.builder().enabled(true).contentNegotiation(true).build())
            .build();
    ExpositionFormats formats = ExpositionFormats.init(props);
    ExpositionFormatWriter writer =
        formats.findWriter(
            "application/openmetrics-text; version=2.0.0, text/plain; version=0.0.4");
    assertThat(writer).isInstanceOf(OpenMetrics2TextFormatWriter.class);
  }

  @Test
  void testCounterComplete() throws IOException {
    String openMetricsText =
        "# TYPE service:time_seconds counter\n"
            + "# UNIT service:time_seconds seconds\n"
            + "# HELP service:time_seconds total time spent serving\n"
            + "service:time_seconds_total{path=\"/hello\",status=\"200\"} 0.8 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "service:time_seconds_created{path=\"/hello\",status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "service:time_seconds_total{path=\"/hello\",status=\"500\"} 0.9 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "service:time_seconds_created{path=\"/hello\",status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String prometheusText =
        "# HELP service:time_seconds_total total time spent serving\n"
            + "# TYPE service:time_seconds_total counter\n"
            + "service:time_seconds_total{path=\"/hello\",status=\"200\"} 0.8 "
            + scrapeTimestamp1s
            + "\n"
            + "service:time_seconds_total{path=\"/hello\",status=\"500\"} 0.9 "
            + scrapeTimestamp2s
            + "\n"
            + "# HELP service:time_seconds_created total time spent serving\n"
            + "# TYPE service:time_seconds_created gauge\n"
            + "service:time_seconds_created{path=\"/hello\",status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "service:time_seconds_created{path=\"/hello\",status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n";
    String openMetricsTextWithoutCreated =
        "# TYPE service:time_seconds counter\n"
            + "# UNIT service:time_seconds seconds\n"
            + "# HELP service:time_seconds total time spent serving\n"
            + "service:time_seconds_total{path=\"/hello\",status=\"200\"} 0.8 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "service:time_seconds_total{path=\"/hello\",status=\"500\"} 0.9 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "# EOF\n";
    String prometheusTextWithoutCreated =
        "# HELP service:time_seconds_total total time spent serving\n"
            + "# TYPE service:time_seconds_total counter\n"
            + "service:time_seconds_total{path=\"/hello\",status=\"200\"} 0.8 "
            + scrapeTimestamp1s
            + "\n"
            + "service:time_seconds_total{path=\"/hello\",status=\"500\"} 0.9 "
            + scrapeTimestamp2s
            + "\n";
    String prometheusProtobuf =
        // @formatter:off
        "name: \"service:time_seconds_total\" "
            + "help: \"total time spent serving\" "
            + "type: COUNTER "
            + "metric { "
            + "label { name: \"path\" value: \"/hello\" } "
            + "label { name: \"status\" value: \"200\" } "
            + "counter { "
            + "value: 0.8 "
            + exemplar1protoString
            + " "
            + "created_timestamp { seconds: 1672850385 nanos: 800000000 } "
            + "} "
            + "timestamp_ms: 1672850685829 "
            + "} "
            + "metric { "
            + "label { name: \"path\" value: \"/hello\" } "
            + "label { name: \"status\" value: \"500\" } "
            + "counter { "
            + "value: 0.9 "
            + exemplar2protoString
            + " "
            + "created_timestamp { seconds: 1672850285 } "
            + "} "
            + "timestamp_ms: 1672850585820 "
            + "}";
    // @formatter:on

    CounterSnapshot counter =
        CounterSnapshot.builder()
            .name("service:time_seconds")
            .help("total time spent serving")
            .unit(Unit.SECONDS)
            .dataPoint(
                CounterDataPointSnapshot.builder()
                    .value(0.8)
                    .labels(Labels.builder().label("path", "/hello").label("status", "200").build())
                    .exemplar(exemplar1)
                    .createdTimestampMillis(createdTimestamp1)
                    .scrapeTimestampMillis(scrapeTimestamp1)
                    .build())
            .dataPoint(
                CounterDataPointSnapshot.builder()
                    .value(0.9)
                    .labels(Labels.builder().label("path", "/hello").label("status", "500").build())
                    .exemplar(exemplar2)
                    .createdTimestampMillis(createdTimestamp2)
                    .scrapeTimestampMillis(scrapeTimestamp2)
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, counter);
    assertPrometheusText(prometheusText, counter);
    assertOpenMetricsTextWithoutCreated(openMetricsTextWithoutCreated, counter);
    assertPrometheusTextWithoutCreated(prometheusTextWithoutCreated, counter);
    assertPrometheusProtobuf(prometheusProtobuf, counter);
  }

  @Test
  void testCounterMinimal() throws IOException {
    String openMetricsText =
        """
        # TYPE my_counter counter
        my_counter_total 1.1
        # EOF
        """;
    String prometheusText =
        """
        # TYPE my_counter_total counter
        my_counter_total 1.1
        """;
    String prometheusProtobuf =
        "name: \"my_counter_total\" type: COUNTER metric { counter { value: 1.1 } }";
    CounterSnapshot counter =
        CounterSnapshot.builder()
            .name("my_counter")
            .dataPoint(CounterDataPointSnapshot.builder().value(1.1).build())
            .build();
    assertOpenMetricsText(openMetricsText, counter);
    assertPrometheusText(prometheusText, counter);
    assertOpenMetricsTextWithoutCreated(openMetricsText, counter);
    assertPrometheusTextWithoutCreated(prometheusText, counter);
    assertPrometheusProtobuf(prometheusProtobuf, counter);
  }

  @Test
  void testCounterWithDots() throws IOException {
    String openMetricsText =
        """
        # TYPE U__my_2e_request_2e_count counter
        U__my_2e_request_2e_count_total{U__http_2e_path="/hello"} 3.0 # {U__some_2e_exemplar_2e_key="some value"} 3.0 1690298864.383
        # EOF
        """;
    String prometheusText =
        """
        # TYPE my_request_count_total counter
        my_request_count_total{http_path="/hello"} 3.0
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"my_request_count_total\" "
            + "type: COUNTER "
            + "metric { "
            + "label { name: \"http_path\" value: \"/hello\" } "
            + "counter { "
            + "value: 3.0 "
            + exemplarWithDotsProtoString
            + " "
            + "} "
            + "}";
    // @formatter:on

    CounterSnapshot counter =
        CounterSnapshot.builder()
            .name("my.request.count")
            .dataPoint(
                CounterDataPointSnapshot.builder()
                    .value(3.0)
                    .labels(Labels.builder().label("http.path", "/hello").build())
                    .exemplar(exemplarWithDots)
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, counter);
    assertPrometheusText(prometheusText, counter);
    assertPrometheusProtobuf(prometheusProtobuf, counter);
  }

  @Test
  void testGaugeComplete() throws IOException {
    String openMetricsText =
        "# TYPE disk_usage_ratio gauge\n"
            + "# UNIT disk_usage_ratio ratio\n"
            + "# HELP disk_usage_ratio percentage used\n"
            + "disk_usage_ratio{device=\"/dev/sda1\"} 0.2 "
            + scrapeTimestamp1s
            + "\n"
            + "disk_usage_ratio{device=\"/dev/sda2\"} 0.7 "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String openMetricsTextWithExemplarsOnAllTimeSeries =
        "# TYPE disk_usage_ratio gauge\n"
            + "# UNIT disk_usage_ratio ratio\n"
            + "# HELP disk_usage_ratio percentage used\n"
            + "disk_usage_ratio{device=\"/dev/sda1\"} 0.2 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "disk_usage_ratio{device=\"/dev/sda2\"} 0.7 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "# EOF\n";
    String prometheusText =
        "# HELP disk_usage_ratio percentage used\n"
            + "# TYPE disk_usage_ratio gauge\n"
            + "disk_usage_ratio{device=\"/dev/sda1\"} 0.2 "
            + scrapeTimestamp1s
            + "\n"
            + "disk_usage_ratio{device=\"/dev/sda2\"} 0.7 "
            + scrapeTimestamp2s
            + "\n";
    String prometheusProtobuf =
        // @formatter:off
        "name: \"disk_usage_ratio\" "
            + "help: \"percentage used\" "
            + "type: GAUGE "
            + "metric { "
            + "label { name: \"device\" value: \"/dev/sda1\" } "
            + "gauge { value: 0.2 } "
            + "timestamp_ms: 1672850685829 "
            + "} metric { "
            + "label { name: \"device\" value: \"/dev/sda2\" } "
            + "gauge { value: 0.7 } "
            + "timestamp_ms: 1672850585820 "
            + "}";
    // @formatter:on
    GaugeSnapshot gauge =
        GaugeSnapshot.builder()
            .name("disk_usage_ratio")
            .help("percentage used")
            .unit(new Unit("ratio"))
            .dataPoint(
                GaugeDataPointSnapshot.builder()
                    .value(0.7)
                    .labels(Labels.builder().label("device", "/dev/sda2").build())
                    .exemplar(exemplar2)
                    .scrapeTimestampMillis(scrapeTimestamp2)
                    .build())
            .dataPoint(
                GaugeDataPointSnapshot.builder()
                    .value(0.2)
                    .labels(Labels.builder().label("device", "/dev/sda1").build())
                    .exemplar(exemplar1)
                    .scrapeTimestampMillis(scrapeTimestamp1)
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, gauge);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsTextWithExemplarsOnAllTimeSeries, gauge);
    assertPrometheusText(prometheusText, gauge);
    assertOpenMetricsTextWithoutCreated(openMetricsText, gauge);
    assertPrometheusTextWithoutCreated(prometheusText, gauge);
    assertPrometheusProtobuf(prometheusProtobuf, gauge);
  }

  @Test
  void testGaugeMinimal() throws IOException {
    String openMetricsText =
        """
        # TYPE temperature_centigrade gauge
        temperature_centigrade 22.3
        # EOF
        """;
    String prometheusText =
        """
        # TYPE temperature_centigrade gauge
        temperature_centigrade 22.3
        """;
    String prometheusProtobuf =
        "name: \"temperature_centigrade\" type: GAUGE metric { gauge { value: 22.3 } }";
    GaugeSnapshot gauge =
        GaugeSnapshot.builder()
            .name("temperature_centigrade")
            .dataPoint(GaugeDataPointSnapshot.builder().value(22.3).build())
            .build();
    assertOpenMetricsText(openMetricsText, gauge);
    assertPrometheusText(prometheusText, gauge);
    assertOpenMetricsTextWithoutCreated(openMetricsText, gauge);
    assertPrometheusTextWithoutCreated(prometheusText, gauge);
    assertPrometheusProtobuf(prometheusProtobuf, gauge);
  }

  @Test
  void testGaugeWithDots() throws IOException {
    String openMetricsText =
        """
        # TYPE U__my_2e_temperature_2e_celsius gauge
        # UNIT U__my_2e_temperature_2e_celsius celsius
        # HELP U__my_2e_temperature_2e_celsius Temperature
        U__my_2e_temperature_2e_celsius{U__location_2e_id="data-center-1"} 23.0
        # EOF
        """;
    String openMetricsTextWithExemplarsOnAllTimeSeries =
        "# TYPE my_temperature_celsius gauge\n"
            + "# UNIT my_temperature_celsius celsius\n"
            + "# HELP my_temperature_celsius Temperature\n"
            + "my_temperature_celsius{location_id=\"data-center-1\"} 23.0 # "
            + exemplarWithDotsString
            + "\n"
            + "# EOF\n";
    String prometheusText =
        """
        # HELP my_temperature_celsius Temperature
        # TYPE my_temperature_celsius gauge
        my_temperature_celsius{location_id="data-center-1"} 23.0
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"my_temperature_celsius\" "
            + "help: \"Temperature\" "
            + "type: GAUGE "
            + "metric { "
            + "label { name: \"location_id\" value: \"data-center-1\" } "
            + "gauge { "
            + "value: 23.0 "
            + "} "
            + "}";
    // @formatter:on

    GaugeSnapshot gauge =
        GaugeSnapshot.builder()
            .name("my.temperature.celsius")
            .help("Temperature")
            .unit(Unit.CELSIUS)
            .dataPoint(
                GaugeDataPointSnapshot.builder()
                    .value(23.0)
                    .labels(Labels.builder().label("location.id", "data-center-1").build())
                    .exemplar(exemplarWithDots)
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, gauge);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsTextWithExemplarsOnAllTimeSeries, gauge);
    assertPrometheusText(prometheusText, gauge);
    assertPrometheusProtobuf(prometheusProtobuf, gauge);
  }

  @Test
  void testGaugeReservedSuffixCompatibilityWithAlternateEscapingSchemes() throws IOException {
    GaugeSnapshot totalGauge =
        GaugeSnapshot.builder()
            .name("legacy.name.total")
            .dataPoint(GaugeDataPointSnapshot.builder().value(6).build())
            .build();
    assertPrometheusText(
        """
        # TYPE legacy_dot_name gauge
        legacy_dot_name 6.0
        """,
        totalGauge,
        EscapingScheme.DOTS_ESCAPING);
    assertPrometheusText(
        """
        # TYPE U__legacy_2e_name gauge
        U__legacy_2e_name 6.0
        """,
        totalGauge,
        EscapingScheme.VALUE_ENCODING_ESCAPING);
  }

  @Test
  void testGaugeReservedSuffixCompatibilityOutsideOpenMetrics() throws IOException {
    GaugeSnapshot createdGauge =
        GaugeSnapshot.builder()
            .name("test3.created")
            .dataPoint(GaugeDataPointSnapshot.builder().value(3).build())
            .build();
    assertOpenMetricsText(
        """
        # TYPE U__test3_2e_created gauge
        U__test3_2e_created 3.0
        # EOF
        """,
        createdGauge);
    assertPrometheusText(
        """
        # TYPE test3 gauge
        test3 3.0
        """,
        createdGauge);
    assertPrometheusTextWithoutCreated(
        """
        # TYPE test3 gauge
        test3 3.0
        """,
        createdGauge);
    assertPrometheusProtobuf(
        "name: \"test3\" type: GAUGE metric { gauge { value: 3.0 } }", createdGauge);

    GaugeSnapshot totalGauge =
        GaugeSnapshot.builder()
            .name("test6.total")
            .dataPoint(GaugeDataPointSnapshot.builder().value(6).build())
            .build();
    assertOpenMetricsText(
        """
        # TYPE U__test6_2e_total gauge
        U__test6_2e_total 6.0
        # EOF
        """,
        totalGauge);
    assertPrometheusText(
        """
        # TYPE test6 gauge
        test6 6.0
        """,
        totalGauge);
    assertPrometheusTextWithoutCreated(
        """
        # TYPE test6 gauge
        test6 6.0
        """,
        totalGauge);
    assertPrometheusProtobuf(
        "name: \"test6\" type: GAUGE metric { gauge { value: 6.0 } }", totalGauge);
  }

  @Test
  void testGaugeUTF8() throws IOException {
    String prometheusText =
        """
        # HELP "gauge.name" gauge\\ndoc\\nstr"ing
        # TYPE "gauge.name" gauge
        {"gauge.name","name.1"="Björn","name*2"="佖佥"} 3.14E42
        {"gauge.name","name.1"="val with\\nnew line","name*2"="val with \\\\backslash and \\"quotes\\""} +Inf
        """;
    GaugeSnapshot gauge =
        GaugeSnapshot.builder()
            .name("gauge.name")
            .help("gauge\ndoc\nstr\"ing")
            .dataPoint(
                GaugeDataPointSnapshot.builder()
                    .value(Double.POSITIVE_INFINITY)
                    .labels(
                        Labels.builder()
                            .label("name.1", "val with\nnew line")
                            .label("name*2", "val with \\backslash and \"quotes\"")
                            .build())
                    .build())
            .dataPoint(
                GaugeDataPointSnapshot.builder()
                    .value(3.14e42)
                    .labels(Labels.builder().label("name.1", "Björn").label("name*2", "佖佥").build())
                    .build())
            .build();
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    getPrometheusWriter(PrometheusTextFormatWriter.builder().setIncludeCreatedTimestamps(true))
        .write(out, MetricSnapshots.of((MetricSnapshot) gauge), EscapingScheme.ALLOW_UTF8);
    assertThat(out).hasToString(prometheusText);
  }

  @Test
  void testSummaryComplete() throws IOException {
    String openMetricsText =
        "# TYPE http_request_duration_seconds summary\n"
            + "# UNIT http_request_duration_seconds seconds\n"
            + "# HELP http_request_duration_seconds request duration\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.5\"} 225.3 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.9\"} 240.7 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.95\"} 245.1 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_count{status=\"200\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_sum{status=\"200\"} 1.2 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_created{status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.5\"} 225.3 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.9\"} 240.7 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.95\"} 245.1 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds_count{status=\"500\"} 7 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds_sum{status=\"500\"} 2.2 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds_created{status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String openMetricsTextWithExemplarsOnAllTimeSeries =
        "# TYPE http_request_duration_seconds summary\n"
            + "# UNIT http_request_duration_seconds seconds\n"
            + "# HELP http_request_duration_seconds request duration\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.5\"} 225.3 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.9\"} 240.7 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.95\"} 245.1 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "http_request_duration_seconds_count{status=\"200\"} 3 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "http_request_duration_seconds_sum{status=\"200\"} 1.2 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_created{status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.5\"} 225.3 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.9\"} 240.7 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.95\"} 245.1 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "http_request_duration_seconds_count{status=\"500\"} 7 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "http_request_duration_seconds_sum{status=\"500\"} 2.2 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds_created{status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String prometheusText =
        "# HELP http_request_duration_seconds request duration\n"
            + "# TYPE http_request_duration_seconds summary\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.5\"} 225.3 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.9\"} 240.7 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.95\"} 245.1 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_count{status=\"200\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_sum{status=\"200\"} 1.2 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.5\"} 225.3 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.9\"} 240.7 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.95\"} 245.1 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds_count{status=\"500\"} 7 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds_sum{status=\"500\"} 2.2 "
            + scrapeTimestamp2s
            + "\n"
            + "# HELP http_request_duration_seconds_created request duration\n"
            + "# TYPE http_request_duration_seconds_created gauge\n"
            + "http_request_duration_seconds_created{status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_created{status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n";
    String openMetricsTextWithoutCreated =
        "# TYPE http_request_duration_seconds summary\n"
            + "# UNIT http_request_duration_seconds seconds\n"
            + "# HELP http_request_duration_seconds request duration\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.5\"} 225.3 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.9\"} 240.7 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.95\"} 245.1 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_count{status=\"200\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_sum{status=\"200\"} 1.2 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.5\"} 225.3 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.9\"} 240.7 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.95\"} 245.1 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds_count{status=\"500\"} 7 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds_sum{status=\"500\"} 2.2 "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String prometheusTextWithoutCreated =
        "# HELP http_request_duration_seconds request duration\n"
            + "# TYPE http_request_duration_seconds summary\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.5\"} 225.3 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.9\"} 240.7 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"200\",quantile=\"0.95\"} 245.1 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_count{status=\"200\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds_sum{status=\"200\"} 1.2 "
            + scrapeTimestamp1s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.5\"} 225.3 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.9\"} 240.7 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds{status=\"500\",quantile=\"0.95\"} 245.1 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds_count{status=\"500\"} 7 "
            + scrapeTimestamp2s
            + "\n"
            + "http_request_duration_seconds_sum{status=\"500\"} 2.2 "
            + scrapeTimestamp2s
            + "\n";
    String prometheusProtobuf =
        // @formatter:off
        "name: \"http_request_duration_seconds\" "
            + "help: \"request duration\" "
            + "type: SUMMARY "
            + "metric { "
            + "label { name: \"status\" value: \"200\" } "
            + "summary { "
            + "sample_count: 3 "
            + "sample_sum: 1.2 "
            + "quantile { quantile: 0.5 value: 225.3 } "
            + "quantile { quantile: 0.9 value: 240.7 } "
            + "quantile { quantile: 0.95 value: 245.1 } "
            + "created_timestamp { seconds: 1672850385 nanos: 800000000 } "
            + "} "
            + "timestamp_ms: 1672850685829 "
            + "} metric { "
            + "label { name: \"status\" value: \"500\" } "
            + "summary { "
            + "sample_count: 7 "
            + "sample_sum: 2.2 "
            + "quantile { quantile: 0.5 value: 225.3 } "
            + "quantile { quantile: 0.9 value: 240.7 } "
            + "quantile { quantile: 0.95 value: 245.1 } "
            + "created_timestamp { seconds: 1672850285 } "
            + "} "
            + "timestamp_ms: 1672850585820 "
            + "}";
    // @formatter:on
    SummarySnapshot summary =
        SummarySnapshot.builder()
            .name("http_request_duration_seconds")
            .help("request duration")
            .unit(Unit.SECONDS)
            .dataPoint(
                SummaryDataPointSnapshot.builder()
                    .count(7)
                    .sum(2.2)
                    .quantiles(
                        Quantiles.builder()
                            .quantile(0.5, 225.3)
                            .quantile(0.9, 240.7)
                            .quantile(0.95, 245.1)
                            .build())
                    .labels(Labels.builder().label("status", "500").build())
                    .exemplars(Exemplars.of(exemplar2))
                    .createdTimestampMillis(createdTimestamp2)
                    .scrapeTimestampMillis(scrapeTimestamp2)
                    .build())
            .dataPoint(
                SummaryDataPointSnapshot.builder()
                    .count(3)
                    .sum(1.2)
                    .quantiles(
                        Quantiles.builder()
                            .quantile(0.5, 225.3)
                            .quantile(0.9, 240.7)
                            .quantile(0.95, 245.1)
                            .build())
                    .labels(Labels.builder().label("status", "200").build())
                    .exemplars(Exemplars.of(exemplar1))
                    .createdTimestampMillis(createdTimestamp1)
                    .scrapeTimestampMillis(scrapeTimestamp1)
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, summary);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsTextWithExemplarsOnAllTimeSeries, summary);
    assertPrometheusText(prometheusText, summary);
    assertOpenMetricsTextWithoutCreated(openMetricsTextWithoutCreated, summary);
    assertPrometheusTextWithoutCreated(prometheusTextWithoutCreated, summary);
    assertPrometheusProtobuf(prometheusProtobuf, summary);
  }

  @Test
  void testSummaryWithoutQuantiles() throws IOException {
    String openMetricsText =
        """
        # TYPE latency_seconds summary
        # UNIT latency_seconds seconds
        # HELP latency_seconds latency
        latency_seconds_count 3
        latency_seconds_sum 1.2
        # EOF
        """;
    String prometheusText =
        """
        # HELP latency_seconds latency
        # TYPE latency_seconds summary
        latency_seconds_count 3
        latency_seconds_sum 1.2
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"latency_seconds\" "
            + "help: \"latency\" "
            + "type: SUMMARY "
            + "metric { "
            + "summary { "
            + "sample_count: 3 "
            + "sample_sum: 1.2 "
            + "} "
            + "}";
    // @formatter:on
    SummarySnapshot summary =
        SummarySnapshot.builder()
            .name("latency_seconds")
            .help("latency")
            .unit(Unit.SECONDS)
            .dataPoint(SummaryDataPointSnapshot.builder().count(3).sum(1.2).build())
            .build();
    assertOpenMetricsText(openMetricsText, summary);
    assertPrometheusText(prometheusText, summary);
    assertOpenMetricsTextWithoutCreated(openMetricsText, summary);
    assertPrometheusTextWithoutCreated(prometheusText, summary);
    assertPrometheusProtobuf(prometheusProtobuf, summary);
  }

  @Test
  void testSummaryNoCountAndSum() throws IOException {
    String openMetricsText =
        """
        # TYPE latency_seconds summary
        latency_seconds{quantile="0.95"} 200.0
        # EOF
        """;
    String prometheusText =
        """
        # TYPE latency_seconds summary
        latency_seconds{quantile="0.95"} 200.0
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"latency_seconds\" "
            + "type: SUMMARY "
            + "metric { "
            + "summary { "
            + "quantile { quantile: 0.95 value: 200.0 } "
            + "} "
            + "}";
    // @formatter:on
    SummarySnapshot summary =
        SummarySnapshot.builder()
            .name("latency_seconds")
            .dataPoint(
                SummaryDataPointSnapshot.builder()
                    .quantiles(Quantiles.builder().quantile(0.95, 200.0).build())
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, summary);
    assertPrometheusText(prometheusText, summary);
    assertOpenMetricsTextWithoutCreated(openMetricsText, summary);
    assertPrometheusTextWithoutCreated(prometheusText, summary);
    assertPrometheusProtobuf(prometheusProtobuf, summary);
  }

  @Test
  void testSummaryJustCount() throws IOException {
    String openMetricsText =
        """
        # TYPE latency_seconds summary
        latency_seconds_count 1
        # EOF
        """;
    String prometheusText =
        """
        # TYPE latency_seconds summary
        latency_seconds_count 1
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"latency_seconds\" "
            + "type: SUMMARY "
            + "metric { "
            + "summary { "
            + "sample_count: 1 "
            + "} "
            + "}";
    // @formatter:on
    SummarySnapshot summary =
        SummarySnapshot.builder()
            .name("latency_seconds")
            .dataPoint(SummaryDataPointSnapshot.builder().count(1).build())
            .build();
    assertOpenMetricsText(openMetricsText, summary);
    assertPrometheusText(prometheusText, summary);
    assertOpenMetricsTextWithoutCreated(openMetricsText, summary);
    assertPrometheusTextWithoutCreated(prometheusText, summary);
    assertPrometheusProtobuf(prometheusProtobuf, summary);
  }

  @Test
  void testSummaryJustSum() throws IOException {
    String openMetricsText =
        """
        # TYPE latency_seconds summary
        latency_seconds_sum 12.3
        # EOF
        """;
    String prometheusText =
        """
        # TYPE latency_seconds summary
        latency_seconds_sum 12.3
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"latency_seconds\" "
            + "type: SUMMARY "
            + "metric { "
            + "summary { "
            + "sample_sum: 12.3 "
            + "} "
            + "}";
    // @formatter:on
    SummarySnapshot summary =
        SummarySnapshot.builder()
            .name("latency_seconds")
            .dataPoint(SummaryDataPointSnapshot.builder().sum(12.3).build())
            .build();
    assertOpenMetricsText(openMetricsText, summary);
    assertPrometheusText(prometheusText, summary);
    assertOpenMetricsTextWithoutCreated(openMetricsText, summary);
    assertPrometheusTextWithoutCreated(prometheusText, summary);
    assertPrometheusProtobuf(prometheusProtobuf, summary);
  }

  @Test
  void testSummaryEmptyData() throws IOException {
    // SummaryData can be present but empty (no count, no sum, no quantiles).
    // This should be treated like no data is present.
    SummarySnapshot summary =
        SummarySnapshot.builder()
            .name("latency_seconds")
            .help("latency")
            .unit(Unit.SECONDS)
            .dataPoint(SummaryDataPointSnapshot.builder().build())
            .build();
    assertOpenMetricsText("# EOF\n", summary);
    assertPrometheusText("", summary);
    assertOpenMetricsTextWithoutCreated("# EOF\n", summary);
    assertPrometheusTextWithoutCreated("", summary);
    assertPrometheusProtobuf("", summary);
  }

  @Test
  void testSummaryEmptyAndNonEmpty() throws IOException {
    String openMetricsText =
        """
        # TYPE latency_seconds summary
        latency_seconds_count{path="/v2"} 2
        latency_seconds_sum{path="/v2"} 10.7
        # EOF
        """;
    String prometheusText =
        """
        # TYPE latency_seconds summary
        latency_seconds_count{path="/v2"} 2
        latency_seconds_sum{path="/v2"} 10.7
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"latency_seconds\" "
            + "type: SUMMARY "
            + "metric { "
            + "label { name: \"path\" value: \"/v2\" } "
            + "summary { "
            + "sample_count: 2 "
            + "sample_sum: 10.7 "
            + "} "
            + "}";
    // @formatter:on
    SummarySnapshot summary =
        SummarySnapshot.builder()
            .name("latency_seconds")
            .dataPoint(SummaryDataPointSnapshot.builder().labels(Labels.of("path", "/v1")).build())
            .dataPoint(
                SummaryDataPointSnapshot.builder()
                    .labels(Labels.of("path", "/v2"))
                    .count(2)
                    .sum(10.7)
                    .build())
            .dataPoint(SummaryDataPointSnapshot.builder().labels(Labels.of("path", "/v3")).build())
            .build();
    assertOpenMetricsText(openMetricsText, summary);
    assertPrometheusText(prometheusText, summary);
    assertOpenMetricsTextWithoutCreated(openMetricsText, summary);
    assertPrometheusTextWithoutCreated(prometheusText, summary);
    assertPrometheusProtobuf(prometheusProtobuf, summary);
  }

  @Test
  void testSummaryWithDots() throws IOException {
    String openMetricsText =
        """
        # TYPE U__my_2e_request_2e_duration_2e_seconds summary
        # UNIT U__my_2e_request_2e_duration_2e_seconds seconds
        # HELP U__my_2e_request_2e_duration_2e_seconds Request duration in seconds
        U__my_2e_request_2e_duration_2e_seconds_count{U__http_2e_path="/hello"} 1
        U__my_2e_request_2e_duration_2e_seconds_sum{U__http_2e_path="/hello"} 0.03
        # EOF
        """;
    String openMetricsTextWithExemplarsOnAllTimeSeries =
        "# TYPE my_request_duration_seconds summary\n"
            + "# UNIT my_request_duration_seconds seconds\n"
            + "# HELP my_request_duration_seconds Request duration in seconds\n"
            + "my_request_duration_seconds_count{http_path=\"/hello\"} 1 # "
            + exemplarWithDotsString
            + "\n"
            + "my_request_duration_seconds_sum{http_path=\"/hello\"} 0.03\n"
            + "# EOF\n";
    String prometheusText =
        """
        # HELP my_request_duration_seconds Request duration in seconds
        # TYPE my_request_duration_seconds summary
        my_request_duration_seconds_count{http_path="/hello"} 1
        my_request_duration_seconds_sum{http_path="/hello"} 0.03
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"my_request_duration_seconds\" "
            + "help: \"Request duration in seconds\" "
            + "type: SUMMARY "
            + "metric { "
            + "label { name: \"http_path\" value: \"/hello\" } "
            + "summary { sample_count: 1 sample_sum: 0.03 } "
            + "}";
    // @formatter:on

    SummarySnapshot summary =
        SummarySnapshot.builder()
            .name("my.request.duration.seconds")
            .help("Request duration in seconds")
            .unit(Unit.SECONDS)
            .dataPoint(
                SummaryDataPointSnapshot.builder()
                    .count(1)
                    .sum(0.03)
                    .labels(Labels.builder().label("http.path", "/hello").build())
                    .exemplars(Exemplars.of(exemplarWithDots))
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, summary);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsTextWithExemplarsOnAllTimeSeries, summary);
    assertPrometheusText(prometheusText, summary);
    assertPrometheusProtobuf(prometheusProtobuf, summary);
  }

  @Test
  void testClassicHistogramComplete() throws Exception {
    String openMetricsText =
        "# TYPE response_size_bytes histogram\n"
            + "# UNIT response_size_bytes bytes\n"
            + "# HELP response_size_bytes help\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"2.2\"} 2 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"+Inf\"} 3 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"200\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_sum{status=\"200\"} 4.1 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_created{status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"1.0\"} 3 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"2.2\"} 5 "
            + scrapeTimestamp2s
            + " # "
            + exemplar1String
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"+Inf\"} 5 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"500\"} 5 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_sum{status=\"500\"} 3.2 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_created{status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String openMetricsTextWithExemplarsOnAllTimeSeries =
        "# TYPE response_size_bytes histogram\n"
            + "# UNIT response_size_bytes bytes\n"
            + "# HELP response_size_bytes help\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"2.2\"} 2 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"+Inf\"} 3 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"200\"} 3 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_sum{status=\"200\"} 4.1 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_created{status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"1.0\"} 3 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"2.2\"} 5 "
            + scrapeTimestamp2s
            + " # "
            + exemplar1String
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"+Inf\"} 5 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"500\"} 5 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_sum{status=\"500\"} 3.2 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_created{status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String prometheusText =
        "# HELP response_size_bytes help\n"
            + "# TYPE response_size_bytes histogram\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"2.2\"} 2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"+Inf\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_count{status=\"200\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_sum{status=\"200\"} 4.1 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"1.0\"} 3 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"2.2\"} 5 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"+Inf\"} 5 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_count{status=\"500\"} 5 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_sum{status=\"500\"} 3.2 "
            + scrapeTimestamp2s
            + "\n"
            + "# HELP response_size_bytes_created help\n"
            + "# TYPE response_size_bytes_created gauge\n"
            + "response_size_bytes_created{status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_created{status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n";
    String openMetricsTextWithoutCreated =
        "# TYPE response_size_bytes histogram\n"
            + "# UNIT response_size_bytes bytes\n"
            + "# HELP response_size_bytes help\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"2.2\"} 2 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"+Inf\"} 3 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"200\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_sum{status=\"200\"} 4.1 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"1.0\"} 3 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"2.2\"} 5 "
            + scrapeTimestamp2s
            + " # "
            + exemplar1String
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"+Inf\"} 5 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"500\"} 5 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_sum{status=\"500\"} 3.2 "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String prometheusTextWithoutCreated =
        "# HELP response_size_bytes help\n"
            + "# TYPE response_size_bytes histogram\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"2.2\"} 2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"+Inf\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_count{status=\"200\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_sum{status=\"200\"} 4.1 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"1.0\"} 3 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"2.2\"} 5 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"+Inf\"} 5 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_count{status=\"500\"} 5 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_sum{status=\"500\"} 3.2 "
            + scrapeTimestamp2s
            + "\n";
    String prometheusProtobuf =
        // @formatter:off
        "name: \"response_size_bytes\" "
            + "help: \"help\" "
            + "type: HISTOGRAM "
            + "metric { "
            + "label { name: \"status\" value: \"200\" } "
            + "timestamp_ms: 1672850685829 "
            + "histogram { "
            + "sample_count: 3 "
            + "sample_sum: 4.1 "
            + "bucket { "
            + "cumulative_count: 2 "
            + "upper_bound: 2.2 "
            + exemplar1protoString
            + " "
            + "} bucket { "
            + "cumulative_count: 3 "
            + "upper_bound: Infinity "
            + exemplar2protoString
            + " "
            + "} "
            + "created_timestamp { seconds: 1672850385 nanos: 800000000 } "
            + "} "
            + "} metric { "
            + "label { name: \"status\" value: \"500\" } "
            + "timestamp_ms: 1672850585820 "
            + "histogram { "
            + "sample_count: 5 "
            + "sample_sum: 3.2 "
            + "bucket { "
            + "cumulative_count: 3 "
            + "upper_bound: 1.0 "
            + "} bucket { "
            + "cumulative_count: 5 "
            + "upper_bound: 2.2 "
            + exemplar1protoString
            + " "
            + "} bucket { "
            + "cumulative_count: 5 "
            + "upper_bound: Infinity "
            + exemplar2protoString
            + " "
            + "} "
            + "created_timestamp { seconds: 1672850285 } "
            + "} "
            + "}";
    // @formatter:on
    HistogramSnapshot histogram =
        HistogramSnapshot.builder()
            .name("response_size_bytes")
            .help("help")
            .unit(Unit.BYTES)
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .sum(3.2)
                    .classicHistogramBuckets(
                        ClassicHistogramBuckets.builder()
                            .bucket(1.0, 3)
                            .bucket(2.2, 2)
                            .bucket(Double.POSITIVE_INFINITY, 0)
                            .build())
                    .labels(Labels.of("status", "500"))
                    .exemplars(Exemplars.of(exemplar1, exemplar2))
                    .createdTimestampMillis(createdTimestamp2)
                    .scrapeTimestampMillis(scrapeTimestamp2)
                    .build())
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .sum(4.1)
                    .classicHistogramBuckets(
                        ClassicHistogramBuckets.builder()
                            .bucket(2.2, 2)
                            .bucket(Double.POSITIVE_INFINITY, 1)
                            .build())
                    .labels(Labels.of("status", "200"))
                    .exemplars(Exemplars.of(exemplar1, exemplar2))
                    .createdTimestampMillis(createdTimestamp1)
                    .scrapeTimestampMillis(scrapeTimestamp1)
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, histogram);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsTextWithExemplarsOnAllTimeSeries, histogram);
    assertPrometheusText(prometheusText, histogram);
    assertOpenMetricsTextWithoutCreated(openMetricsTextWithoutCreated, histogram);
    assertPrometheusTextWithoutCreated(prometheusTextWithoutCreated, histogram);
    assertPrometheusProtobuf(prometheusProtobuf, histogram);
  }

  @Test
  void testClassicHistogramMinimal() throws Exception {
    // In OpenMetrics a histogram can have a _count if and only if it has a _sum.
    // In Prometheus format, a histogram can have a _count without a _sum.
    String openMetricsText =
        """
        # TYPE request_latency_seconds histogram
        request_latency_seconds_bucket{le="+Inf"} 2
        # EOF
        """;
    String prometheusText =
        """
        # TYPE request_latency_seconds histogram
        request_latency_seconds_bucket{le="+Inf"} 2
        request_latency_seconds_count 2
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"request_latency_seconds\" "
            + "type: HISTOGRAM "
            + "metric { "
            + "histogram { "
            + "sample_count: 2 "
            + "bucket { "
            + "cumulative_count: 2 "
            + "upper_bound: Infinity "
            + "} "
            + "} "
            + "}";
    // @formatter:on
    HistogramSnapshot histogram =
        HistogramSnapshot.builder()
            .name("request_latency_seconds")
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .classicHistogramBuckets(
                        ClassicHistogramBuckets.builder()
                            .bucket(Double.POSITIVE_INFINITY, 2)
                            .build())
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, histogram);
    assertPrometheusText(prometheusText, histogram);
    assertOpenMetricsTextWithoutCreated(openMetricsText, histogram);
    assertPrometheusTextWithoutCreated(prometheusText, histogram);
    assertPrometheusProtobuf(prometheusProtobuf, histogram);
  }

  @Test
  void testClassicHistogramMinimalWithDots() throws Exception {
    String openMetricsText =
        """
        # TYPE "request.latency_seconds" histogram
        {"request.latency_seconds_bucket",le="+Inf"} 2
        # EOF
        """;
    String prometheusText =
        """
        # TYPE request_latency_seconds histogram
        request_latency_seconds_bucket{le="+Inf"} 2
        request_latency_seconds_count 2
        """;
    HistogramSnapshot histogram =
        HistogramSnapshot.builder()
            .name("request.latency_seconds")
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .classicHistogramBuckets(
                        ClassicHistogramBuckets.builder()
                            .bucket(Double.POSITIVE_INFINITY, 2)
                            .build())
                    .build())
            .build();
    // test that the name and label are separated with commas
    assertOpenMetricsText(openMetricsText, histogram, EscapingScheme.ALLOW_UTF8);
    assertPrometheusText(prometheusText, histogram);
    assertPrometheusTextWithoutCreated(prometheusText, histogram);
  }

  @Test
  void testClassicHistogramCountAndSum() throws Exception {
    String openMetricsText =
        """
        # TYPE request_latency_seconds histogram
        request_latency_seconds_bucket{le="+Inf"} 2
        request_latency_seconds_count 2
        request_latency_seconds_sum 3.2
        # EOF
        """;
    String prometheusText =
        """
        # TYPE request_latency_seconds histogram
        request_latency_seconds_bucket{le="+Inf"} 2
        request_latency_seconds_count 2
        request_latency_seconds_sum 3.2
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"request_latency_seconds\" "
            + "type: HISTOGRAM "
            + "metric { "
            + "histogram { "
            + "sample_count: 2 "
            + "sample_sum: 3.2 "
            + "bucket { "
            + "cumulative_count: 2 "
            + "upper_bound: Infinity "
            + "} "
            + "} "
            + "}";
    // @formatter:on
    HistogramSnapshot histogram =
        HistogramSnapshot.builder()
            .name("request_latency_seconds")
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .sum(3.2)
                    .classicHistogramBuckets(
                        ClassicHistogramBuckets.builder()
                            .bucket(Double.POSITIVE_INFINITY, 2)
                            .build())
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, histogram);
    assertPrometheusText(prometheusText, histogram);
    assertOpenMetricsTextWithoutCreated(openMetricsText, histogram);
    assertPrometheusTextWithoutCreated(prometheusText, histogram);
    assertPrometheusProtobuf(prometheusProtobuf, histogram);
  }

  @Test
  void testClassicGaugeHistogramComplete() throws IOException {
    String openMetricsText =
        "# TYPE cache_size_bytes gaugehistogram\n"
            + "# UNIT cache_size_bytes bytes\n"
            + "# HELP cache_size_bytes number of bytes in the cache\n"
            + "cache_size_bytes_bucket{db=\"items\",le=\"2.0\"} 3 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "cache_size_bytes_bucket{db=\"items\",le=\"+Inf\"} 4 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "cache_size_bytes_gcount{db=\"items\"} 4 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_gsum{db=\"items\"} 17.0 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_created{db=\"items\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_bucket{db=\"options\",le=\"2.0\"} 4 "
            + scrapeTimestamp2s
            + " # "
            + exemplar1String
            + "\n"
            + "cache_size_bytes_bucket{db=\"options\",le=\"+Inf\"} 4 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "cache_size_bytes_gcount{db=\"options\"} 4 "
            + scrapeTimestamp2s
            + "\n"
            + "cache_size_bytes_gsum{db=\"options\"} 18.0 "
            + scrapeTimestamp2s
            + "\n"
            + "cache_size_bytes_created{db=\"options\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String openMetricsTextWithExemplarsOnAllTimeSeries =
        "# TYPE cache_size_bytes gaugehistogram\n"
            + "# UNIT cache_size_bytes bytes\n"
            + "# HELP cache_size_bytes number of bytes in the cache\n"
            + "cache_size_bytes_bucket{db=\"items\",le=\"2.0\"} 3 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "cache_size_bytes_bucket{db=\"items\",le=\"+Inf\"} 4 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "cache_size_bytes_gcount{db=\"items\"} 4 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "cache_size_bytes_gsum{db=\"items\"} 17.0 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_created{db=\"items\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_bucket{db=\"options\",le=\"2.0\"} 4 "
            + scrapeTimestamp2s
            + " # "
            + exemplar1String
            + "\n"
            + "cache_size_bytes_bucket{db=\"options\",le=\"+Inf\"} 4 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "cache_size_bytes_gcount{db=\"options\"} 4 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "cache_size_bytes_gsum{db=\"options\"} 18.0 "
            + scrapeTimestamp2s
            + "\n"
            + "cache_size_bytes_created{db=\"options\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String prometheusText =
        "# HELP cache_size_bytes number of bytes in the cache\n"
            + "# TYPE cache_size_bytes histogram\n"
            + "cache_size_bytes_bucket{db=\"items\",le=\"2.0\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_bucket{db=\"items\",le=\"+Inf\"} 4 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_bucket{db=\"options\",le=\"2.0\"} 4 "
            + scrapeTimestamp2s
            + "\n"
            + "cache_size_bytes_bucket{db=\"options\",le=\"+Inf\"} 4 "
            + scrapeTimestamp2s
            + "\n"
            + "# HELP cache_size_bytes_gcount number of bytes in the cache\n"
            + "# TYPE cache_size_bytes_gcount gauge\n"
            + "cache_size_bytes_gcount{db=\"items\"} 4 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_gcount{db=\"options\"} 4 "
            + scrapeTimestamp2s
            + "\n"
            + "# HELP cache_size_bytes_gsum number of bytes in the cache\n"
            + "# TYPE cache_size_bytes_gsum gauge\n"
            + "cache_size_bytes_gsum{db=\"items\"} 17.0 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_gsum{db=\"options\"} 18.0 "
            + scrapeTimestamp2s
            + "\n"
            + "# HELP cache_size_bytes_created number of bytes in the cache\n"
            + "# TYPE cache_size_bytes_created gauge\n"
            + "cache_size_bytes_created{db=\"items\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_created{db=\"options\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n";
    String openMetricsTextWithoutCreated =
        "# TYPE cache_size_bytes gaugehistogram\n"
            + "# UNIT cache_size_bytes bytes\n"
            + "# HELP cache_size_bytes number of bytes in the cache\n"
            + "cache_size_bytes_bucket{db=\"items\",le=\"2.0\"} 3 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "cache_size_bytes_bucket{db=\"items\",le=\"+Inf\"} 4 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "cache_size_bytes_gcount{db=\"items\"} 4 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_gsum{db=\"items\"} 17.0 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_bucket{db=\"options\",le=\"2.0\"} 4 "
            + scrapeTimestamp2s
            + " # "
            + exemplar1String
            + "\n"
            + "cache_size_bytes_bucket{db=\"options\",le=\"+Inf\"} 4 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "cache_size_bytes_gcount{db=\"options\"} 4 "
            + scrapeTimestamp2s
            + "\n"
            + "cache_size_bytes_gsum{db=\"options\"} 18.0 "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String prometheusTextWithoutCreated =
        "# HELP cache_size_bytes number of bytes in the cache\n"
            + "# TYPE cache_size_bytes histogram\n"
            + "cache_size_bytes_bucket{db=\"items\",le=\"2.0\"} 3 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_bucket{db=\"items\",le=\"+Inf\"} 4 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_bucket{db=\"options\",le=\"2.0\"} 4 "
            + scrapeTimestamp2s
            + "\n"
            + "cache_size_bytes_bucket{db=\"options\",le=\"+Inf\"} 4 "
            + scrapeTimestamp2s
            + "\n"
            + "# HELP cache_size_bytes_gcount number of bytes in the cache\n"
            + "# TYPE cache_size_bytes_gcount gauge\n"
            + "cache_size_bytes_gcount{db=\"items\"} 4 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_gcount{db=\"options\"} 4 "
            + scrapeTimestamp2s
            + "\n"
            + "# HELP cache_size_bytes_gsum number of bytes in the cache\n"
            + "# TYPE cache_size_bytes_gsum gauge\n"
            + "cache_size_bytes_gsum{db=\"items\"} 17.0 "
            + scrapeTimestamp1s
            + "\n"
            + "cache_size_bytes_gsum{db=\"options\"} 18.0 "
            + scrapeTimestamp2s
            + "\n";
    String prometheusProtobuf =
        // @formatter:off
        "name: \"cache_size_bytes\" "
            + "help: \"number of bytes in the cache\" "
            + "type: GAUGE_HISTOGRAM "
            + "metric { "
            + "label { name: \"db\" value: \"items\" } "
            + "timestamp_ms: 1672850685829 "
            + "histogram { "
            + "sample_count: 4 "
            + "sample_sum: 17.0 "
            + "bucket { "
            + "cumulative_count: 3 "
            + "upper_bound: 2.0 "
            + exemplar1protoString
            + " "
            + "} bucket { "
            + "cumulative_count: 4 "
            + "upper_bound: Infinity "
            + exemplar2protoString
            + " "
            + "} "
            + "created_timestamp { seconds: 1672850385 nanos: 800000000 } "
            + "} "
            + "} metric { "
            + "label { name: \"db\" value: \"options\" } "
            + "timestamp_ms: 1672850585820 "
            + "histogram { "
            + "sample_count: 4 "
            + "sample_sum: 18.0 "
            + "bucket { "
            + "cumulative_count: 4 "
            + "upper_bound: 2.0 "
            + exemplar1protoString
            + " "
            + "} bucket { "
            + "cumulative_count: 4 "
            + "upper_bound: Infinity "
            + exemplar2protoString
            + " "
            + "} "
            + "created_timestamp { seconds: 1672850285 } "
            + "} "
            + "}";
    // @formatter:on
    HistogramSnapshot gaugeHistogram =
        HistogramSnapshot.builder()
            .gaugeHistogram(true)
            .name("cache_size_bytes")
            .help("number of bytes in the cache")
            .unit(Unit.BYTES)
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .sum(17)
                    .classicHistogramBuckets(
                        ClassicHistogramBuckets.builder()
                            .bucket(2.0, 3)
                            .bucket(Double.POSITIVE_INFINITY, 1)
                            .build())
                    .labels(Labels.of("db", "items"))
                    .exemplars(Exemplars.of(exemplar1, exemplar2))
                    .createdTimestampMillis(createdTimestamp1)
                    .scrapeTimestampMillis(scrapeTimestamp1)
                    .build())
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .sum(18)
                    .classicHistogramBuckets(
                        ClassicHistogramBuckets.builder()
                            .bucket(2.0, 4)
                            .bucket(Double.POSITIVE_INFINITY, 0)
                            .build())
                    .labels(Labels.of("db", "options"))
                    .exemplars(Exemplars.of(exemplar1, exemplar2))
                    .createdTimestampMillis(createdTimestamp2)
                    .scrapeTimestampMillis(scrapeTimestamp2)
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, gaugeHistogram);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsTextWithExemplarsOnAllTimeSeries, gaugeHistogram);
    assertPrometheusText(prometheusText, gaugeHistogram);
    assertOpenMetricsTextWithoutCreated(openMetricsTextWithoutCreated, gaugeHistogram);
    assertPrometheusTextWithoutCreated(prometheusTextWithoutCreated, gaugeHistogram);
    assertPrometheusProtobuf(prometheusProtobuf, gaugeHistogram);
  }

  @Test
  void testClassicGaugeHistogramMinimal() throws IOException {
    // In OpenMetrics a histogram can have a _count if and only if it has a _sum.
    // In Prometheus format, a histogram can have a _count without a _sum.
    String openMetricsText =
        """
        # TYPE queue_size_bytes gaugehistogram
        queue_size_bytes_bucket{le="+Inf"} 130
        # EOF
        """;
    String prometheusText =
        """
        # TYPE queue_size_bytes histogram
        queue_size_bytes_bucket{le="+Inf"} 130
        # TYPE queue_size_bytes_gcount gauge
        queue_size_bytes_gcount 130
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"queue_size_bytes\" "
            + "type: GAUGE_HISTOGRAM "
            + "metric { "
            + "histogram { "
            + "sample_count: 130 "
            + "bucket { "
            + "cumulative_count: 130 "
            + "upper_bound: Infinity "
            + "} "
            + "} "
            + "}";
    // @formatter:on
    HistogramSnapshot gaugeHistogram =
        HistogramSnapshot.builder()
            .gaugeHistogram(true)
            .name("queue_size_bytes")
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .classicHistogramBuckets(
                        ClassicHistogramBuckets.builder()
                            .bucket(Double.POSITIVE_INFINITY, 130)
                            .build())
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, gaugeHistogram);
    assertPrometheusText(prometheusText, gaugeHistogram);
    assertOpenMetricsTextWithoutCreated(openMetricsText, gaugeHistogram);
    assertPrometheusTextWithoutCreated(prometheusText, gaugeHistogram);
    assertPrometheusProtobuf(prometheusProtobuf, gaugeHistogram);
  }

  @Test
  void testClassicGaugeHistogramCountAndSum() throws IOException {
    String openMetricsText =
        """
        # TYPE queue_size_bytes gaugehistogram
        queue_size_bytes_bucket{le="+Inf"} 130
        queue_size_bytes_gcount 130
        queue_size_bytes_gsum 27000.0
        # EOF
        """;
    String prometheusText =
        """
        # TYPE queue_size_bytes histogram
        queue_size_bytes_bucket{le="+Inf"} 130
        # TYPE queue_size_bytes_gcount gauge
        queue_size_bytes_gcount 130
        # TYPE queue_size_bytes_gsum gauge
        queue_size_bytes_gsum 27000.0
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"queue_size_bytes\" "
            + "type: GAUGE_HISTOGRAM "
            + "metric { "
            + "histogram { "
            + "sample_count: 130 "
            + "sample_sum: 27000.0 "
            + "bucket { "
            + "cumulative_count: 130 "
            + "upper_bound: Infinity "
            + "} "
            + "} "
            + "}";
    // @formatter:on
    HistogramSnapshot gaugeHistogram =
        HistogramSnapshot.builder()
            .gaugeHistogram(true)
            .name("queue_size_bytes")
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .sum(27000)
                    .classicHistogramBuckets(
                        ClassicHistogramBuckets.builder()
                            .bucket(Double.POSITIVE_INFINITY, 130)
                            .build())
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, gaugeHistogram);
    assertPrometheusText(prometheusText, gaugeHistogram);
    assertOpenMetricsTextWithoutCreated(openMetricsText, gaugeHistogram);
    assertPrometheusTextWithoutCreated(prometheusText, gaugeHistogram);
    assertPrometheusProtobuf(prometheusProtobuf, gaugeHistogram);
  }

  @Test
  void testClassicHistogramWithDots() throws IOException {
    String openMetricsText =
        """
        # TYPE U__my_2e_request_2e_duration_2e_seconds histogram
        # UNIT U__my_2e_request_2e_duration_2e_seconds seconds
        # HELP U__my_2e_request_2e_duration_2e_seconds Request duration in seconds
        U__my_2e_request_2e_duration_2e_seconds_bucket{U__http_2e_path="/hello",le="+Inf"} 130 # {U__some_2e_exemplar_2e_key="some value"} 3.0 1690298864.383
        U__my_2e_request_2e_duration_2e_seconds_count{U__http_2e_path="/hello"} 130
        U__my_2e_request_2e_duration_2e_seconds_sum{U__http_2e_path="/hello"} 0.01
        # EOF
        """;
    String openMetricsTextWithExemplarsOnAllTimeSeries =
        "# TYPE my_request_duration_seconds histogram\n"
            + "# UNIT my_request_duration_seconds seconds\n"
            + "# HELP my_request_duration_seconds Request duration in seconds\n"
            + "my_request_duration_seconds_bucket{http_path=\"/hello\",le=\"+Inf\"} 130 # "
            + exemplarWithDotsString
            + "\n"
            + "my_request_duration_seconds_count{http_path=\"/hello\"} 130 # "
            + exemplarWithDotsString
            + "\n"
            + "my_request_duration_seconds_sum{http_path=\"/hello\"} 0.01\n"
            + "# EOF\n";
    String prometheusText =
        """
        # HELP my_request_duration_seconds Request duration in seconds
        # TYPE my_request_duration_seconds histogram
        my_request_duration_seconds_bucket{http_path="/hello",le="+Inf"} 130
        my_request_duration_seconds_count{http_path="/hello"} 130
        my_request_duration_seconds_sum{http_path="/hello"} 0.01
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"my_request_duration_seconds\" "
            + "help: \"Request duration in seconds\" "
            + "type: HISTOGRAM "
            + "metric { "
            + "label { name: \"http_path\" value: \"/hello\" } "
            + "histogram { "
            + "sample_count: 130 "
            + "sample_sum: 0.01 "
            + "bucket { cumulative_count: 130 upper_bound: Infinity "
            + exemplarWithDotsProtoString
            + " } "
            + "} "
            + "}";
    // @formatter:on

    HistogramSnapshot histogram =
        HistogramSnapshot.builder()
            .name("my.request.duration.seconds")
            .help("Request duration in seconds")
            .unit(Unit.SECONDS)
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .sum(0.01)
                    .labels(Labels.builder().label("http.path", "/hello").build())
                    .classicHistogramBuckets(
                        ClassicHistogramBuckets.builder()
                            .bucket(Double.POSITIVE_INFINITY, 130)
                            .build())
                    .exemplars(Exemplars.of(exemplarWithDots))
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, histogram);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsTextWithExemplarsOnAllTimeSeries, histogram);
    assertPrometheusText(prometheusText, histogram);
    assertPrometheusProtobuf(prometheusProtobuf, histogram);
  }

  @Test
  void testNativeHistogramComplete() throws IOException {
    String openMetricsText =
        "# TYPE response_size_bytes histogram\n"
            + "# UNIT response_size_bytes bytes\n"
            + "# HELP response_size_bytes help\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"+Inf\"} 2 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"200\"} 2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_sum{status=\"200\"} 4.2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_created{status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"+Inf\"} 55 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"500\"} 55 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_sum{status=\"500\"} 3.2 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_created{status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String openMetricsTextWithExemplarsOnAllTimeSeries =
        "# TYPE response_size_bytes histogram\n"
            + "# UNIT response_size_bytes bytes\n"
            + "# HELP response_size_bytes help\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"+Inf\"} 2 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"200\"} 2 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_sum{status=\"200\"} 4.2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_created{status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"+Inf\"} 55 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"500\"} 55 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_sum{status=\"500\"} 3.2 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_created{status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String prometheusText =
        "# HELP response_size_bytes help\n"
            + "# TYPE response_size_bytes histogram\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"+Inf\"} 2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_count{status=\"200\"} 2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_sum{status=\"200\"} 4.2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"+Inf\"} 55 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_count{status=\"500\"} 55 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_sum{status=\"500\"} 3.2 "
            + scrapeTimestamp2s
            + "\n"
            + "# HELP response_size_bytes_created help\n"
            + "# TYPE response_size_bytes_created gauge\n"
            + "response_size_bytes_created{status=\"200\"} "
            + createdTimestamp1s
            + " "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_created{status=\"500\"} "
            + createdTimestamp2s
            + " "
            + scrapeTimestamp2s
            + "\n";
    String openMetricsTextWithoutCreated =
        "# TYPE response_size_bytes histogram\n"
            + "# UNIT response_size_bytes bytes\n"
            + "# HELP response_size_bytes help\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"+Inf\"} 2 "
            + scrapeTimestamp1s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"200\"} 2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_sum{status=\"200\"} 4.2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"+Inf\"} 55 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "response_size_bytes_count{status=\"500\"} 55 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_sum{status=\"500\"} 3.2 "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String prometheusTextWithoutCreated =
        "# HELP response_size_bytes help\n"
            + "# TYPE response_size_bytes histogram\n"
            + "response_size_bytes_bucket{status=\"200\",le=\"+Inf\"} 2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_count{status=\"200\"} 2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_sum{status=\"200\"} 4.2 "
            + scrapeTimestamp1s
            + "\n"
            + "response_size_bytes_bucket{status=\"500\",le=\"+Inf\"} 55 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_count{status=\"500\"} 55 "
            + scrapeTimestamp2s
            + "\n"
            + "response_size_bytes_sum{status=\"500\"} 3.2 "
            + scrapeTimestamp2s
            + "\n";
    String prometheusProtobuf =
        // @formatter:off
        "name: \"response_size_bytes\" "
            + "help: \"help\" "
            + "type: HISTOGRAM "
            + "metric { "
            + "label { name: \"status\" value: \"200\" } "
            + "timestamp_ms: 1672850685829 "
            + "histogram { "
            + "sample_count: 2 "
            + "sample_sum: 4.2 "
            + "bucket { cumulative_count: 2 upper_bound: Infinity "
            + exemplar2protoString
            + " } "
            + "schema: 5 "
            + "zero_threshold: 0.0 "
            + "zero_count: 0 "
            + "positive_span { offset: 0 length: 1 } "
            + "positive_delta: 2 "
            + "created_timestamp { seconds: 1672850385 nanos: 800000000 } "
            + nativeExemplars1and2protoString
            + "} "
            + "} metric { "
            + "label { name: \"status\" value: \"500\" } "
            + "timestamp_ms: 1672850585820 "
            + "histogram { "
            + "sample_count: 55 "
            + // bucket counts + zero count
            "sample_sum: 3.2 "
            + "bucket { cumulative_count: 55 upper_bound: Infinity "
            + exemplar2protoString
            + " } "
            + "schema: 5 "
            + "zero_threshold: 0.0 "
            + "zero_count: 1 "
            + "negative_span { offset: 0 length: 1 } "
            + "negative_span { offset: 9 length: 1 } "
            + "negative_delta: 1 "
            + "negative_delta: -1 "
            + // span with count 0
            "positive_span { offset: 2 length: 3 } "
            + // span with 3 buckets (indexes 2-4)
            "positive_span { offset: 7 length: 1 } "
            + // span with 1 bucket (index 12)
            "positive_span { offset: 9 length: 4 } "
            + // span with gap of size 1 (indexes 22-25)
            "positive_span { offset: 6 length: 5 } "
            + // span with gap of size 2 (indexes 32-36)
            "positive_span { offset: 4 length: 2 } "
            + // span with gap of size 3 part 1 (indexes 41-42)
            "positive_span { offset: 3 length: 2 } "
            + // span with gap of size 3 part 2 (indexes 46-47)
            "positive_delta: 3 "
            + // index 2, count 3
            "positive_delta: 2 "
            + // index 3, count 5
            "positive_delta: -1 "
            + // index 4, count 4
            "positive_delta: 2 "
            + // index 12, count 6
            "positive_delta: -4 "
            + // index 22, count 2
            "positive_delta: -2 "
            + // index 23, gap
            "positive_delta: 1 "
            + // index 24, count 1
            "positive_delta: 2 "
            + // index 25, count 3
            "positive_delta: 1 "
            + // index 32, count 4
            "positive_delta: -1 "
            + // index 33, count 3
            "positive_delta: -3 "
            + // index 34, gap
            "positive_delta: 0 "
            + // index 35, gap
            "positive_delta: 7 "
            + // index 36, count 7
            "positive_delta: -4 "
            + // index 41, count 3
            "positive_delta: 6 "
            + // index 42, count 9
            "positive_delta: -7 "
            + // index 46, count 2
            "positive_delta: -1 "
            + // index 47, count 1
            "created_timestamp { seconds: 1672850285 } "
            + nativeExemplars1and2protoString
            + "} "
            + "}";
    // @formatter:on
    HistogramSnapshot nativeHistogram =
        HistogramSnapshot.builder()
            .name("response_size_bytes")
            .help("help")
            .unit(Unit.BYTES)
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .sum(3.2)
                    .nativeSchema(5)
                    .nativeZeroCount(1)
                    .nativeBucketsForPositiveValues(
                        NativeHistogramBuckets.builder()
                            // span with 3 buckets
                            .bucket(2, 3)
                            .bucket(3, 5)
                            .bucket(4, 4)
                            // span with just 1 bucket
                            .bucket(12, 6)
                            // span with gap of size 1
                            .bucket(22, 2)
                            .bucket(24, 1)
                            .bucket(25, 3)
                            // span with gap of size 2
                            .bucket(32, 4)
                            .bucket(33, 3)
                            .bucket(36, 7)
                            // span with gap of size 3
                            .bucket(41, 3)
                            .bucket(42, 9)
                            .bucket(46, 2)
                            .bucket(47, 1)
                            .build())
                    .nativeBucketsForNegativeValues(
                        NativeHistogramBuckets.builder()
                            .bucket(0, 1)
                            .bucket(10, 0) // bucket with count 0
                            .build())
                    .labels(Labels.of("status", "500"))
                    .exemplars(Exemplars.of(exemplar1, exemplar2))
                    .createdTimestampMillis(createdTimestamp2)
                    .scrapeTimestampMillis(scrapeTimestamp2)
                    .build())
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .sum(4.2)
                    .nativeSchema(5)
                    .nativeBucketsForPositiveValues(
                        NativeHistogramBuckets.builder().bucket(0, 2).build())
                    .labels(Labels.of("status", "200"))
                    .exemplars(Exemplars.of(exemplar1, exemplar2))
                    .createdTimestampMillis(createdTimestamp1)
                    .scrapeTimestampMillis(scrapeTimestamp1)
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, nativeHistogram);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsTextWithExemplarsOnAllTimeSeries, nativeHistogram);
    assertPrometheusText(prometheusText, nativeHistogram);
    assertOpenMetricsTextWithoutCreated(openMetricsTextWithoutCreated, nativeHistogram);
    assertPrometheusTextWithoutCreated(prometheusTextWithoutCreated, nativeHistogram);
    assertPrometheusProtobuf(prometheusProtobuf, nativeHistogram);
  }

  @Test
  void testNativeHistogramMinimal() throws IOException {
    String openMetricsText =
        """
        # TYPE latency_seconds histogram
        latency_seconds_bucket{le="+Inf"} 0
        # EOF
        """;
    String prometheusText =
        """
        # TYPE latency_seconds histogram
        latency_seconds_bucket{le="+Inf"} 0
        latency_seconds_count 0
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"latency_seconds\" "
            + "type: HISTOGRAM "
            + "metric { "
            + "histogram { "
            + "sample_count: 0 "
            + "schema: 5 "
            + "zero_threshold: 0.0 "
            + "zero_count: 0 "
            + "} "
            + "}";
    // @formatter:on
    HistogramSnapshot nativeHistogram =
        HistogramSnapshot.builder()
            .name("latency_seconds")
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder().nativeSchema(5).build())
            .build();
    assertOpenMetricsText(openMetricsText, nativeHistogram);
    assertPrometheusText(prometheusText, nativeHistogram);
    assertPrometheusProtobuf(prometheusProtobuf, nativeHistogram);
  }

  @Test
  void testNativeHistogramWithDots() throws IOException {
    String openMetricsText =
        """
        # TYPE U__my_2e_request_2e_duration_2e_seconds histogram
        # UNIT U__my_2e_request_2e_duration_2e_seconds seconds
        # HELP U__my_2e_request_2e_duration_2e_seconds Request duration in seconds
        U__my_2e_request_2e_duration_2e_seconds_bucket{U__http_2e_path="/hello",le="+Inf"} 4 # {U__some_2e_exemplar_2e_key="some value"} 3.0 1690298864.383
        U__my_2e_request_2e_duration_2e_seconds_count{U__http_2e_path="/hello"} 4
        U__my_2e_request_2e_duration_2e_seconds_sum{U__http_2e_path="/hello"} 3.2
        # EOF
        """;
    String openMetricsTextWithExemplarsOnAllTimeSeries =
        "# TYPE my_request_duration_seconds histogram\n"
            + "# UNIT my_request_duration_seconds seconds\n"
            + "# HELP my_request_duration_seconds Request duration in seconds\n"
            + "my_request_duration_seconds_bucket{http_path=\"/hello\",le=\"+Inf\"} 4 # "
            + exemplarWithDotsString
            + "\n"
            + "my_request_duration_seconds_count{http_path=\"/hello\"} 4 # "
            + exemplarWithDotsString
            + "\n"
            + "my_request_duration_seconds_sum{http_path=\"/hello\"} 3.2\n"
            + "# EOF\n";
    String prometheusText =
        """
        # HELP my_request_duration_seconds Request duration in seconds
        # TYPE my_request_duration_seconds histogram
        my_request_duration_seconds_bucket{http_path="/hello",le="+Inf"} 4
        my_request_duration_seconds_count{http_path="/hello"} 4
        my_request_duration_seconds_sum{http_path="/hello"} 3.2
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"my_request_duration_seconds\" "
            + "help: \"Request duration in seconds\" "
            + "type: HISTOGRAM "
            + "metric { "
            + "label { name: \"http_path\" value: \"/hello\" } "
            + "histogram { "
            + "sample_count: 4 "
            + "sample_sum: 3.2 "
            + "bucket { cumulative_count: 4 upper_bound: Infinity "
            + exemplarWithDotsProtoString
            + " } "
            + "schema: 5 "
            + "zero_threshold: 0.0 "
            + "zero_count: 1 "
            + "positive_span { offset: 2 length: 1 } "
            + "positive_delta: 3 "
            + "exemplars { "
            + "label { name: \"some_exemplar_key\" value: \"some value\" } "
            + "value: 3.0 "
            + "timestamp { seconds: 1690298864 nanos: 383000000 } } "
            + "} "
            + "}";
    // @formatter:on

    HistogramSnapshot histogram =
        HistogramSnapshot.builder()
            .name("my.request.duration.seconds")
            .help("Request duration in seconds")
            .unit(Unit.SECONDS)
            .dataPoint(
                HistogramSnapshot.HistogramDataPointSnapshot.builder()
                    .labels(Labels.builder().label("http.path", "/hello").build())
                    .sum(3.2)
                    .nativeSchema(5)
                    .nativeZeroCount(1)
                    .nativeBucketsForPositiveValues(
                        NativeHistogramBuckets.builder().bucket(2, 3).build())
                    .exemplars(Exemplars.of(exemplarWithDots))
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, histogram);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsTextWithExemplarsOnAllTimeSeries, histogram);
    assertPrometheusText(prometheusText, histogram);
    assertPrometheusProtobuf(prometheusProtobuf, histogram);
  }

  // TODO: Gauge Native Histogram

  @Test
  void testInfo() throws IOException {
    String openMetrics =
        """
        # TYPE version info
        # HELP version version information
        version_info{version="1.2.3"} 1
        # EOF
        """;
    String prometheus =
        """
        # HELP version_info version information
        # TYPE version_info gauge
        version_info{version="1.2.3"} 1
        """;
    InfoSnapshot info =
        InfoSnapshot.builder()
            .name("version")
            .help("version information")
            .dataPoint(
                InfoSnapshot.InfoDataPointSnapshot.builder()
                    .labels(Labels.of("version", "1.2.3"))
                    .build())
            .build();
    assertOpenMetricsText(openMetrics, info);
    assertPrometheusText(prometheus, info);
    assertOpenMetricsTextWithoutCreated(openMetrics, info);
    assertPrometheusTextWithoutCreated(prometheus, info);
  }

  @Test
  void testInfoWithDots() throws IOException {
    String openMetricsText =
        """
        # TYPE U__jvm_2e_status info
        # HELP U__jvm_2e_status JVM status info
        U__jvm_2e_status_info{U__jvm_2e_version="1.2.3"} 1
        # EOF
        """;
    String prometheusText =
        """
        # HELP jvm_status_info JVM status info
        # TYPE jvm_status_info gauge
        jvm_status_info{jvm_version="1.2.3"} 1
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"jvm_status_info\" "
            + "help: \"JVM status info\" "
            + "type: GAUGE "
            + "metric { "
            + "label { name: \"jvm_version\" value: \"1.2.3\" } "
            + "gauge { value: 1.0 } "
            + "}";
    // @formatter:on
    InfoSnapshot info =
        InfoSnapshot.builder()
            .name("jvm.status")
            .help("JVM status info")
            .dataPoint(
                InfoSnapshot.InfoDataPointSnapshot.builder()
                    .labels(Labels.of("jvm.version", "1.2.3"))
                    .build())
            .build();
    assertOpenMetricsText(openMetricsText, info);
    assertPrometheusText(prometheusText, info);
    assertPrometheusProtobuf(prometheusProtobuf, info);
  }

  @Test
  void testStateSetComplete() throws IOException {
    String openMetrics =
        "# TYPE state stateset\n"
            + "# HELP state complete state set example\n"
            + "state{env=\"dev\",state=\"state1\"} 1 "
            + scrapeTimestamp1s
            + "\n"
            + "state{env=\"dev\",state=\"state2\"} 0 "
            + scrapeTimestamp1s
            + "\n"
            + "state{env=\"prod\",state=\"state1\"} 0 "
            + scrapeTimestamp2s
            + "\n"
            + "state{env=\"prod\",state=\"state2\"} 1 "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String prometheus =
        "# HELP state complete state set example\n"
            + "# TYPE state gauge\n"
            + "state{env=\"dev\",state=\"state1\"} 1 "
            + scrapeTimestamp1s
            + "\n"
            + "state{env=\"dev\",state=\"state2\"} 0 "
            + scrapeTimestamp1s
            + "\n"
            + "state{env=\"prod\",state=\"state1\"} 0 "
            + scrapeTimestamp2s
            + "\n"
            + "state{env=\"prod\",state=\"state2\"} 1 "
            + scrapeTimestamp2s
            + "\n";
    StateSetSnapshot stateSet =
        StateSetSnapshot.builder()
            .name("state")
            .help("complete state set example")
            .dataPoint(
                StateSetSnapshot.StateSetDataPointSnapshot.builder()
                    .labels(Labels.of("env", "prod"))
                    .state("state1", false)
                    .state("state2", true)
                    .scrapeTimestampMillis(scrapeTimestamp2)
                    .build())
            .dataPoint(
                StateSetSnapshot.StateSetDataPointSnapshot.builder()
                    .labels(Labels.of("env", "dev"))
                    .state("state2", false)
                    .state("state1", true)
                    .scrapeTimestampMillis(scrapeTimestamp1)
                    .build())
            .build();
    assertOpenMetricsText(openMetrics, stateSet);
    assertPrometheusText(prometheus, stateSet);
    assertOpenMetricsTextWithoutCreated(openMetrics, stateSet);
    assertPrometheusTextWithoutCreated(prometheus, stateSet);
  }

  @Test
  void testStateSetMinimal() throws IOException {
    String openMetrics =
        """
        # TYPE state stateset
        state{state="a"} 1
        state{state="bb"} 0
        # EOF
        """;
    String prometheus =
        """
        # TYPE state gauge
        state{state="a"} 1
        state{state="bb"} 0
        """;
    StateSetSnapshot stateSet =
        StateSetSnapshot.builder()
            .name("state")
            .dataPoint(
                StateSetSnapshot.StateSetDataPointSnapshot.builder()
                    .state("a", true)
                    .state("bb", false)
                    .build())
            .build();
    assertOpenMetricsText(openMetrics, stateSet);
    assertPrometheusText(prometheus, stateSet);
    assertOpenMetricsTextWithoutCreated(openMetrics, stateSet);
    assertPrometheusTextWithoutCreated(prometheus, stateSet);
  }

  @Test
  void testStateSetWithDots() throws IOException {
    String openMetricsText =
        """
        # TYPE U__my_2e_application_2e_state stateset
        # HELP U__my_2e_application_2e_state My application state
        U__my_2e_application_2e_state{U__data_2e_center="us east",U__my_2e_application_2e_state="feature.enabled"} 1
        U__my_2e_application_2e_state{U__data_2e_center="us east",U__my_2e_application_2e_state="is.alpha.version"} 0
        # EOF
        """;
    String prometheusText =
        """
        # HELP my_application_state My application state
        # TYPE my_application_state gauge
        my_application_state{data_center="us east",my_application_state="feature.enabled"} 1
        my_application_state{data_center="us east",my_application_state="is.alpha.version"} 0
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"my_application_state\" "
            + "help: \"My application state\" "
            + "type: GAUGE "
            + "metric { "
            + "label { name: \"data_center\" value: \"us east\" } "
            + "label { name: \"my_application_state\" value: \"feature.enabled\" } "
            + "gauge { value: 1.0 } "
            + "} metric { "
            + "label { name: \"data_center\" value: \"us east\" } "
            + "label { name: \"my_application_state\" value: \"is.alpha.version\" } "
            + "gauge { value: 0.0 } "
            + "}";
    // @formatter:on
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
    assertOpenMetricsText(openMetricsText, stateSet);
    assertPrometheusText(prometheusText, stateSet);
    assertPrometheusProtobuf(prometheusProtobuf, stateSet);
  }

  @Test
  void testUnknownComplete() throws IOException {
    String openMetrics =
        "# TYPE my_special_thing_bytes unknown\n"
            + "# UNIT my_special_thing_bytes bytes\n"
            + "# HELP my_special_thing_bytes help message\n"
            + "my_special_thing_bytes{env=\"dev\"} 0.2 "
            + scrapeTimestamp1s
            + "\n"
            + "my_special_thing_bytes{env=\"prod\"} 0.7 "
            + scrapeTimestamp2s
            + "\n"
            + "# EOF\n";
    String openMetricsWithExemplarsOnAllTimeSeries =
        "# TYPE my_special_thing_bytes unknown\n"
            + "# UNIT my_special_thing_bytes bytes\n"
            + "# HELP my_special_thing_bytes help message\n"
            + "my_special_thing_bytes{env=\"dev\"} 0.2 "
            + scrapeTimestamp1s
            + " # "
            + exemplar1String
            + "\n"
            + "my_special_thing_bytes{env=\"prod\"} 0.7 "
            + scrapeTimestamp2s
            + " # "
            + exemplar2String
            + "\n"
            + "# EOF\n";
    String prometheus =
        "# HELP my_special_thing_bytes help message\n"
            + "# TYPE my_special_thing_bytes untyped\n"
            + "my_special_thing_bytes{env=\"dev\"} 0.2 "
            + scrapeTimestamp1s
            + "\n"
            + "my_special_thing_bytes{env=\"prod\"} 0.7 "
            + scrapeTimestamp2s
            + "\n";
    String prometheusProtobuf =
        // @formatter:off
        "name: \"my_special_thing_bytes\" "
            + "help: \"help message\" "
            + "type: UNTYPED "
            + "metric { "
            + "label { name: \"env\" value: \"dev\" } "
            + "untyped { value: 0.2 } "
            + "timestamp_ms: 1672850685829 "
            + "} metric { "
            + "label { name: \"env\" value: \"prod\" } "
            + "untyped { value: 0.7 } "
            + "timestamp_ms: 1672850585820 "
            + "}";
    // @formatter:on
    UnknownSnapshot unknown =
        UnknownSnapshot.builder()
            .name("my_special_thing_bytes")
            .help("help message")
            .unit(Unit.BYTES)
            .dataPoint(
                UnknownDataPointSnapshot.builder()
                    .value(0.7)
                    .labels(Labels.of("env", "prod"))
                    .exemplar(exemplar2)
                    .scrapeTimestampMillis(scrapeTimestamp2)
                    .build())
            .dataPoint(
                UnknownDataPointSnapshot.builder()
                    .value(0.2)
                    .labels(Labels.of("env", "dev"))
                    .exemplar(exemplar1)
                    .scrapeTimestampMillis(scrapeTimestamp1)
                    .build())
            .build();
    assertOpenMetricsText(openMetrics, unknown);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsWithExemplarsOnAllTimeSeries, unknown);
    assertPrometheusText(prometheus, unknown);
    assertOpenMetricsTextWithoutCreated(openMetrics, unknown);
    assertPrometheusTextWithoutCreated(prometheus, unknown);
    assertPrometheusProtobuf(prometheusProtobuf, unknown);
  }

  @Test
  void testUnknownMinimal() throws IOException {
    String openMetrics =
        """
        # TYPE other unknown
        other 22.3
        # EOF
        """;
    String prometheus =
        """
        # TYPE other untyped
        other 22.3
        """;
    UnknownSnapshot unknown =
        UnknownSnapshot.builder()
            .name("other")
            .dataPoint(UnknownDataPointSnapshot.builder().value(22.3).build())
            .build();
    assertOpenMetricsText(openMetrics, unknown);
    assertPrometheusText(prometheus, unknown);
    assertOpenMetricsTextWithoutCreated(openMetrics, unknown);
    assertPrometheusTextWithoutCreated(prometheus, unknown);
  }

  @Test
  void testUnknownWithDots() throws IOException {
    String openMetrics =
        """
        # TYPE U__some_2e_unknown_2e_metric__bytes unknown
        # UNIT U__some_2e_unknown_2e_metric__bytes bytes
        # HELP U__some_2e_unknown_2e_metric__bytes help message
        U__some_2e_unknown_2e_metric__bytes{U__test_2e_env="7"} 0.7
        # EOF
        """;
    String openMetricsWithExemplarsOnAllTimeSeries =
        "# TYPE some_unknown_metric_bytes unknown\n"
            + "# UNIT some_unknown_metric_bytes bytes\n"
            + "# HELP some_unknown_metric_bytes help message\n"
            + "some_unknown_metric_bytes{test_env=\"7\"} 0.7 # "
            + exemplarWithDotsString
            + "\n"
            + "# EOF\n";
    String prometheus =
        """
        # HELP some_unknown_metric_bytes help message
        # TYPE some_unknown_metric_bytes untyped
        some_unknown_metric_bytes{test_env="7"} 0.7
        """;
    String prometheusProtobuf =
        // @formatter:off
        "name: \"some_unknown_metric_bytes\" "
            + "help: \"help message\" "
            + "type: UNTYPED "
            + "metric { "
            + "label { name: \"test_env\" value: \"7\" } "
            + "untyped { value: 0.7 } "
            + "}";
    // @formatter:on
    UnknownSnapshot unknown =
        UnknownSnapshot.builder()
            .name(PrometheusNaming.sanitizeMetricName("some.unknown.metric", Unit.BYTES))
            .help("help message")
            .unit(Unit.BYTES)
            .dataPoint(
                UnknownDataPointSnapshot.builder()
                    .value(0.7)
                    .labels(Labels.of("test.env", "7"))
                    .exemplar(exemplarWithDots)
                    .build())
            .build();
    assertOpenMetricsText(openMetrics, unknown);
    assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
        openMetricsWithExemplarsOnAllTimeSeries, unknown);
    assertPrometheusText(prometheus, unknown);
    assertPrometheusProtobuf(prometheusProtobuf, unknown);
  }

  @Test
  void testHelpEscape() throws IOException {
    String openMetrics =
        """
        # TYPE test counter
        # HELP test Some text and \\n some \\" escaping
        test_total 1.0
        # EOF
        """;
    String prometheus =
        """
        # HELP test_total Some text and \\n some " escaping
        # TYPE test_total counter
        test_total 1.0
        """;
    CounterSnapshot counter =
        CounterSnapshot.builder()
            .name("test")
            .help("Some text and \n some \" escaping") // example from https://openMetrics.io
            .dataPoint(CounterDataPointSnapshot.builder().value(1.0).build())
            .build();
    assertOpenMetricsText(openMetrics, counter);
    assertPrometheusText(prometheus, counter);
    assertOpenMetricsTextWithoutCreated(openMetrics, counter);
    assertPrometheusTextWithoutCreated(prometheus, counter);
  }

  @Test
  void testLabelValueEscape() throws IOException {
    String openMetrics =
        """
        # TYPE test counter
        test_total{a="x",b="escaping\\" example \\n "} 1.0
        # EOF
        """;
    String prometheus =
        """
        # TYPE test_total counter
        test_total{a="x",b="escaping\\" example \\n "} 1.0
        """;
    CounterSnapshot counter =
        CounterSnapshot.builder()
            .name("test")
            .dataPoint(
                CounterDataPointSnapshot.builder()
                    // example from https://openMetrics.io
                    .labels(Labels.of("a", "x", "b", "escaping\" example \n "))
                    .value(1.0)
                    .build())
            .build();
    assertOpenMetricsText(openMetrics, counter);
    assertPrometheusText(prometheus, counter);
  }

  @Test
  void testLabelNameWithColonIsEscaped() throws IOException {
    // Colons are valid in metric names but not in label names, so a legacy escaping scheme must
    // escape them in label names.
    CounterSnapshot counter =
        CounterSnapshot.builder()
            .name("test:requests")
            .dataPoint(
                CounterDataPointSnapshot.builder()
                    .labels(Labels.of("app:instance", "x"))
                    .value(1.0)
                    .build())
            .build();
    assertPrometheusText(
        """
        # TYPE test:requests_total counter
        test:requests_total{app_instance="x"} 1.0
        """,
        counter,
        EscapingScheme.UNDERSCORE_ESCAPING);
    assertPrometheusText(
        """
        # TYPE test:requests_total counter
        test:requests_total{app__instance="x"} 1.0
        """,
        counter,
        EscapingScheme.DOTS_ESCAPING);
    assertOpenMetricsText(
        """
        # TYPE test:requests counter
        test:requests_total{U__app_3a_instance="x"} 1.0
        # EOF
        """,
        counter,
        EscapingScheme.VALUE_ENCODING_ESCAPING);
    assertPrometheusText(
        """
        # TYPE test:requests_total counter
        test:requests_total{"app:instance"="x"} 1.0
        """,
        counter,
        EscapingScheme.ALLOW_UTF8);
  }

  @ParameterizedTest
  @CsvSource({
    "'application/vnd.google.protobuf;proto=io.prometheus.client.MetricFamily;encoding=delimited',"
        + " 'application/vnd.google.protobuf; proto=io.prometheus.client.MetricFamily;"
        + " encoding=delimited; escaping=underscores'",
    "'text/plain;version=0.0.4', 'text/plain; version=0.0.4; charset=utf-8; escaping=underscores'",
    "'application/vnd.google.protobuf;proto=io.prometheus.client.MetricFamily;encoding=delimited;"
        + " escaping=allow-utf-8', 'application/vnd.google.protobuf;"
        + " proto=io.prometheus.client.MetricFamily; encoding=delimited; escaping=allow-utf-8'",
    "'application/openmetrics-text', 'application/openmetrics-text; version=1.0.0; charset=utf-8;"
        + " escaping=underscores'",
    "'application/openmetrics-text;version=0.0.1; escaping=underscores',"
        + " 'application/openmetrics-text; version=1.0.0; charset=utf-8; escaping=underscores'",
    "'text/plain;version=0.0.4; escaping=allow-utf-8', 'text/plain; version=0.0.4; charset=utf-8;"
        + " escaping=allow-utf-8'"
  })
  public void testFindWriter(String acceptHeaderValue, String expectedFmt) {
    ExpositionFormats expositionFormats = ExpositionFormats.init();
    EscapingScheme escapingScheme = EscapingScheme.fromAcceptHeader(acceptHeaderValue);
    ExpositionFormatWriter writer = expositionFormats.findWriter(acceptHeaderValue);
    assertThat(writer.getContentType() + escapingScheme.toHeaderFormat()).hasToString(expectedFmt);
  }

  @Test
  void testWrite() throws IOException {
    ByteArrayOutputStream buff = new ByteArrayOutputStream(new AtomicInteger(2 << 9).get() + 1024);
    ExpositionFormats expositionFormats = ExpositionFormats.init();
    UnknownSnapshot unknown =
        UnknownSnapshot.builder()
            .name("foo_metric")
            .dataPoint(UnknownDataPointSnapshot.builder().value(1.234).build())
            .build();

    String acceptHeaderValue = "text/plain; version=0.0.4; charset=utf-8";
    EscapingScheme escapingScheme = EscapingScheme.fromAcceptHeader(acceptHeaderValue);
    ExpositionFormatWriter textWriter = expositionFormats.findWriter(acceptHeaderValue);

    textWriter.write(buff, MetricSnapshots.of(unknown), escapingScheme);
    byte[] out = buff.toByteArray();
    assertThat(out.length).isNotEqualTo(0);

    String expected =
        """
        # TYPE foo_metric untyped
        foo_metric 1.234
        """;

    assertThat(new String(out, UTF_8)).hasToString(expected);
  }

  private void assertOpenMetricsText(String expected, MetricSnapshot snapshot) throws IOException {
    assertOpenMetricsText(expected, snapshot, EscapingScheme.VALUE_ENCODING_ESCAPING);
  }

  private void assertOpenMetricsText(
      String expected, MetricSnapshot snapshot, EscapingScheme escapingScheme) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    OpenMetricsTextFormatWriter writer =
        OpenMetricsTextFormatWriter.builder().setCreatedTimestampsEnabled(true).build();
    writer.write(out, MetricSnapshots.of(snapshot), escapingScheme);
    assertThat(out).hasToString(expected);
  }

  private void assertOpenMetricsTextWithExemplarsOnAllTimeSeries(
      String expected, MetricSnapshot snapshot) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    OpenMetricsTextFormatWriter writer =
        OpenMetricsTextFormatWriter.builder()
            .setCreatedTimestampsEnabled(true)
            .setExemplarsOnAllMetricTypesEnabled(true)
            .build();
    writer.write(out, MetricSnapshots.of(snapshot), EscapingScheme.UNDERSCORE_ESCAPING);
    assertThat(out).hasToString(expected);
  }

  private void assertOpenMetricsTextWithoutCreated(String expected, MetricSnapshot snapshot)
      throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    OpenMetricsTextFormatWriter writer = OpenMetricsTextFormatWriter.create();
    writer.write(out, MetricSnapshots.of(snapshot), EscapingScheme.UNDERSCORE_ESCAPING);
    assertThat(out).hasToString(expected);
  }

  private void assertPrometheusText(String expected, MetricSnapshot snapshot) throws IOException {
    assertPrometheusText(expected, snapshot, EscapingScheme.UNDERSCORE_ESCAPING);
  }

  private void assertPrometheusText(
      String expected, MetricSnapshot snapshot, EscapingScheme escapingScheme) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    getPrometheusWriter(PrometheusTextFormatWriter.builder().setIncludeCreatedTimestamps(true))
        .write(out, MetricSnapshots.of(snapshot), escapingScheme);
    assertThat(out).hasToString(expected);
  }

  @SuppressWarnings("deprecation")
  private static PrometheusTextFormatWriter getPrometheusWriter(
      PrometheusTextFormatWriter.Builder builder) {
    return builder.setTimestampsInMs(false).build();
  }

  private void assertPrometheusTextWithoutCreated(String expected, MetricSnapshot snapshot)
      throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    getPrometheusWriter(PrometheusTextFormatWriter.builder())
        .write(out, MetricSnapshots.of(snapshot), EscapingScheme.UNDERSCORE_ESCAPING);
    assertThat(out).hasToString(expected);
  }

  protected void assertPrometheusProtobuf(String expected, MetricSnapshot snapshot) {}
}
