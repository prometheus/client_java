package io.prometheus.metrics.expositionformats;

import static org.assertj.core.api.Assertions.assertThat;

import io.prometheus.metrics.config.EscapingScheme;
import io.prometheus.metrics.config.OpenMetrics2Properties;
import io.prometheus.metrics.config.PrometheusProperties;
import io.prometheus.metrics.model.snapshots.Labels;
import io.prometheus.metrics.model.snapshots.MetricSnapshots;
import io.prometheus.metrics.model.snapshots.StateSetSnapshot;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class StateSetUtf8ExpositionTest {

  private static StateSetSnapshot utf8StateSetWithLabels() {
    return StateSetSnapshot.builder()
        .name("my.application.state")
        .help("My application state")
        .dataPoint(
            StateSetSnapshot.StateSetDataPointSnapshot.builder()
                .labels(Labels.of("data.center", "us east", "env", "prod"))
                .state("feature.enabled", true)
                .state("is.alpha.version", false)
                .build())
        .build();
  }

  private static StateSetSnapshot utf8StateSetWithoutLabels() {
    return StateSetSnapshot.builder()
        .name("my.application.state")
        .dataPoint(
            StateSetSnapshot.StateSetDataPointSnapshot.builder()
                .state("active", true)
                .state("idle", false)
                .build())
        .build();
  }

  private static StateSetSnapshot legacyNameWithUtf8Label() {
    return StateSetSnapshot.builder()
        .name("app_state")
        .dataPoint(
            StateSetSnapshot.StateSetDataPointSnapshot.builder()
                .labels(Labels.of("data.center", "eu-west"))
                .state("ready", true)
                .build())
        .build();
  }

  private static StateSetSnapshot colonMetricName() {
    return StateSetSnapshot.builder()
        .name("app:state")
        .dataPoint(
            StateSetSnapshot.StateSetDataPointSnapshot.builder().state("ready", true).build())
        .build();
  }

  private static StateSetSnapshot specialCharsStateSet() {
    return StateSetSnapshot.builder()
        .name("state\"with\\slash\nline")
        .dataPoint(
            StateSetSnapshot.StateSetDataPointSnapshot.builder()
                .labels(Labels.of("lbl\"1\\2\n3", "v\"1"))
                .state("s\"1", true)
                .build())
        .build();
  }

  static Stream<ExpositionFormatWriter> writers() {
    return Stream.of(
        PrometheusTextFormatWriter.create(),
        OpenMetricsTextFormatWriter.create(),
        OpenMetrics2TextFormatWriter.create());
  }

  @ParameterizedTest
  @MethodSource("writers")
  void quotesMetricAndLabelNames(ExpositionFormatWriter writer) throws IOException {
    assertThat(write(writer, utf8StateSetWithLabels(), EscapingScheme.ALLOW_UTF8))
        .contains(
            "\n{\"my.application.state\",\"data.center\"=\"us east\",env=\"prod\","
                + "\"my.application.state\"=\"feature.enabled\"} 1\n"
                + "{\"my.application.state\",\"data.center\"=\"us east\",env=\"prod\","
                + "\"my.application.state\"=\"is.alpha.version\"} 0\n");
  }

  @ParameterizedTest
  @MethodSource("writers")
  void quotesMetricWithoutUserLabels(ExpositionFormatWriter writer) throws IOException {
    assertThat(write(writer, utf8StateSetWithoutLabels(), EscapingScheme.ALLOW_UTF8))
        .contains(
            "\n{\"my.application.state\",\"my.application.state\"=\"active\"} 1\n"
                + "{\"my.application.state\",\"my.application.state\"=\"idle\"} 0\n");
  }

  @ParameterizedTest
  @MethodSource("writers")
  void quotesUserLabelOnLegacyMetric(ExpositionFormatWriter writer) throws IOException {
    assertThat(write(writer, legacyNameWithUtf8Label(), EscapingScheme.ALLOW_UTF8))
        .contains("\napp_state{\"data.center\"=\"eu-west\",app_state=\"ready\"} 1\n");
  }

  @ParameterizedTest
  @MethodSource("writers")
  void quotesColonOnlyInLabelPosition(ExpositionFormatWriter writer) throws IOException {
    assertThat(write(writer, colonMetricName(), EscapingScheme.ALLOW_UTF8))
        .contains("\napp:state{\"app:state\"=\"ready\"} 1\n");
  }

  @ParameterizedTest
  @MethodSource("writers")
  void escapesSpecialCharacters(ExpositionFormatWriter writer) throws IOException {
    assertThat(write(writer, specialCharsStateSet(), EscapingScheme.ALLOW_UTF8))
        .contains(
            "\n{\"state\\\"with\\\\slash\\nline\",\"lbl\\\"1\\\\2\\n3\"=\"v\\\"1\","
                + "\"state\\\"with\\\\slash\\nline\"=\"s\\\"1\"} 1\n");
  }

  @Test
  void openMetrics2TextFormatQuotesUtf8StateSetMetricAndLabels() throws IOException {
    PrometheusProperties props =
        PrometheusProperties.builder()
            .openMetrics2Properties(
                OpenMetrics2Properties.builder().enabled(true).contentNegotiation(true).build())
            .build();
    ExpositionFormatWriterWithEscaping negotiated =
        ExpositionFormats.init(props)
            .findWriterWithEscaping("application/openmetrics-text; version=2.0.0");

    ByteArrayOutputStream out = new ByteArrayOutputStream();
    negotiated.write(out, MetricSnapshots.of(utf8StateSetWithLabels()));
    assertThat(out.toString(StandardCharsets.UTF_8))
        .isEqualTo(
            "# TYPE \"my.application.state\" stateset\n"
                + "# HELP \"my.application.state\" My application state\n"
                + "{\"my.application.state\",\"data.center\"=\"us east\",env=\"prod\","
                + "\"my.application.state\"=\"feature.enabled\"} 1\n"
                + "{\"my.application.state\",\"data.center\"=\"us east\",env=\"prod\","
                + "\"my.application.state\"=\"is.alpha.version\"} 0\n"
                + "# EOF\n");
  }

  private static String write(
      ExpositionFormatWriter writer, StateSetSnapshot snapshot, EscapingScheme scheme)
      throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    writer.write(out, MetricSnapshots.of(snapshot), scheme);
    return out.toString(StandardCharsets.UTF_8);
  }
}
