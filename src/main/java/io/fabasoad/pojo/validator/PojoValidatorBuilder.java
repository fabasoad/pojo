package io.fabasoad.pojo.validator;

import io.fabasoad.pojo.reflections.Reflections;
import io.fabasoad.pojo.validator.rules.Rule;
import io.fabasoad.pojo.validator.testers.Tester;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Builder for {@link PojoValidator}. */
public class PojoValidatorBuilder {

  private final List<Tester<? extends Rule>> testers = new ArrayList<>();
  private final Set<Class<?>> classes;

  private PojoValidatorBuilder(final Set<Class<?>> classes) {
    this.classes = classes;
  }

  /**
   * Creates a builder for the given package, without scanning sub-packages.
   *
   * @param packageName package to scan
   * @return a new builder
   */
  public static PojoValidatorBuilder create(final String packageName) {
    return create(packageName, false);
  }

  /**
   * Creates a builder for the given package.
   *
   * @param packageName package to scan
   * @param recursive whether to include sub-packages
   * @return a new builder
   */
  public static PojoValidatorBuilder create(final String packageName, final boolean recursive) {
    final Reflections reflections = new Reflections();
    return new PojoValidatorBuilder(reflections.getClasses(packageName, recursive));
  }

  /**
   * Adds a tester.
   *
   * @param tester tester to apply
   * @param <T> rule type of the tester
   * @return this builder
   */
  public <T extends Rule> PojoValidatorBuilder with(final Tester<T> tester) {
    testers.add(tester);
    return this;
  }

  /**
   * Builds the validator.
   *
   * @return a new {@link PojoValidator}
   */
  public PojoValidator build() {
    return new PojoValidator(classes, testers);
  }
}
