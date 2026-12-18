package io.prometheus.metrics.core.metrics;

import static io.prometheus.metrics.core.metrics.TestUtil.assertExemplarEquals;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.assertj.core.data.Offset.offset;

import io.prometheus.metrics.config.EscapingScheme;
import io.prometheus.metrics.config.MetricsProperties;
import io.prometheus.metrics.config.PrometheusProperties;
import io.prometheus.metrics.core.exemplars.ExemplarLabelsSupplier;
import io.prometheus.metrics.core.exemplars.ExemplarSamplerConfigTestUtil;
import io.prometheus.metrics.expositionformats.OpenMetricsTextFormatWriter;
import io.prometheus.metrics.expositionformats.generated.Metrics;
import io.prometheus.metrics.expositionformats.internal.PrometheusProtobufWriterImpl;
import io.prometheus.metrics.expositionformats.internal.ProtobufUtil;
import io.prometheus.metrics.model.registry.PrometheusRegistry;
import io.prometheus.metrics.model.snapshots.CounterSnapshot;
import io.prometheus.metrics.model.snapshots.Exemplar;
import io.prometheus.metrics.model.snapshots.Label;
import io.prometheus.metrics.model.snapshots.Labels;
import io.prometheus.metrics.model.snapshots.MetricSnapshots;
import io.prometheus.metrics.model.snapshots.Unit;
import io.prometheus.metrics.tracer.common.SpanContext;
import io.prometheus.metrics.tracer.initializer.SpanContextSupplier;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CounterTest {

  private Counter noLabels;
  private Counter labels;
  private static final long exemplarSampleIntervalMillis = 10;
  private static final long exemplarMinAgeMillis = 100;
  private SpanContext origSpanContext;

  @BeforeEach
  void setUp() throws NoSuchFieldException, IllegalAccessException {
    noLabels = Counter.builder().name("nolabels").build();
    labels =
        Counter.builder().name("labels").help("help").unit(Unit.SECONDS).labelNames("l").build();
    origSpanContext = SpanContextSupplier.getSpanContext();
    ExemplarSamplerConfigTestUtil.setSampleIntervalMillis(noLabels, exemplarSampleIntervalMillis);
    ExemplarSamplerConfigTestUtil.setMinRetentionPeriodMillis(noLabels, exemplarMinAgeMillis);
    ExemplarSamplerConfigTestUtil.setSampleIntervalMillis(labels, exemplarSampleIntervalMillis);
    ExemplarSamplerConfigTestUtil.setMinRetentionPeriodMillis(labels, exemplarMinAgeMillis);
  }

  @AfterEach
  void tearDown() {
    SpanContextSupplier.setSpanContext(origSpanContext);
    ExemplarLabelsSupplier.setExemplarLabelsSupplier(null);
  }

  /** A {@link SpanContext} that always returns a fixed, sampled span. */
  private static SpanContext sampledSpanContext(String traceId, String spanId) {
    return new SpanContext() {
      @Override
      public String getCurrentTraceId() {
        return traceId;
      }

      @Override
      public String getCurrentSpanId() {
        return spanId;
      }

      @Override
      public boolean isCurrentSpanSampled() {
        return true;
      }

      @Override
      public void markCurrentSpanAsExemplar() {}
    };
  }

  private static String openMetrics(Counter counter) throws Exception {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    new OpenMetricsTextFormatWriter(false, true)
        .write(out, MetricSnapshots.of(counter.collect()), EscapingScheme.ALLOW_UTF8);
    return out.toString();
  }

  private CounterSnapshot.CounterDataPointSnapshot getData(Counter counter, String... labels) {
    return counter.collect().getDataPoints().stream()
        .filter(d -> d.getLabels().equals(Labels.of(labels)))
        .findAny()
        .orElseThrow(
            () ->
                new RuntimeException(
                    "counter with labels " + Arrays.toString(labels) + " not found"));
  }

  private double getValue(Counter counter, String... labels) {
    return getData(counter, labels).getValue();
  }

  private int getNumberOfLabels(Counter counter) {
    return counter.collect().getDataPoints().size();
  }

  @Test
  void testIncrement() {
    noLabels.inc();
    assertThat(getValue(noLabels)).isCloseTo(1.0, offset(.001));
    noLabels.inc(2);
    assertThat(getValue(noLabels)).isCloseTo(3.0, offset(.001));
    noLabels.labelValues().inc(4);
    assertThat(getValue(noLabels)).isCloseTo(7.0, offset(.001));
    noLabels.labelValues().inc();
    assertThat(getValue(noLabels)).isCloseTo(8.0, offset(.001));
  }

  @Test
  void testNegativeIncrementFails() {
    assertThatExceptionOfType(IllegalArgumentException.class)
        .isThrownBy(() -> noLabels.inc(-1))
        .withMessage("Negative increment -1 is illegal for Counter metrics.");
  }

  @Test
  void testEmptyCountersHaveNoLabels() {
    assertThat(getNumberOfLabels(noLabels)).isOne();
    assertThat(getNumberOfLabels(labels)).isZero();
  }

  @Test
  void testLabels() {
    assertThat(getNumberOfLabels(labels)).isZero();
    labels.labelValues("a").inc();
    assertThat(getNumberOfLabels(labels)).isOne();
    assertThat(getValue(labels, "l", "a")).isCloseTo(1.0, offset(.001));
    labels.labelValues("b").inc(3);
    assertThat(getNumberOfLabels(labels)).isEqualTo(2);
    assertThat(getValue(labels, "l", "a")).isCloseTo(1.0, offset(.001));
    assertThat(getValue(labels, "l", "b")).isCloseTo(3.0, offset(.001));
  }

  @ParameterizedTest
  @ValueSource(
      strings = {
        "my_counter_total",
        "my_counter_seconds_total",
        "my_counter",
        "my_counter_seconds",
      })
  void testTotalStrippedFromName(String name) {
    Counter counter = Counter.builder().name(name).unit(Unit.SECONDS).build();
    Metrics.MetricFamily protobufData =
        new PrometheusProtobufWriterImpl().convert(counter.collect(), EscapingScheme.ALLOW_UTF8);
    assertThat(ProtobufUtil.shortDebugString(protobufData))
        .matches(
            "^name: \"my_counter_seconds_total\" type: COUNTER metric \\{ counter \\{ value: 0.0"
                + " created_timestamp \\{ seconds: \\d+( nanos: \\d+)? } } } unit: \"seconds\"$");
  }

  @Test
  void testSnapshotComplete() {
    long before = System.currentTimeMillis();
    Counter counter =
        Counter.builder()
            .name("test_seconds_total")
            .unit(Unit.SECONDS)
            .help("help message")
            .constLabels(Labels.of("const1name", "const1value", "const2name", "const2value"))
            .labelNames("path", "status")
            .build();
    counter.labelValues("/", "200").inc(2);
    counter.labelValues("/", "500").inc();
    CounterSnapshot snapshot = counter.collect();
    assertThat(snapshot.getMetadata().getName()).isEqualTo("test_seconds");
    assertThat(snapshot.getMetadata().getUnit()).hasToString("seconds");
    assertThat(snapshot.getMetadata().getHelp()).isEqualTo("help message");
    assertThat(snapshot.getDataPoints()).hasSize(2);
    Iterator<CounterSnapshot.CounterDataPointSnapshot> iter = snapshot.getDataPoints().iterator();
    // data is ordered by labels, so 200 comes before 500
    CounterSnapshot.CounterDataPointSnapshot data = iter.next();
    assertThat((Iterable<? extends Label>) data.getLabels())
        .isEqualTo(
            Labels.of(
                "const1name",
                "const1value",
                "const2name",
                "const2value",
                "path",
                "/",
                "status",
                "200"));
    assertThat(data.getValue()).isCloseTo(2, offset(0.0001));
    assertThat(data.getCreatedTimestampMillis())
        .isGreaterThanOrEqualTo(before)
        .isLessThanOrEqualTo(System.currentTimeMillis());
    // 500
    data = iter.next();
    assertThat((Iterable<? extends Label>) data.getLabels())
        .isEqualTo(
            Labels.of(
                "const1name",
                "const1value",
                "const2name",
                "const2value",
                "path",
                "/",
                "status",
                "500"));
    assertThat(data.getValue()).isCloseTo(1, offset(0.0001));
    assertThat(data.getCreatedTimestampMillis())
        .isGreaterThanOrEqualTo(before)
        .isLessThanOrEqualTo(System.currentTimeMillis());
  }

  @Test
  void testIncWithExemplar() throws Exception {
    noLabels.incWithExemplar(Labels.of("key", "value"));
    assertExemplar(noLabels, 1.0, "key", "value");

    Thread.sleep(exemplarMinAgeMillis + 2 * exemplarSampleIntervalMillis);

    noLabels.incWithExemplar(Labels.EMPTY);
    assertExemplar(noLabels, 1.0);

    Thread.sleep(exemplarMinAgeMillis + 2 * exemplarSampleIntervalMillis);

    noLabels.incWithExemplar(3, Labels.of("key1", "value1", "key2", "value2"));
    assertExemplar(noLabels, 3, "key1", "value1", "key2", "value2");
  }

  private void assertExemplar(Counter counter, double value, String... labels) {
    Exemplar exemplar = getData(counter).getExemplar();
    assertThat(exemplar.getValue()).isCloseTo(value, offset(0.0001));
    assertThat((Iterable<? extends Label>) exemplar.getLabels()).isEqualTo(Labels.of(labels));
  }

  @Test
  void testExemplarSampler() throws Exception {
    Exemplar exemplar1 = Exemplar.builder().value(2.0).traceId("abc").spanId("123").build();
    Exemplar exemplar2 = Exemplar.builder().value(1.0).traceId("def").spanId("456").build();
    Exemplar exemplar3 = Exemplar.builder().value(1.0).traceId("123").spanId("abc").build();
    Exemplar customExemplar =
        Exemplar.builder()
            .value(1.0)
            .traceId("bab")
            .spanId("cdc")
            .labels(Labels.of("test", "test"))
            .build();

    SpanContext spanContext =
        new SpanContext() {
          private int callNumber = 0;

          @Override
          public String getCurrentTraceId() {
            return switch (callNumber) {
              case 1 -> "abc";
              case 3 -> "def";
              case 4 -> "123";
              case 5 -> "bab";
              default -> throw new RuntimeException("unexpected call");
            };
          }

          @Override
          public String getCurrentSpanId() {
            return switch (callNumber) {
              case 1 -> "123";
              case 3 -> "456";
              case 4 -> "abc";
              case 5 -> "cdc";
              default -> throw new RuntimeException("unexpected call");
            };
          }

          @Override
          public boolean isCurrentSpanSampled() {
            callNumber++;
            return callNumber != 2;
          }

          @Override
          public void markCurrentSpanAsExemplar() {}
        };
    Counter counter = Counter.builder().name("count_total").build();

    SpanContextSupplier.setSpanContext(spanContext);
    ExemplarSamplerConfigTestUtil.setMinRetentionPeriodMillis(counter, exemplarMinAgeMillis);
    ExemplarSamplerConfigTestUtil.setSampleIntervalMillis(counter, exemplarSampleIntervalMillis);

    counter.inc(2.0);
    assertExemplarEquals(exemplar1, getData(counter).getExemplar());

    Thread.sleep(2 * exemplarSampleIntervalMillis);

    counter.inc(
        3.0); // min age not reached -> keep the previous exemplar, exemplar sampler not called
    assertExemplarEquals(exemplar1, getData(counter).getExemplar());

    Thread.sleep(exemplarMinAgeMillis + 2 * exemplarSampleIntervalMillis);

    counter.inc(2.0); // 2nd call: isSampled() returns false -> not sampled
    assertExemplarEquals(exemplar1, getData(counter).getExemplar());

    Thread.sleep(2 * exemplarSampleIntervalMillis);

    counter.inc(1.0); // sampled
    assertExemplarEquals(exemplar2, getData(counter).getExemplar());

    Thread.sleep(exemplarMinAgeMillis + 2 * exemplarSampleIntervalMillis);

    counter.inc(1.0); // sampled
    assertExemplarEquals(exemplar3, getData(counter).getExemplar());

    Thread.sleep(2 * exemplarSampleIntervalMillis);

    counter.incWithExemplar(
        Labels.of(
            "test",
            "test")); // custom exemplar sampled even though the automatic exemplar hasn't reached
    // min age yet
    assertExemplarEquals(customExemplar, getData(counter).getExemplar());
  }

  @Test
  void inc() {
    Counter counter = Counter.builder().name("count_total").build();
    counter.inc(2.0);

    assertThat(getData(counter).getValue()).isCloseTo(2.0, offset(0.0001));
    assertThat(counter.get()).isEqualTo(2.0);
    assertThat(counter.getLongValue()).isEqualTo(2L);
  }

  @Test
  void incWithExemplar() {
    Counter counter = Counter.builder().name("count_total").build();
    counter.incWithExemplar(Labels.of("test", "test2"));

    assertExemplarEquals(
        Exemplar.builder().value(1.0).labels(Labels.of("test", "test2")).build(),
        getData(counter).getExemplar());
  }

  @Test
  void incWithExemplar2() {
    Counter counter = Counter.builder().name("count_total").build();
    counter.incWithExemplar(1.0, Labels.of("test", "test2"));

    assertExemplarEquals(
        Exemplar.builder().value(1.0).labels(Labels.of("test", "test2")).build(),
        getData(counter).getExemplar());
  }

  @Test
  void incWithExemplarCustomMetadataInExposition() throws Exception {
    Counter counter = Counter.builder().name("requests_total").build();
    counter.incWithExemplar(
        Labels.of(
            Exemplar.TRACE_ID, "abc123", Exemplar.SPAN_ID, "def456", "management_id", "mgmt-42"));

    ByteArrayOutputStream out = new ByteArrayOutputStream();
    new OpenMetricsTextFormatWriter(false, true)
        .write(out, MetricSnapshots.of(counter.collect()), EscapingScheme.ALLOW_UTF8);

    assertThat(out.toString())
        .contains("management_id=\"mgmt-42\"")
        .contains("trace_id=\"abc123\"")
        .contains("span_id=\"def456\"");
  }

  @Test
  void exemplarLabelsSupplierAppearsInAutomaticallySampledExemplar() throws Exception {
    SpanContextSupplier.setSpanContext(
        new SpanContext() {
          @Override
          public String getCurrentTraceId() {
            return "trace-abc";
          }

          @Override
          public String getCurrentSpanId() {
            return "span-def";
          }

          @Override
          public boolean isCurrentSpanSampled() {
            return true;
          }

          @Override
          public void markCurrentSpanAsExemplar() {}
        });

    Counter counter =
        Counter.builder()
            .name("requests_total")
            .exemplarLabelsSupplier(() -> Labels.of("management_id", "mgmt-42"))
            .build();
    counter.inc(); // automatic sampling path

    ByteArrayOutputStream out = new ByteArrayOutputStream();
    new OpenMetricsTextFormatWriter(false, true)
        .write(out, MetricSnapshots.of(counter.collect()), EscapingScheme.ALLOW_UTF8);

    assertThat(out.toString())
        .contains("management_id=\"mgmt-42\"")
        .contains("trace_id=\"trace-abc\"")
        .contains("span_id=\"span-def\"");
  }

  @Test
  void globalExemplarLabelsSupplierAppearsInAutomaticallySampledExemplar() throws Exception {
    SpanContextSupplier.setSpanContext(sampledSpanContext("trace-abc", "span-def"));
    ExemplarLabelsSupplier.setExemplarLabelsSupplier(() -> Labels.of("management_id", "mgmt-42"));

    Counter counter = Counter.builder().name("requests_total").build();
    counter.inc(); // automatic sampling path

    assertThat(openMetrics(counter))
        .contains("management_id=\"mgmt-42\"")
        .contains("trace_id=\"trace-abc\"")
        .contains("span_id=\"span-def\"");
  }

  @Test
  void globalAndPerMetricSuppliersBothApply() throws Exception {
    SpanContextSupplier.setSpanContext(sampledSpanContext("trace-abc", "span-def"));
    ExemplarLabelsSupplier.setExemplarLabelsSupplier(() -> Labels.of("global_k", "g"));

    Counter counter =
        Counter.builder()
            .name("requests_total")
            .exemplarLabelsSupplier(() -> Labels.of("metric_k", "m"))
            .build();
    counter.inc();

    assertThat(openMetrics(counter))
        .contains("global_k=\"g\"")
        .contains("metric_k=\"m\"")
        .contains("trace_id=\"trace-abc\"")
        .contains("span_id=\"span-def\"");
  }

  @Test
  void perMetricSupplierWinsOverGlobalOnCollision() throws Exception {
    SpanContextSupplier.setSpanContext(sampledSpanContext("trace-abc", "span-def"));
    ExemplarLabelsSupplier.setExemplarLabelsSupplier(() -> Labels.of("k", "global"));

    Counter counter =
        Counter.builder()
            .name("requests_total")
            .exemplarLabelsSupplier(() -> Labels.of("k", "metric"))
            .build();
    counter.inc();

    assertThat(openMetrics(counter)).contains("k=\"metric\"").doesNotContain("k=\"global\"");
  }

  @Test
  void globalSupplierCollidingWithTraceIdIsDropped() throws Exception {
    SpanContextSupplier.setSpanContext(sampledSpanContext("trace-abc", "span-def"));
    ExemplarLabelsSupplier.setExemplarLabelsSupplier(() -> Labels.of(Exemplar.TRACE_ID, "evil"));

    Counter counter = Counter.builder().name("requests_total").build();
    counter.inc();

    assertThat(openMetrics(counter))
        .contains("trace_id=\"trace-abc\"")
        .doesNotContain("trace_id=\"evil\"");
  }

  @Test
  void globalSupplierThrowingDoesNotBreakCollection() throws Exception {
    SpanContextSupplier.setSpanContext(sampledSpanContext("trace-abc", "span-def"));
    ExemplarLabelsSupplier.setExemplarLabelsSupplier(
        () -> {
          throw new RuntimeException("boom");
        });

    Counter counter = Counter.builder().name("requests_total").build();
    counter.inc();

    assertThat(openMetrics(counter))
        .contains("trace_id=\"trace-abc\"")
        .contains("span_id=\"span-def\"");
  }

  @Test
  void globalSupplierWithoutSpanContextProducesNoExemplar() {
    SpanContextSupplier.setSpanContext(null);
    ExemplarLabelsSupplier.setExemplarLabelsSupplier(() -> Labels.of("management_id", "mgmt-42"));

    Counter counter = Counter.builder().name("requests_total").build();
    counter.inc();

    assertThat(getData(counter).getExemplar()).isNull();
  }

  @Test
  void globalSupplierDoesNotApplyToCustomExemplar() throws Exception {
    SpanContextSupplier.setSpanContext(sampledSpanContext("trace-abc", "span-def"));
    ExemplarLabelsSupplier.setExemplarLabelsSupplier(() -> Labels.of("management_id", "mgmt-42"));

    Counter counter = Counter.builder().name("requests_total").build();
    counter.incWithExemplar(Labels.of("k", "v"));

    assertThat(openMetrics(counter))
        .contains("k=\"v\"")
        .contains("trace_id=\"trace-abc\"")
        .contains("span_id=\"span-def\"")
        .doesNotContain("management_id=\"mgmt-42\"");
  }

  @Test
  void callerControlsCustomExemplarLabels() throws Exception {
    SpanContextSupplier.setSpanContext(sampledSpanContext("trace-abc", "span-def"));
    ExemplarLabelsSupplier.setExemplarLabelsSupplier(
        () -> Labels.of("k", "global", "management_id", "mgmt-42"));

    Counter counter = Counter.builder().name("requests_total").build();
    counter.incWithExemplar(Labels.of("k", "caller"));

    assertThat(openMetrics(counter))
        .contains("k=\"caller\"")
        .contains("trace_id=\"trace-abc\"")
        .contains("span_id=\"span-def\"")
        .doesNotContain("k=\"global\"")
        .doesNotContain("management_id=\"mgmt-42\"");
  }

  @Test
  void testExemplarSamplerDisabled() {
    Counter counter = Counter.builder().name("count_total").withoutExemplars().build();
    counter.incWithExemplar(3.0, Labels.of("a", "b"));
    assertThat(getData(counter).getExemplar()).isNull();
    counter.inc(2.0);
    assertThat(getData(counter).getExemplar()).isNull();
  }

  @Test
  void testExemplarSamplerDisabled_enabledByDefault() {
    PrometheusProperties properties =
        PrometheusProperties.builder()
            .defaultMetricsProperties(MetricsProperties.builder().exemplarsEnabled(true).build())
            .build();
    Counter counter = Counter.builder(properties).name("count_total").withoutExemplars().build();
    counter.incWithExemplar(3.0, Labels.of("a", "b"));
    assertThat(getData(counter).getExemplar()).isNull();
    counter.inc(2.0);
    assertThat(getData(counter).getExemplar()).isNull();
  }

  @Test
  void testExemplarSamplerDisabledInBuilder_enabledByPropertiesOnMetric() {
    PrometheusProperties properties =
        PrometheusProperties.builder()
            .putMetricProperty("count", MetricsProperties.builder().exemplarsEnabled(true).build())
            .build();
    Counter counter = Counter.builder(properties).name("count_total").withoutExemplars().build();
    counter.incWithExemplar(3.0, Labels.of("a", "b"));
    assertThat(getData(counter).getExemplar()).isNull();
    counter.inc(2.0);
    assertThat(getData(counter).getExemplar()).isNull();
  }

  @Test
  void testConstLabelsFirst() {
    assertThatExceptionOfType(IllegalArgumentException.class)
        .isThrownBy(
            () ->
                Counter.builder()
                    .name("test_total")
                    .constLabels(Labels.of("const_a", "const_b"))
                    .labelNames("const.a")
                    .build());
  }

  @Test
  void testConstLabelsSecond() {
    assertThatExceptionOfType(IllegalArgumentException.class)
        .isThrownBy(
            () ->
                Counter.builder()
                    .name("test_total")
                    .labelNames("const.a")
                    .constLabels(Labels.of("const_a", "const_b"))
                    .build());
  }

  @Test
  void testLabelNormalizationInRegistration() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Counter.builder().name("requests").labelNames("request.count").register(registry);

    // request.count and request_count normalize to the same name
    assertThatExceptionOfType(IllegalArgumentException.class)
        .isThrownBy(
            () -> Counter.builder().name("requests").labelNames("request_count").register(registry))
        .withMessageContaining("duplicate metric name with identical label schema");
  }
}
