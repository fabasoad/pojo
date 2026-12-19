package io.fabasoad.pojo.validator.rules.getters;

import io.fabasoad.pojo.validator.rules.getters.adapters.GetterPrefixAutoMethodExtractorAdapter;
import io.fabasoad.pojo.validator.rules.getters.adapters.GetterPrefixCustomMethodExtractorAdapter;
import io.fabasoad.pojo.validator.rules.getters.adapters.GetterPrefixNoMethodExtractorAdapter;
import io.fabasoad.pojo.validator.rules.getters.adapters.GetterPrefixYesMethodExtractorAdapter;
import io.fabasoad.pojo.validator.rules.getters.adapters.MethodExtractorAdapter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/** Strategy describing which prefix a getter method has. */
public class GetterPrefix {

  private final MethodExtractorAdapter methodExtractorAdapter;

  private GetterPrefix(final MethodExtractorAdapter methodExtractorAdapter) {
    this.methodExtractorAdapter = methodExtractorAdapter;
  }

  /**
   * Uses the given custom prefix.
   *
   * @param prefix the getter prefix
   * @return the strategy
   */
  public static GetterPrefix with(final String prefix) {
    return new GetterPrefix(new GetterPrefixCustomMethodExtractorAdapter(prefix));
  }

  /**
   * Uses the standard prefix: {@code is} for booleans, {@code get} otherwise.
   *
   * @return the strategy
   */
  public static GetterPrefix with() {
    return new GetterPrefix(new GetterPrefixYesMethodExtractorAdapter());
  }

  /**
   * Accepts either the standard prefix or no prefix.
   *
   * @return the strategy
   */
  public static GetterPrefix auto() {
    return new GetterPrefix(new GetterPrefixAutoMethodExtractorAdapter());
  }

  /**
   * Expects no prefix; the getter is named after the field.
   *
   * @return the strategy
   */
  public static GetterPrefix without() {
    return new GetterPrefix(new GetterPrefixNoMethodExtractorAdapter());
  }

  /**
   * Finds the getter of the field.
   *
   * @param clazz class declaring the field
   * @param field the field
   * @return the getter method
   * @throws io.fabasoad.pojo.validator.exceptions.ValidationException if not found
   */
  public Method getMethod(final Class<?> clazz, final Field field) {
    return methodExtractorAdapter.getMethod(clazz, field);
  }
}
