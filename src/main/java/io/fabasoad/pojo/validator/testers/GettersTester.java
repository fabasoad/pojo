package io.fabasoad.pojo.validator.testers;

import io.fabasoad.pojo.validator.rules.getters.GetterRule;

/**
 * Applies getter rules to a class.
 *
 * @param rules the rules to apply
 */
public record GettersTester(GetterRule... rules) implements Tester<GetterRule> {}
