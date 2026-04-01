Feature: Plain-text assertions on JSON bodies
  Avoids third-party echo services; uses JSONPlaceholder and substring checks.

  Scenario: Response body contains expected text from JSON
    Given the JSONPlaceholder API base URL is configured
    When I send GET "/posts/1"
    Then the response status should be 200
    And the response body should contain string "sunt"
