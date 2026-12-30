package io.prometheus.metrics.model.registry;

import static java.util.Arrays.asList;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import io.prometheus.metrics.model.snapshots.CounterSnapshot;
import io.prometheus.metrics.model.snapshots.GaugeSnapshot;
import io.prometheus.metrics.model.snapshots.MetricFamilyDescriptor;
import io.prometheus.metrics.model.snapshots.MetricMetadata;
import io.prometheus.metrics.model.snapshots.MetricSnapshot;
import io.prometheus.metrics.model.snapshots.MetricSnapshots;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
class PrometheusRegistryTest {

  Collector noName = () -> GaugeSnapshot.builder().name("no_name_gauge").build();

  Collector counterA1 =
      new Collector() {
        @Override
        public MetricSnapshot collect() {
          return CounterSnapshot.builder().name("counter_a").build();
        }

        @Override
        public String getPrometheusName() {
          return "counter_a";
        }
      };

  Collector counterA2 =
      new Collector() {
        @Override
        public MetricSnapshot collect() {
          return CounterSnapshot.builder().name("counter.a").build();
        }

        @Override
        public String getPrometheusName() {
          return "counter_a";
        }
      };

  Collector counterB =
      new Collector() {
        @Override
        public MetricSnapshot collect() {
          return CounterSnapshot.builder().name("counter_b").build();
        }

        @Override
        public String getPrometheusName() {
          return "counter_b";
        }
      };

  Collector gaugeA =
      new Collector() {
        @Override
        public MetricSnapshot collect() {
          return GaugeSnapshot.builder().name("gauge_a").build();
        }

        @Override
        public String getPrometheusName() {
          return "gauge_a";
        }
      };

  MultiCollector multiCollector =
      new MultiCollector() {
        @Override
        public MetricSnapshots collect() {
          return new MetricSnapshots(gaugeA.collect(), counterB.collect());
        }

        @Override
        public List<String> getPrometheusNames() {
          return Arrays.asList("gauge_a", "counter_b");
        }
      };

  @Test
  void register_sameInstanceTwice_notAllowed() {
    PrometheusRegistry registry = new PrometheusRegistry();

    registry.register(noName);

    assertThatThrownBy(() -> registry.register(noName))
        .hasMessageContaining("Collector instance is already registered");
  }

