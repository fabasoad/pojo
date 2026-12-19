package io.fabasoad.pojo.validator.rules.getters.adapters;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/** Locates the getter method of a field. */
public interface MethodExtractorAdapter {
  /**
   * Finds the getter of the field.
   *
   * @param clazz class declaring the field
   * @param field the field
   * @return the getter method
   */
  Method getMethod(Class<?> clazz, Field field);
}
