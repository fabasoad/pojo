package io.fabasoad.pojo.validator.testers;

import io.fabasoad.pojo.validator.rules.fields.FieldRule;

/**
 * Applies field rules to a class.
 *
 * @param rules the rules to apply
 */
public record FieldsTester(FieldRule... rules) implements Tester<FieldRule> {}
