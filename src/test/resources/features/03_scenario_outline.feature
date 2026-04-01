Feature: Scenario Outline and Examples
  One scenario template runs for each row in the Examples table (data-driven tests).

  Scenario Outline: Fetch multiple posts by id
    Given the JSONPlaceholder API base URL is configured
    When I send GET "/posts/{id}" with path parameter "id" = <postId>
    Then the response status should be 200
    And the JSON path "id" should equal integer <postId>

    Examples:
      | postId |
      | 1      |
      | 2      |
      | 42     |
