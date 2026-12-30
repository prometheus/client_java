package io.prometheus.metrics.model.snapshots;

import static java.lang.Character.MAX_CODE_POINT;
import static java.lang.Character.MAX_LOW_SURROGATE;
import static java.lang.Character.MIN_HIGH_SURROGATE;

import io.prometheus.metrics.annotations.StableApi;
import io.prometheus.metrics.config.EscapingScheme;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;

/**
 * Utility for Prometheus Metric and Label naming.
 *
 * <p>Note that this library allows dots in metric and label names. Dots will automatically be
 * replaced with underscores in Prometheus exposition formats. However, if metrics are exposed in
 * OpenTelemetry format the dots are retained.
 */
@StableApi
public class PrometheusNaming {

  /**
   * Reserved metric name suffixes. These suffixes are automatically appended by Prometheus
   * exposition format writers for specific metric types: {@code _total} and {@code _created} for
   * counters, {@code _info} for info metrics, and {@code _bucket} for histograms. Including these
   * in a base metric name via {@link #sanitizeMetricName(String)} would cause confusion or
   * double-suffixing, so they are stripped during sanitization.
   */
  static final String[] RESERVED_METRIC_NAME_SUFFIXES = {
    "_total", "_created", "_bucket", "_info", ".total", ".created", ".bucket", ".info"
  };

  /**
   * Test if a metric name is valid. Any non-empty valid UTF-8 string is accepted.
   *
   * <p>Collision detection for suffixes like {@code _total}, {@code _info}, {@code _bucket}, etc.
   * is handled at registration time by the {@link
   * io.prometheus.metrics.model.registry.PrometheusRegistry PrometheusRegistry}, not by name
   * validation.
   *
   * <p>If a metric has a {@link Unit}, the metric name SHOULD end with the unit as a suffix. Note
   * that <a href="https://openmetrics.io/">OpenMetrics</a> requires metric names to have their unit
   * as suffix, and we implement this in {@code prometheus-metrics-core}. However, {@code
   * prometheus-metrics-model} does not enforce Unit suffixes.
   *
   * <p>Example: If you create a Counter for a processing time with Unit {@link Unit#SECONDS
   * SECONDS}, the name should be {@code processing_time_seconds}. When exposed in OpenMetrics Text
   * format, this will be represented as two values: {@code processing_time_seconds_total} for the
   * counter value, and the optional {@code processing_time_seconds_created} timestamp.
   *
   * <p>Use {@link #sanitizeMetricName(String)} for compatibility-preserving sanitization that
   * strips reserved suffixes, or {@link #normalizeMetricName(String)} for permissive normalization
   * that keeps the original suffixes intact.
   */
  public static boolean isValidMetricName(String name) {
    return validateMetricName(name) == null;
  }

  /**
   * Same as {@link #isValidMetricName(String)}, but produces an error message.
   *
   * <p>The name is valid if the error message is {@code null}.
   */
  @Nullable
  public static String validateMetricName(String name) {
    if (isValidUtf8(name)) {
      return null;
    }
    return "The metric name contains unsupported characters";
  }

  public static boolean isValidLegacyMetricName(String name) {
    if (name.isEmpty()) {
      return false;
    }
    // First character must be [a-zA-Z_:]
    char first = name.charAt(0);
    if (!((first >= 'a' && first <= 'z')
        || (first >= 'A' && first <= 'Z')
        || first == '_'
        || first == ':')) {
      return false;
    }
    // Remaining characters must be [a-zA-Z0-9_:]
    for (int i = 1; i < name.length(); i++) {
      char c = name.charAt(i);
      if (!((c >= 'a' && c <= 'z')
          || (c >= 'A' && c <= 'Z')
          || (c >= '0' && c <= '9')
          || c == '_'
          || c == ':')) {
        return false;
      }
    }
    return true;
  }

  public static boolean isValidLabelName(String name) {
    return isValidUtf8(name)
        && !(name.startsWith("__")
            || name.startsWith("._")
            || name.startsWith("..")
            || name.startsWith("_."));
  }

  private static boolean isValidUtf8(String name) {
    return !name.isEmpty() && StandardCharsets.UTF_8.newEncoder().canEncode(name);
  }

