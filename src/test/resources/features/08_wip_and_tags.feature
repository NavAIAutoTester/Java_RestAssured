Feature: Tags and work in progress
  Scenarios tagged @wip are excluded from the default suite (see ApiCucumberSuiteTest).

  @wip
  Scenario: Intentionally skipped example
    Given the JSONPlaceholder API base URL is configured
    When I send GET "/posts/1"
    Then the response status should be 999
