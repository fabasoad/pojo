package io.fabasoad.pojo.validator.testers;

import io.fabasoad.pojo.validator.rules.setters.SetterRule;

/**
 * Applies setter rules to a class.
 *
 * @param rules the rules to apply
 */
public record SettersTester(SetterRule... rules) implements Tester<SetterRule> {}