  public static boolean isValidLegacyLabelName(String name) {
    if (name.isEmpty()) {
      return false;
    }
    // First character must be [a-zA-Z_]
    char first = name.charAt(0);
    if (!((first >= 'a' && first <= 'z') || (first >= 'A' && first <= 'Z') || first == '_')) {
      return false;
    }
    // Remaining characters must be [a-zA-Z0-9_]
    for (int i = 1; i < name.length(); i++) {
      char c = name.charAt(i);
      if (!((c >= 'a' && c <= 'z')
          || (c >= 'A' && c <= 'Z')
          || (c >= '0' && c <= '9')
          || c == '_')) {
        return false;
      }
    }
    return true;
  }

  /** Units may not have illegal characters. */
  public static boolean isValidUnitName(String name) {
    return validateUnitName(name) == null;
  }

  /** Same as {@link #isValidUnitName(String)} but returns an error message. */
  @Nullable
  public static String validateUnitName(String name) {
    if (name.isEmpty()) {
      return "The unit name must not be empty.";
    }
    // Check if all characters are [a-zA-Z0-9_.:]+
    for (int i = 0; i < name.length(); i++) {
      char c = name.charAt(i);
      if (!((c >= 'a' && c <= 'z')
          || (c >= 'A' && c <= 'Z')
          || (c >= '0' && c <= '9')
          || c == '_'
          || c == '.'
          || c == ':')) {
        return "The unit name contains unsupported characters";
      }
    }
    return null;
  }

  /**
   * Get the metric or label name that is used in Prometheus exposition format.
   *
   * @param name must be a valid metric or label name, i.e. {@link #isValidMetricName(String)
   *     isValidMetricName(name)} or {@link #isValidLabelName(String) isValidLabelName(name)} must
   *     be true.
   * @return the name with dots replaced by underscores.
   */
  public static String prometheusName(String name) {
    return escapeName(name, EscapingScheme.UNDERSCORE_ESCAPING);
  }

  /**
   * Like {@link #prometheusName(String)}, but for label names. Colons are valid in metric names but
   * not in label names, so they are replaced by underscores as well.
   *
   * @param name must be a valid label name, i.e. {@link #isValidLabelName(String)
   *     isValidLabelName(name)} must be true.
   * @return the name with dots, colons and other unsupported characters replaced by underscores.
   */
  public static String prometheusLabelName(String name) {
    return escapeLabelName(name, EscapingScheme.UNDERSCORE_ESCAPING);
  }

  /**
   * Convert an arbitrary string to a valid metric name.
   *
   * <p>Reserved metric name suffixes ({@code _total}, {@code _created}, {@code _bucket}, {@code
   * _info} and their dot variants) are stripped. These suffixes are appended automatically by
   * Prometheus exposition format writers, so including them in a base metric name would result in
   * double-suffixing or unintended type inference. For example, a JMX attribute named {@code
   * RequestTotal} would be sanitized from {@code kafka_consumer_request_total} to {@code
   * kafka_consumer_request}, and the counter writer would add {@code _total} back at scrape time.
   *
   * <p>This behaviour was present in client_java 1.5.x and is restored here to fix a regression
   * introduced in 1.6.0 that affected downstream tools (e.g. the JMX Exporter and the simpleclient
   * bridge) which relied on {@code sanitizeMetricName} to strip these suffixes before passing names
   * to the snapshot builders.
   *
   * <p>If you want permissive normalization that keeps reserved suffixes intact, use {@link
   * #normalizeMetricName(String)} instead.
   *
   * @throws IllegalArgumentException if the input is empty
   */
  public static String sanitizeMetricName(String metricName) {
    if (metricName.isEmpty()) {
      throw new IllegalArgumentException("Cannot convert an empty string to a valid metric name.");
    }
    String sanitizedName = metricName;
    boolean stripped = true;
    while (stripped) {
      stripped = false;
      // When the name equals the suffix exactly, drop the leading separator character to avoid
      // returning an empty string (e.g. "_total" → "total", ".info" → "info").
      for (String reservedSuffix : RESERVED_METRIC_NAME_SUFFIXES) {
        if (sanitizedName.equals(reservedSuffix)) {
          return reservedSuffix.substring(1);
        }
      }
      for (String reservedSuffix : RESERVED_METRIC_NAME_SUFFIXES) {
        if (sanitizedName.endsWith(reservedSuffix)) {
          sanitizedName =
              sanitizedName.substring(0, sanitizedName.length() - reservedSuffix.length());
          stripped = true;
          break; // restart the outer loop to re-check all suffixes on the shortened name
        }
      }
    }
    return sanitizedName;
  }

