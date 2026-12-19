package io.fabasoad.pojo.validator.testers;

import io.fabasoad.pojo.validator.rules.Rule;
import java.util.function.Consumer;

/**
 * Applies a set of rules to a class.
 *
 * @param <T> rule type
 */
public interface Tester<T extends Rule> extends Consumer<Class<?>> {

  /**
   * Returns the rules of this tester.
   *
   * @return the rules
   */
  T[] rules();

  @Override
  default void accept(final Class<?> clazz) {
    for (final T rule : rules()) {
      rule.accept(clazz);
    }
  }
}
