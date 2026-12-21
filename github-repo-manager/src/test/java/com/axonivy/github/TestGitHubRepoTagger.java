package com.axonivy.github;

import java.io.IOException;

import org.junit.jupiter.api.Test;

class TestGitHubRepoTagger {

  @Test
  void run() throws IOException {
    var repo = GitHubProvider.get().getRepository("axonivy/github-repo-manager");
    new GitHubRepoTagger.Tagger(repo, true, "main", "v9.4.5").run();
  }
}
