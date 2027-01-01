package com.github.marschall.storedprocedureproxy;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import org.junit.jupiter.api.extension.ExtendWith;

/**
 * Prevents a test from running on GitHub Actions.
 */
@Documented
@Retention(RUNTIME)
@Target(TYPE)
@ExtendWith(DisabledOnGitHubActionsCondition.class)
public @interface DisabledOnGitHubActions {

}
