package io.fabasoad.pojo.validator.rules;

import java.util.function.Consumer;

/** Marker for a validation rule that is applied to a class. */
public interface Rule extends Consumer<Class<?>> {}
