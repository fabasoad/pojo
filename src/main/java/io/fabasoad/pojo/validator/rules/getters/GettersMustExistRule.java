package io.fabasoad.pojo.validator.rules.getters;

import io.fabasoad.pojo.validator.exceptions.ValidationException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/** Checks that every field has a getter of a matching return type. */
public class GettersMustExistRule implements GetterRule {

  private final GetterPrefix prefix;

  /** Creates the rule with {@link GetterPrefix#auto()}. */
  public GettersMustExistRule() {
    this(GetterPrefix.auto());
  }

  /**
   * Creates the rule with the given prefix strategy.
   *
   * @param prefix the getter prefix strategy
   */
  public GettersMustExistRule(final GetterPrefix prefix) {
    this.prefix = prefix;
  }

  @Override
  public void accept(final Class<?> clazz) {
    for (final Field field : clazz.getDeclaredFields()) {
      final Method method = prefix.getMethod(clazz, field);

      if (method.getReturnType() != field.getType()) {
        throw new ValidationException(
            String.format(
                "Expected return type of '%s' method is %s but %s is found",
                method.getName(), field.getType().getName(), method.getReturnType().getName()));
      }
    }
  }
}