  @Test
  void register_duplicateName_differentTypes_notAllowed() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector counterA1 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("counter_a").build();
          }

          @Override
          public String getPrometheusName() {
            return "counter_a";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }
        };

    Collector gaugeA1 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("counter_a").build();
          }

          @Override
          public String getPrometheusName() {
            return "counter_a";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.GAUGE;
          }
        };

    registry.register(counterA1);

    assertThatThrownBy(() -> registry.register(gaugeA1))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Conflicting metric types");
  }

  @Test
  void register_sameName_sameType_differentLabelSchemas_allowed() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector counterWithPathLabel =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests_total").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests_total";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path", "status"));
          }
        };

    Collector counterWithRegionLabel =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests_total").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests_total";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("region"));
          }
        };

    // Both collectors have same name and type, but different label schemas
    // This should succeed
    registry.register(counterWithPathLabel);
    assertThatCode(() -> registry.register(counterWithRegionLabel)).doesNotThrowAnyException();
  }

  @Test
  void register_sameName_sameType_sameLabelSchema_notAllowed() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector counter1 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests_total").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests_total";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path", "status"));
          }
        };

    Collector counter2 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests_total").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests_total";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path", "status"));
          }
        };

    registry.register(counter1);

    // Second collector has same name, type, and label schema - should fail
    assertThatThrownBy(() -> registry.register(counter2))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("duplicate metric name with identical label schema");
  }

  @Test
  void register_duplicateLabelSchema_rollsBackCollectorOnFailure() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector counter1 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("http_requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "http_requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path", "status"));
          }
        };

    Collector counter2 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("http_requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "http_requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path", "status"));
          }
        };

    registry.register(counter1);

    // Second collector has same name and label schema - registration fails during metadata
    // validation. The failed collector must be rolled back (not present in the registry).
    assertThatThrownBy(() -> registry.register(counter2))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("duplicate metric name with identical label schema");

    // Only the first collector should be in the registry; counter2 was removed on rollback.
    assertThat(registry.scrape().size()).isEqualTo(1);
  }

  @Test
  void register_metadataValidationFailure_rollsBackLabelSchema() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector counterWithHelpOne =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path"));
          }

          @Override
          public MetricMetadata getMetadata() {
            return new MetricMetadata("requests", "First help", null);
          }
        };

    Collector counterWithHelpTwo =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("status"));
          }

          @Override
          public MetricMetadata getMetadata() {
            return new MetricMetadata("requests", "Second help", null);
          }
        };

    Collector counterWithCorrectHelp =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("status"));
          }

          @Override
          public MetricMetadata getMetadata() {
            return new MetricMetadata("requests", "First help", null);
          }
        };

    registry.register(counterWithHelpOne);

    // Second collector has conflicting help - should fail and roll back its label schema
    assertThatThrownBy(() -> registry.register(counterWithHelpTwo))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Conflicting help strings");

    // Third collector has same label schema as second (which failed), but correct help.
    // If label schema wasn't rolled back, this would fail with "duplicate label schema".
    // If rollback worked, this should succeed.
    assertThatCode(() -> registry.register(counterWithCorrectHelp)).doesNotThrowAnyException();

    // Verify both collectors are in the registry
    assertThat(registry.scrape().size()).isEqualTo(2);
  }

  @Test
  void register_nullType_skipsValidation() {
    PrometheusRegistry registry = new PrometheusRegistry();

    // Collectors without getMetricType() skip registration-time validation.
    // This allows legacy collectors to work without implementing all getters.
    Collector legacyCollector1 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("legacy_metric").build();
          }

          @Override
          public String getPrometheusName() {
            return "legacy_metric";
          }
        };

    Collector legacyCollector2 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("legacy_metric").build();
          }

          @Override
          public String getPrometheusName() {
            return "legacy_metric";
          }
        };

    // Both collectors can register successfully since validation is skipped
    assertThatCode(() -> registry.register(legacyCollector1)).doesNotThrowAnyException();
    assertThatCode(() -> registry.register(legacyCollector2)).doesNotThrowAnyException();
  }

  @Test
  void register_metricFamilyDescriptor_usedForValidation() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector counter =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests_total").build();
          }

          @Override
          public MetricFamilyDescriptor getMetricFamilyDescriptor() {
            return MetricFamilyDescriptor.counter("requests_total").labelName("path").build();
          }
        };

    Collector gauge =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("requests").build();
          }

          @Override
          public MetricFamilyDescriptor getMetricFamilyDescriptor() {
            return MetricFamilyDescriptor.gauge("requests").labelName("path").build();
          }
        };

    registry.register(counter);

    assertThatThrownBy(() -> registry.register(gauge))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Conflicting metric types");
  }

  @Test
  void register_multiCollector_metricFamilyDescriptorsUsedForValidation() {
    PrometheusRegistry registry = new PrometheusRegistry();

    MultiCollector multiCollector =
        new MultiCollector() {
          @Override
          public MetricSnapshots collect() {
            return new MetricSnapshots(CounterSnapshot.builder().name("requests_total").build());
          }

          @Override
          public List<MetricFamilyDescriptor> getMetricFamilyDescriptors() {
            return asList(
                MetricFamilyDescriptor.counter("requests_total").labelName("path").build());
          }
        };

    Collector duplicate =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests_total").build();
          }

          @Override
          public MetricFamilyDescriptor getMetricFamilyDescriptor() {
            return MetricFamilyDescriptor.counter("requests_total").labelName("path").build();
          }
        };

    registry.register(multiCollector);

    assertThatThrownBy(() -> registry.register(duplicate))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("identical label schema");
  }

  @Test
  void register_multiCollector_withTypeValidation() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector counter =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("shared_metric").build();
          }

          @Override
          public String getPrometheusName() {
            return "shared_metric";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }
        };

    MultiCollector multiWithGauge =
        new MultiCollector() {
          @Override
          public MetricSnapshots collect() {
            return new MetricSnapshots(GaugeSnapshot.builder().name("shared_metric").build());
          }

          @Override
          public List<String> getPrometheusNames() {
            return asList("shared_metric");
          }

          @Override
          public MetricType getMetricType(String prometheusName) {
            return MetricType.GAUGE;
          }
        };

    registry.register(counter);

    // MultiCollector tries to register a Gauge with the same name as existing Counter
    assertThatThrownBy(() -> registry.register(multiWithGauge))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Conflicting metric types");
  }

  @Test
  void registerOk() {
    PrometheusRegistry registry = new PrometheusRegistry();
    registry.register(counterA1);
    registry.register(counterB);
    registry.register(gaugeA);
    MetricSnapshots snapshots = registry.scrape();
    assertThat(snapshots.size()).isEqualTo(3);

    registry.unregister(counterB);
    snapshots = registry.scrape();
    assertThat(snapshots.size()).isEqualTo(2);

    registry.register(counterB);
    snapshots = registry.scrape();
    assertThat(snapshots.size()).isEqualTo(3);
  }

  @Test
  void registerDuplicateMultiCollector() {
    PrometheusRegistry registry = new PrometheusRegistry();
    registry.register(multiCollector);
    // Registering the same instance twice should fail
    assertThatThrownBy(() -> registry.register(multiCollector))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("already registered");
  }

  @Test
  void registerOkMultiCollector() {
    PrometheusRegistry registry = new PrometheusRegistry();
    registry.register(multiCollector);
    MetricSnapshots snapshots = registry.scrape();
    assertThat(snapshots.size()).isEqualTo(2);

    registry.unregister(multiCollector);
    snapshots = registry.scrape();
    assertThat(snapshots.size()).isZero();
  }

  @Test
  void clearOk() {
    PrometheusRegistry registry = new PrometheusRegistry();
    registry.register(counterA1);
    registry.register(counterB);
    registry.register(gaugeA);
    assertThat(registry.scrape().size()).isEqualTo(3);

    registry.clear();
    assertThat(registry.scrape().size()).isZero();
  }

  @Test
  void unregister_shouldRemoveLabelSchemaFromRegistrationInfo() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector counterWithPathLabel =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests_total").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests_total";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path", "status"));
          }
        };

    Collector counterWithRegionLabel =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests_total").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests_total";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("region"));
          }
        };

    Collector counterWithPathLabelAgain =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests_total").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests_total";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path", "status"));
          }
        };

    registry.register(counterWithPathLabel);
    registry.register(counterWithRegionLabel);

    registry.unregister(counterWithPathLabel);

    assertThatCode(() -> registry.register(counterWithPathLabelAgain)).doesNotThrowAnyException();
  }

  @Test
  void register_withEmptyLabelSets_shouldDetectDuplicates() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector collector1 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.GAUGE;
          }

          // getLabelNames() returns null by default
        };

    // Register another collector with same name and type, also no labels
    Collector collector2 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.GAUGE;
          }

          // getLabelNames() returns null by default
        };

    registry.register(collector1);

    assertThatThrownBy(() -> registry.register(collector2))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("duplicate metric name with identical label schema");
  }

  @Test
  void register_withMixedNullAndEmptyLabelSets_shouldDetectDuplicates() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector collector1 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.GAUGE;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>();
          }
        };

    Collector collector2 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.GAUGE;
          }

          // getLabelNames() returns null by default
        };

    registry.register(collector1);

    // null and empty should be treated the same
    assertThatThrownBy(() -> registry.register(collector2))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("duplicate metric name with identical label schema");
  }

  @Test
  void register_sameName_differentHelp_notAllowed() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector withHelpOne =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").help("First help").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path"));
          }

          @Override
          public MetricMetadata getMetadata() {
            return new MetricMetadata("requests", "First help", null);
          }
        };

    Collector withHelpTwo =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").help("Second help").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("status"));
          }

          @Override
          public MetricMetadata getMetadata() {
            return new MetricMetadata("requests", "Second help", null);
          }
        };

    registry.register(withHelpOne);
    assertThatThrownBy(() -> registry.register(withHelpTwo))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Conflicting help strings");
  }

  @Test
  void register_sameName_nullVsNonNullHelp_notAllowed() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector withHelp =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").help("Total requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path"));
          }

          @Override
          public MetricMetadata getMetadata() {
            return new MetricMetadata("requests", "Total requests", null);
          }
        };

    Collector withoutHelp =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("status"));
          }

          @Override
          public MetricMetadata getMetadata() {
            return new MetricMetadata("requests", null, null);
          }
        };

    registry.register(withHelp);
    assertThatThrownBy(() -> registry.register(withoutHelp))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Conflicting help strings");
  }

  @Test
  void register_sameName_sameHelpAndUnit_allowed() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector withPath =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").help("Total requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path"));
          }

          @Override
          public MetricMetadata getMetadata() {
            return new MetricMetadata("requests", "Total requests", null);
          }
        };

    Collector withStatus =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").help("Total requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("status"));
          }

          @Override
          public MetricMetadata getMetadata() {
            return new MetricMetadata("requests", "Total requests", null);
          }
        };

    registry.register(withPath);
    assertThatCode(() -> registry.register(withStatus)).doesNotThrowAnyException();
  }

  @Test
  void unregister_lastCollector_removesPrometheusName() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector counter1 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("path"));
          }
        };

    Collector counter2 =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }

          @Override
          public Set<String> getLabelNames() {
            return new HashSet<>(asList("status"));
          }
        };

    registry.register(counter1);
    registry.register(counter2);

    // Unregister first collector - name should still be registered
    registry.unregister(counter1);
    MetricSnapshots snapshots = registry.scrape();
    assertThat(snapshots.size()).isEqualTo(1);

    // Unregister second collector - name should be removed
    registry.unregister(counter2);
    snapshots = registry.scrape();
    assertThat(snapshots.size()).isEqualTo(0);

    // Should be able to register again with same name
    assertThatCode(() -> registry.register(counter1)).doesNotThrowAnyException();
  }

  @Test
  void unregister_multiCollector_removesAllLabelSchemas() {
    PrometheusRegistry registry = new PrometheusRegistry();

    MultiCollector multi =
        new MultiCollector() {
          @Override
          public MetricSnapshots collect() {
            return new MetricSnapshots(
                CounterSnapshot.builder().name("requests").build(),
                GaugeSnapshot.builder().name("connections").build());
          }

          @Override
          public List<String> getPrometheusNames() {
            return asList("requests", "connections");
          }

          @Override
          public MetricType getMetricType(String prometheusName) {
            return prometheusName.equals("requests") ? MetricType.COUNTER : MetricType.GAUGE;
          }
        };

    registry.register(multi);
    assertThat(registry.scrape().size()).isEqualTo(2);

    registry.unregister(multi);
    assertThat(registry.scrape().size()).isEqualTo(0);

    // Should be able to register collectors with same names again
    Collector counter =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("requests").build();
          }

          @Override
          public String getPrometheusName() {
            return "requests";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }
        };

    assertThatCode(() -> registry.register(counter)).doesNotThrowAnyException();
  }

  @Test
  void unregister_legacyCollector_noErrors() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector legacy =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("legacy_metric").build();
          }

          @Override
          public String getPrometheusName() {
            return "legacy_metric";
          }
          // No getMetricType() - returns null
        };

    registry.register(legacy);
    assertThat(registry.scrape().size()).isEqualTo(1);

    // Unregister should work without errors even for legacy collectors
    assertThatCode(() -> registry.unregister(legacy)).doesNotThrowAnyException();
    assertThat(registry.scrape().size()).isEqualTo(0);
  }

  @Test
  void register_gaugeWithTotalSuffix_andCounter_collisionDetected() {
    PrometheusRegistry registry = new PrometheusRegistry();

    // Register a counter "events" — this claims exposition name "events_total"
    Collector counter =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("events").build();
          }

          @Override
          public String getPrometheusName() {
            return "events";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }
        };

    // Register a gauge "events_total" — this claims exposition name "events_total"
    Collector gauge =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("events_total").build();
          }

          @Override
          public String getPrometheusName() {
            return "events_total";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.GAUGE;
          }
        };

    registry.register(counter);
    assertThatThrownBy(() -> registry.register(gauge))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("conflicting exposition name");
  }

  @Test
  void register_gaugeWithCountSuffix_andHistogram_collisionDetected() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector histogram =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("foo").build();
          }

          @Override
          public String getPrometheusName() {
            return "foo";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.HISTOGRAM;
          }
        };

    Collector gauge =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("foo_count").build();
          }

          @Override
          public String getPrometheusName() {
            return "foo_count";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.GAUGE;
          }
        };

    registry.register(histogram);
    assertThatThrownBy(() -> registry.register(gauge))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("conflicting exposition name");
  }

  @Test
  void register_gaugeWithTotalSuffix_andHistogram_noCollision() {
    PrometheusRegistry registry = new PrometheusRegistry();

    // Histogram "foo" claims: foo_bucket, foo_count, foo_sum, foo_created
    // Gauge "foo_total" claims: foo_total
    // No overlap — should succeed.
    Collector histogram =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("foo").build();
          }

          @Override
          public String getPrometheusName() {
            return "foo";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.HISTOGRAM;
          }
        };

    Collector gauge =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("foo_total").build();
          }

          @Override
          public String getPrometheusName() {
            return "foo_total";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.GAUGE;
          }
        };

    registry.register(histogram);
    assertThatCode(() -> registry.register(gauge)).doesNotThrowAnyException();
  }

  @Test
  void register_expositionCollision_unregisterAndReregister() {
    PrometheusRegistry registry = new PrometheusRegistry();

    Collector counter =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return CounterSnapshot.builder().name("events").build();
          }

          @Override
          public String getPrometheusName() {
            return "events";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.COUNTER;
          }
        };

    Collector gauge =
        new Collector() {
          @Override
          public MetricSnapshot collect() {
            return GaugeSnapshot.builder().name("events_total").build();
          }

          @Override
          public String getPrometheusName() {
            return "events_total";
          }

          @Override
          public MetricType getMetricType() {
            return MetricType.GAUGE;
          }
        };

    registry.register(counter);
    assertThatThrownBy(() -> registry.register(gauge)).isInstanceOf(IllegalArgumentException.class);

    // After unregistering the counter, the gauge should succeed
    registry.unregister(counter);
    assertThatCode(() -> registry.register(gauge)).doesNotThrowAnyException();
  }

  /** Fixed hash code, so that iteration order is predictable for hash-based sets as well. */
  private static class FixedHashCollector implements Collector {
    private final String name;
    private final int hash;
    private final Runnable onCollect;

    FixedHashCollector(String name, int hash, Runnable onCollect) {
      this.name = name;
      this.hash = hash;
      this.onCollect = onCollect;
    }

    @Override
    public MetricSnapshot collect() {
      onCollect.run();
      return CounterSnapshot.builder().name(name).build();
    }

    @Override
    public int hashCode() {
      return hash;
    }

    @Override
    public boolean equals(Object o) {
      return this == o;
    }
  }

  /** Fixed hash code, so that iteration order is predictable for hash-based sets as well. */
  private static class FixedHashMultiCollector implements MultiCollector {
    private final String name;
    private final int hash;
    private final Runnable onCollect;

    FixedHashMultiCollector(String name, int hash, Runnable onCollect) {
      this.name = name;
      this.hash = hash;
      this.onCollect = onCollect;
    }

    @Override
    public MetricSnapshots collect() {
      onCollect.run();
      return new MetricSnapshots(CounterSnapshot.builder().name(name).build());
    }

    @Override
    public int hashCode() {
      return hash;
    }

    @Override
    public boolean equals(Object o) {
      return this == o;
    }
  }

  @Test
  void scrape_collectorReplacedDuringScrape_isNotVisitedInSameScrape() {
    PrometheusRegistry registry = new PrometheusRegistry();
    AtomicInteger replacementCollected = new AtomicInteger();
    Collector replacement =
        new FixedHashCollector("counter_a", 3, replacementCollected::incrementAndGet);
    AtomicReference<Collector> original = new AtomicReference<>();
    original.set(
        new FixedHashCollector(
            "counter_a",
            1,
            () -> {
              registry.unregister(original.get());
              registry.register(replacement);
            }));
    registry.register(original.get());
    // ConcurrentHashMap iterators prefetch the next element, so a live view only reaches the
    // replacement if another collector sits between it and the original.
    registry.register(new FixedHashCollector("counter_b", 2, () -> {}));

    assertThat(registry.scrape().size()).isEqualTo(2);
    assertThat(replacementCollected).hasValue(0);

    registry.scrape();
    assertThat(replacementCollected).hasValue(1);
  }

  @Test
  void scrape_multiCollectorReplacedDuringScrape_isNotVisitedInSameScrape() {
    PrometheusRegistry registry = new PrometheusRegistry();
    AtomicInteger replacementCollected = new AtomicInteger();
    MultiCollector replacement =
        new FixedHashMultiCollector("counter_a", 3, replacementCollected::incrementAndGet);
    AtomicReference<MultiCollector> original = new AtomicReference<>();
    original.set(
        new FixedHashMultiCollector(
            "counter_a",
            1,
            () -> {
              registry.unregister(original.get());
              registry.register(replacement);
            }));
    registry.register(original.get());
    // ConcurrentHashMap iterators prefetch the next element, so a live view only reaches the
    // replacement if another collector sits between it and the original.
    registry.register(new FixedHashMultiCollector("counter_b", 2, () -> {}));

    assertThat(registry.scrape().size()).isEqualTo(2);
    assertThat(replacementCollected).hasValue(0);

    registry.scrape();
    assertThat(replacementCollected).hasValue(1);
  }
}
