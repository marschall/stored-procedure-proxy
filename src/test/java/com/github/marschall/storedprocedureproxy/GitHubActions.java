package com.github.marschall.storedprocedureproxy;

public final class GitHubActions {

  private GitHubActions() {
    throw new AssertionError("not instantiable");
  }

  public static boolean isGitHubActions() {
    return System.getenv().getOrDefault("GITHUB_ACTIONS", "false").equals("true");
  }

}
