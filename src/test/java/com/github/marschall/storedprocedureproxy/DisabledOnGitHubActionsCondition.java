package com.github.marschall.storedprocedureproxy;

import static org.junit.platform.commons.util.AnnotationUtils.findAnnotation;

import java.lang.reflect.AnnotatedElement;
import java.util.Optional;

import org.junit.jupiter.api.extension.ConditionEvaluationResult;
import org.junit.jupiter.api.extension.ExecutionCondition;
import org.junit.jupiter.api.extension.ExtensionContext;

public final class DisabledOnGitHubActionsCondition implements ExecutionCondition {

  private static final ConditionEvaluationResult NOT_ANNOTATED =
          ConditionEvaluationResult.enabled("@DisabledOnGitHubActions is not present");

  private static final ConditionEvaluationResult NOT_TRAVIS_CI =
          ConditionEvaluationResult.enabled("Not on TravisCI");

  @Override
  public ConditionEvaluationResult evaluateExecutionCondition(ExtensionContext context) {
    Optional<AnnotatedElement> element = context.getElement();
    Optional<DisabledOnGitHubActions> disabled = findAnnotation(element, DisabledOnGitHubActions.class);
    if (disabled.isPresent()) {
      if (GitHubActions.isGitHubActions()) {
        String reason = element.get() + " is disabled on TravisCI";
        return ConditionEvaluationResult.disabled(reason);
      } else {
        return NOT_TRAVIS_CI;
      }
    }

    return NOT_ANNOTATED;
  }

}
