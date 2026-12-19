package io.fabasoad.pojo.validator;

import io.fabasoad.pojo.validator.rules.Rule;
import io.fabasoad.pojo.validator.testers.Tester;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Runs configured testers against a set of classes.
 *
 * @param classes classes to validate
 * @param testers testers applied to each class
 */
public record PojoValidator(Set<Class<?>> classes, List<Tester<? extends Rule>> testers) {

  /**
   * Validates the classes accepted by the given filter.
   *
   * @param filter selects which classes to validate
   */
  public void validate(final Predicate<Class<?>> filter) {
    classes.stream().filter(filter).forEach(c -> testers.forEach(t -> t.accept(c)));
  }

  /** Validates all classes. */
  public void validate() {
    validate(ignored -> true);
  }
}
