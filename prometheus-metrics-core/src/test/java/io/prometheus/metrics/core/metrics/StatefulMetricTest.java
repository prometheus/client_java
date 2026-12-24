package io.prometheus.metrics.core.metrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;

class StatefulMetricTest {

  @Test
  void testLabelRemoveWhileCollecting() throws Exception {
    Counter counter = Counter.builder().name("test").labelNames("label1", "label2").build();
    Field data = counter.getClass().getSuperclass().getDeclaredField("data");
    data.setAccessible(true);

    counter.labelValues("a", "b").inc(1.0);
    counter.labelValues("c", "d").inc(3.0);
    counter.labelValues("e", "f").inc(7.0);

    // collect() iterates over data.entrySet().
    // remove() removes entries from data.
    // Make sure iterating does not yield null while removing.

    int i = 0;
    for (Map.Entry<?, ?> entry : ((Map<?, ?>) data.get(counter)).entrySet()) {
      i++;
      if (i == 2) {
        counter.remove("c", "d");
        counter.remove("e", "f");
      }
      assertThat(entry.getKey()).isNotNull();
      assertThat(entry.getValue()).isNotNull();
    }
  }

  @Test
  @SuppressWarnings("unchecked")
  public void testLabelRemoveIf() throws Exception {
    Counter counter =
        Counter.builder().name("testLabelRemoveIf").labelNames("label1", "label2").build();
    Field data = counter.getClass().getSuperclass().getDeclaredField("data");
    data.setAccessible(true);

    counter.labelValues("a", "b").inc(1.0);
    counter.labelValues("a", "c").inc(3.0);
    counter.labelValues("a", "d").inc(7.0);
    counter.labelValues("e", "f").inc(8.0);

    counter.removeIf(labels -> labels.size() == 2 && labels.get(0).equals("a"));

    Map<List<String>, Counter.DataPoint> dataPoints =
        (Map<List<String>, Counter.DataPoint>) data.get(counter);

    assertThat(dataPoints).hasSize(1);
    assertThat(dataPoints.get(Arrays.asList("e", "f"))).isNotNull();
    assertThat(dataPoints.get(Arrays.asList("e", "f")).get()).isEqualTo(8.0D);
  }

  @Test
  void testClear() {
    Counter counter = Counter.builder().name("test").labelNames("label1", "label2").build();
    counter.labelValues("a", "b").inc(3.0);
    counter.labelValues("c", "d").inc(3.0);
    counter.labelValues("a", "b").inc();
    assertThat(counter.collect().getDataPoints()).hasSize(2);

    counter.clear();
    assertThat(counter.collect().getDataPoints()).isEmpty();

    counter.labelValues("a", "b").inc();
    assertThat(counter.collect().getDataPoints()).hasSize(1);
  }

  @Test
  void testRemoveNoLabels() {
    Counter counter = Counter.builder().name("test").build();
    counter.inc();
    counter.remove();

    // Making inc() works correctly after remove()
    counter.inc();
    assertThat(counter.collect().getDataPoints()).hasSize(1);
    assertThat(counter.collect().getDataPoints().get(0).getValue()).isEqualTo(1.0);
  }

  @Test
  void testRemoveIfNoLabels() {
    Counter counter = Counter.builder().name("test").build();
    counter.inc();
    counter.removeIf(labelValues -> true);

    // Making inc() works correctly after removeIf()
    counter.inc();
    assertThat(counter.collect().getDataPoints()).hasSize(1);
    assertThat(counter.collect().getDataPoints().get(0).getValue()).isEqualTo(1.0);
  }

  @Test
  void testClearNoLabels() {
    Counter counter = Counter.builder().name("test").build();
    counter.inc();
    assertThat(counter.collect().getDataPoints()).hasSize(1);
    assertThat(counter.collect().getDataPoints().get(0).getValue()).isEqualTo(1.0);

    counter.clear();
    // No labels is always present, but as no value has been observed after clear() the value should
    // be 0.0
    assertThat(counter.collect().getDataPoints()).hasSize(1);
    assertThat(counter.collect().getDataPoints().get(0).getValue()).isEqualTo(0.0);

    // Making inc() works correctly after clear()
    counter.inc();
    assertThat(counter.collect().getDataPoints()).hasSize(1);
    assertThat(counter.collect().getDataPoints().get(0).getValue()).isEqualTo(1.0);
  }

  @Test
  void testClearNoLabelsConcurrently() throws Exception {
    int threads = 4;
    AtomicReference<Throwable> failure = new AtomicReference<>();
    for (int round = 0; round < 1000; round++) {
      Counter counter = Counter.builder().name("test").build();
      CyclicBarrier barrier = new CyclicBarrier(threads);
      Thread[] workers = new Thread[threads];
      for (int t = 0; t < threads; t++) {
        workers[t] =
            new Thread(
                () -> {
                  try {
                    barrier.await();
                    for (int i = 0; i < 50; i++) {
                      if (ThreadLocalRandom.current().nextInt(8) == 0) {
                        counter.clear();
                      } else {
                        counter.inc();
                      }
                    }
                  } catch (Throwable e) {
                    failure.compareAndSet(null, e);
                  }
                });
        workers[t].start();
      }
      for (Thread worker : workers) {
        worker.join();
      }
      assertThat(failure.get()).isNull();

      // inc() must not go to a data point that clear() already removed
      double before = counter.collect().getDataPoints().get(0).getValue();
      counter.inc();
      assertThat(counter.collect().getDataPoints().get(0).getValue()).isEqualTo(before + 1);
    }
  }

  @Test
  void testNullLabel() {
    Counter counter = Counter.builder().name("test").labelNames("l1", "l2").build();
    assertThatExceptionOfType(IllegalArgumentException.class)
        .isThrownBy(() -> counter.labelValues("l1", null))
        .withMessage("null label value for metric test and label l2");
  }
}