  /**
   * Like {@link #sanitizeMetricName(String)}, but also makes sure that the unit is appended as a
   * suffix if the unit is not {@code null}.
   */
  public static String sanitizeMetricName(String metricName, Unit unit) {
    String result = sanitizeMetricName(metricName);
    if (unit != null) {
      if (!result.endsWith("_" + unit) && !result.endsWith("." + unit)) {
        result += "_" + unit;
      }
    }
    return result;
  }

  /**
   * Convert an arbitrary string to a valid metric name without stripping reserved suffixes.
   *
   * <p>Any non-empty valid UTF-8 string is accepted and returned unchanged. This is the permissive
   * normalization behavior introduced in 1.6.0. Use this method for new integrations that want to
   * preserve the original metric name and rely on registration-time collision detection instead of
   * suffix stripping.
   *
   * @throws IllegalArgumentException if the input is empty
   */
  public static String normalizeMetricName(String metricName) {
    if (metricName.isEmpty()) {
      throw new IllegalArgumentException("Cannot convert an empty string to a valid metric name.");
    }
    return metricName;
  }

  /**
   * Like {@link #normalizeMetricName(String)}, but also makes sure that the unit is appended as a
   * suffix if the unit is not {@code null}.
   */
  public static String normalizeMetricName(String metricName, Unit unit) {
    String result = normalizeMetricName(metricName);
    if (unit != null) {
      if (!result.endsWith("_" + unit) && !result.endsWith("." + unit)) {
        result += "_" + unit;
      }
    }
    return result;
  }

  /**
   * Convert an arbitrary string to a name where {@link #isValidLabelName(String)
   * isValidLabelName(name)} is true.
   */
  public static String sanitizeLabelName(String labelName) {
    if (labelName.isEmpty()) {
      throw new IllegalArgumentException("Cannot convert an empty string to a valid label name.");
    }
    String sanitizedName = labelName;
    while (sanitizedName.startsWith("__")
        || sanitizedName.startsWith("_.")
        || sanitizedName.startsWith("._")
        || sanitizedName.startsWith("..")) {
      sanitizedName = sanitizedName.substring(1);
    }
    return sanitizedName;
  }

  /**
   * Convert an arbitrary string to a valid unit name by replacing illegal characters.
   *
   * @throws IllegalArgumentException if the {@code unitName} cannot be converted, e.g. if you call
   *     {@code sanitizeUnitName("")}.
   * @throws NullPointerException if {@code unitName} is null.
   */
  public static String sanitizeUnitName(String unitName) {
    if (unitName.isEmpty()) {
      throw new IllegalArgumentException("Cannot convert an empty string to a valid unit name.");
    }
    String sanitizedName = replaceIllegalCharsInUnitName(unitName);
    while (sanitizedName.startsWith("_") || sanitizedName.startsWith(".")) {
      sanitizedName = sanitizedName.substring(1);
    }
    while (sanitizedName.endsWith(".") || sanitizedName.endsWith("_")) {
      sanitizedName = sanitizedName.substring(0, sanitizedName.length() - 1);
    }
    if (sanitizedName.isEmpty()) {
      throw new IllegalArgumentException(
          "Cannot convert '" + unitName + "' into a valid unit name.");
    }
    return sanitizedName;
  }

  /** Returns a string with only valid unit name characters [a-zA-Z0-9_.:]. */
  private static String replaceIllegalCharsInUnitName(String name) {
    int length = name.length();
    char[] sanitized = new char[length];
    for (int i = 0; i < length; i++) {
      char ch = name.charAt(i);
      if (ch == ':'
          || ch == '.'
          || (ch >= 'a' && ch <= 'z')
          || (ch >= 'A' && ch <= 'Z')
          || (ch >= '0' && ch <= '9')) {
        sanitized[i] = ch;
      } else {
        sanitized[i] = '_';
      }
    }
    return new String(sanitized);
  }

  /**
   * Escapes the incoming name according to the provided escaping scheme. Depending on the rules of
   * escaping, this may cause no change in the string that is returned (especially NO_ESCAPING,
   * which by definition is a noop). This method does not do any validation of the name.
   */
  public static String escapeName(String name, EscapingScheme scheme) {
    return escape(name, scheme, false);
  }

  /**
   * Same as {@link #escapeName(String, EscapingScheme)}, but for label names. Unlike metric names,
   * label names must not contain colons, so a colon is escaped like any other unsupported
   * character.
   */
  public static String escapeLabelName(String name, EscapingScheme scheme) {
    return escape(name, scheme, true);
  }

  private static String escape(String name, EscapingScheme scheme, boolean isLabel) {
    if (name.isEmpty()
        || !(isLabel ? labelNeedsEscaping(name, scheme) : needsEscaping(name, scheme))) {
      return name;
    }

    StringBuilder escaped = new StringBuilder();
    switch (scheme) {
      case ALLOW_UTF8:
        return name;
      case UNDERSCORE_ESCAPING:
        for (int i = 0; i < name.length(); ) {
          int c = name.codePointAt(i);
          if (isValidLegacyChar(c, i, isLabel)) {
            escaped.appendCodePoint(c);
          } else {
            escaped.append('_');
          }
          i += Character.charCount(c);
        }
        return escaped.toString();
      case DOTS_ESCAPING:
        // Do not early return for legacy valid names, we still escape underscores.
        for (int i = 0; i < name.length(); ) {
          int c = name.codePointAt(i);
          if (c == '_') {
            escaped.append("__");
          } else if (c == '.') {
            escaped.append("_dot_");
          } else if (isValidLegacyChar(c, i, isLabel)) {
            escaped.appendCodePoint(c);
          } else {
            escaped.append("__");
          }
          i += Character.charCount(c);
        }
        return escaped.toString();
      case VALUE_ENCODING_ESCAPING:
        escaped.append("U__");
        for (int i = 0; i < name.length(); ) {
          int c = name.codePointAt(i);
          if (c == '_') {
            escaped.append("__");
          } else if (isValidLegacyChar(c, i, isLabel)) {
            escaped.appendCodePoint(c);
          } else if (!isValidUtf8Char(c)) {
            escaped.append("_FFFD_");
          } else {
            escaped.append('_');
            escaped.append(Integer.toHexString(c));
            escaped.append('_');
          }
          i += Character.charCount(c);
        }
        return escaped.toString();
      default:
        throw new IllegalArgumentException("Invalid escaping scheme " + scheme);
    }
  }

  public static boolean needsEscaping(String name, EscapingScheme scheme) {
    return !isValidLegacyMetricName(name)
        || (scheme == EscapingScheme.DOTS_ESCAPING && (name.contains(".") || name.contains("_")));
  }

  /**
   * Like {@link #needsEscaping(String, EscapingScheme)}, but for label names, which must not
   * contain colons.
   */
  public static boolean labelNeedsEscaping(String name, EscapingScheme scheme) {
    return !isValidLegacyLabelName(name)
        || (scheme == EscapingScheme.DOTS_ESCAPING && (name.contains(".") || name.contains("_")));
  }

  static boolean isValidLegacyChar(int c, int i) {
    return isValidLegacyChar(c, i, false);
  }

  private static boolean isValidLegacyChar(int c, int i, boolean isLabel) {
    return (c >= 'a' && c <= 'z')
        || (c >= 'A' && c <= 'Z')
        || c == '_'
        || (c == ':' && !isLabel)
        || (c >= '0' && c <= '9' && i > 0);
  }

  private static boolean isValidUtf8Char(int c) {
    return (0 <= c && c < MIN_HIGH_SURROGATE) || (MAX_LOW_SURROGATE < c && c <= MAX_CODE_POINT);
  }
}
